package hu.cubix.hr.norbi.repository;

import hu.cubix.hr.norbi.dto.JobsAvgSalaries;
import hu.cubix.hr.norbi.model.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.data.domain.Pageable;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long>, JpaSpecificationExecutor<Employee> {



    List<Employee> findBySalaryGreaterThan(int salary);

    @Query("select e from Employee e where e.position.name = :job")
    List<Employee> findByJob(@Param("job")String job);

    Page<Employee> findByNameStartingWithIgnoreCase(String namePrefix, Pageable pageable);

    List<Employee> findByEmploymentStartDateBetween(LocalDateTime employmentStartDateAfter, LocalDateTime employmentStartDateBefore);

   @Query("select e.position.name as position, avg(e.salary) as avgSalary from Employee  e where e.company.id = :companyId group by e.position.name order by avg(e.salary) desc")
   List<JobsAvgSalaries> findAvgSalariesByJobTitle(@Param("companyId") long companyId);


    @Query("UPDATE Employee e SET e.salary = :minSalary "
            + "WHERE e.position.name = :positionName "
            + "AND e.company.id = :companyId "
            + "AND e.salary < :minSalary")
    @Modifying
    public void updateSalaries(long companyId, String positionName, int minSalary);

    @EntityGraph(attributePaths = {"managedEmployees", "manager"})
    Optional<Employee> findByUserName(String username);

}
