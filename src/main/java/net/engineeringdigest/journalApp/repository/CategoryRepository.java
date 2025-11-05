package net.engineeringdigest.journalApp.repository;

import net.engineeringdigest.journalApp.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category,Long> {
}
