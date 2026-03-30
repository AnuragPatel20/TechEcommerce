package com.major.ecommerce.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.major.ecommerce.Model.Category;
import com.major.ecommerce.Repo.CategoryRepository;

@Service
public class CategoryService {

	 @Autowired
	 CategoryRepository categoryRepository;
	 
	 public List<Category> getAllCategory(){
		 
		 return categoryRepository.findAll();		 
	 }
	 
	 public void addCategory(Category category) {
		  categoryRepository.save(category);
	 }
	 
	 public void removeCategoryById(int id) {
		 categoryRepository.deleteById(id);
	 }
	 
	 public Optional<Category>getCategoryById(int id){
		 
		 return categoryRepository.findById(id);
	 }
}

