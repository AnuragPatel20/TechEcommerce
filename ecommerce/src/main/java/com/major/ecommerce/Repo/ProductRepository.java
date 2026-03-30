package com.major.ecommerce.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.major.ecommerce.Model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

	List<Product> findAllByCategory_Id(int id);
}

