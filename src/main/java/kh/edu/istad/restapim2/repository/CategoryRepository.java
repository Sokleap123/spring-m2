package kh.edu.istad.restapim2.repository;

import kh.edu.istad.restapim2.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
}