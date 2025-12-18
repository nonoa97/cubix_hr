package hu.cubix.hr.norbi.repository;

import hu.cubix.hr.norbi.model.CompanyPosition;
import hu.cubix.hr.norbi.model.Position;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PositionRepository extends JpaRepository<Position, Long> {
Position findByName(String name);
}
