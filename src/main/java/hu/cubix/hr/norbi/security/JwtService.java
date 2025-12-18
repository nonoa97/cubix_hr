package hu.cubix.hr.norbi.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTCreator;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import hu.cubix.hr.norbi.config.HrConfigurationProperties;
import hu.cubix.hr.norbi.model.Employee;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import java.lang.reflect.InvocationTargetException;
import java.util.*;

@Service
public class JwtService {

    @Autowired
    HrConfigurationProperties config;

    public static  Algorithm ALGORITHM;
    public static  String ISSUER;
    public static  Date EXPIRES_AT;


    @PostConstruct
    public void init() {
        HrConfigurationProperties.JwtData jwtData = config.getJwtData();
        ISSUER =config.getJwtData().getIssuer();
        EXPIRES_AT = new Date(System.currentTimeMillis() + config.getJwtData().getDuration().toMillis());


        try {
            ALGORITHM  = (Algorithm) Algorithm.class.getMethod(jwtData.getAlg(), String.class)
                    .invoke(null, jwtData.getSecret());
        } catch (IllegalAccessException | InvocationTargetException | NoSuchMethodException | SecurityException e) {
            e.printStackTrace();
        }



    }

    public String createJwt(UserDetails principal) {

        Employee employee = ((HrUser)principal).getEmployee();


        JWTCreator.Builder jwtBuilder = JWT.create()
                .withSubject(principal.getUsername())
                .withArrayClaim("auth", principal.getAuthorities().stream().map(GrantedAuthority::getAuthority).toArray(String[]::new))
                .withClaim("id", employee.getId())
                .withClaim("name", employee.getName())
                .withExpiresAt(EXPIRES_AT)
                .withIssuer(ISSUER);

        List<Map<String, Object>> managedEmployeesClaim = new ArrayList<>();
        if (employee.getManagedEmployees() != null && !employee.getManagedEmployees().isEmpty()) {
            for (Employee managedEmployee : employee.getManagedEmployees()) {
                managedEmployeesClaim.add(createMpFromEmployee(managedEmployee));
            }
            jwtBuilder.withClaim("managedEmployees", managedEmployeesClaim);
        }

        if (employee.getManager() != null) {
            jwtBuilder.withClaim("manager", createMpFromEmployee(employee.getManager()));
        }

        return jwtBuilder.sign(ALGORITHM);


    }

    public UserDetails parseJwt(String jwtToken) {

       DecodedJWT decodedJWT = JWT.require(ALGORITHM)
               .withIssuer(ISSUER)
               .build()
               .verify(jwtToken);

       Employee employee = new Employee();
       employee.setId(decodedJWT.getClaim("id").asLong());
       employee.setUserName(decodedJWT.getSubject());
       employee.setName(decodedJWT.getClaim("name").asString());


            Map<String, Object> manager = decodedJWT.getClaim("manager").asMap();
            if (manager != null && !manager.isEmpty()) {
                employee.setManager(createEmployeeFromMap(manager));
            }



            List<Map> managedEmployeesClaim = decodedJWT.getClaim("managedEmployees").asList(Map.class);
                if (managedEmployeesClaim != null && !managedEmployeesClaim.isEmpty()) {
            List<Employee> managedEmployees = new ArrayList<>();

            for (Map<String, Object> managedEmployeeMap : managedEmployeesClaim) {
                managedEmployees.add(createEmployeeFromMap(managedEmployeeMap));
            }
            employee.setManagedEmployees(managedEmployees);
        }





       return new HrUser(decodedJWT.getSubject(),
               "pass",
               decodedJWT.getClaim("auth").asList(String.class).stream().map(SimpleGrantedAuthority::new).toList(),
               employee);
    }

    private Employee createEmployeeFromMap(Map<String, Object> map) {
        if(map != null && !map.isEmpty()) {
            Employee employee = new Employee();
            employee.setId(((Number) map.get("id")).longValue());
            employee.setUserName((String) map.get("userName"));
            return employee;
        }
        return null;
    }

    private Map<String, Object> createMpFromEmployee(Employee employee) {
        return Map.of("id", employee.getId(), "userName", employee.getUserName());
    }

}
