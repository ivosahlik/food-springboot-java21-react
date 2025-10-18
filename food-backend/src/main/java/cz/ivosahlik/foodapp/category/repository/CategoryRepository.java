package cz.ivosahlik.foodapp.category.repository;

import cz.ivosahlik.foodapp.category.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {

}
