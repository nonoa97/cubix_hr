package hu.cubix.hr.norbi.security;

import hu.cubix.hr.norbi.model.Employee;
import hu.cubix.hr.norbi.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    EmployeeRepository employeeRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Employee user = employeeRepository.findByUserName(username).orElseThrow(() -> new UsernameNotFoundException(username));
        return  new HrUser(username, user.getPassword(), List.of(new SimpleGrantedAuthority("user")), user);
    }
}
