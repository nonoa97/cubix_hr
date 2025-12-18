package hu.cubix.hr.norbi.repository;

import hu.cubix.hr.norbi.model.CompanyPosition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CompanyPositionRepository extends JpaRepository<CompanyPosition, Long> {

    @Query("select c from CompanyPosition c where c.position.name = :name and c.company.id = :id")
    CompanyPosition findByPositionNameAndCompanyId(@Param("name") String name, @Param("id") long companyId);
}
