package com.example.demo.repositories;

import com.example.demo.domain.Product;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends CrudRepository<Product, Long> {

    @Query("SELECT p FROM Product p WHERE p.name LIKE %?1%")
    List<Product> search(String keyword);

    // Buy one unit: only decrements when the product is in stock (single atomic update)
    @Modifying
    @Query("UPDATE Product p SET p.inv = p.inv - 1 WHERE p.id = :id AND p.inv > 0")
    int decrementInventoryIfInStock(@Param("id") Long id);
}
