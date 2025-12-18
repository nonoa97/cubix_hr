package hu.cubix.hr.norbi.repository;

import hu.cubix.hr.norbi.model.Company;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface CompanyRepository extends JpaRepository<Company, Long> {

    @Query("select c from Company c")
    @EntityGraph(attributePaths = {"employees", "employees.position"})
    public List<Company>  findAllWithEmployees();

    @Query("select c from Company c where c.id = :id")
    @EntityGraph(attributePaths = {"employees", "employees.position"})
    public Optional<Company> findCompanyWithEmployeesById(@Param("id") Long id);


    @Query("select c from Company c join c.employees e where e.salary > :salary")
    List<Company> findCompaniesWithEmployeeSalaryGreaterThan(@Param("salary") int salary);

    @Query("select c from Company c where size(c.employees) > :limit")
    List<Company> findCompaniesWhereNumberOfEmployeesGreaterThan(@Param("limit")int numberOfEmployees);




}
