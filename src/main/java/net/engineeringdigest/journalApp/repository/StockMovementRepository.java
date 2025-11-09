package net.engineeringdigest.journalApp.repository;

import net.engineeringdigest.journalApp.entity.StockMovement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StockMovementRepository extends JpaRepository<StockMovement,Long> {
    List<StockMovement> getByProduct_Id(Long productId);
}
