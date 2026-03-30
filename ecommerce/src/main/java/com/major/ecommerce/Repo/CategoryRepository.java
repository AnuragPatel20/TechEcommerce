package com.major.ecommerce.Repo;


import org.springframework.data.jpa.repository.JpaRepository;

import com.major.ecommerce.Model.Category;

public interface CategoryRepository  extends JpaRepository<Category,Integer> {

}
