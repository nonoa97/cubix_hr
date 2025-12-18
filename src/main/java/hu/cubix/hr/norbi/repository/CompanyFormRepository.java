package hu.cubix.hr.norbi.repository;

import hu.cubix.hr.norbi.model.CompanyForm;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CompanyFormRepository extends JpaRepository<CompanyForm, Long> {

}
