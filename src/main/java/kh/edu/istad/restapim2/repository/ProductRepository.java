package kh.edu.istad.restapim2.repository;

import kh.edu.istad.restapim2.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}
