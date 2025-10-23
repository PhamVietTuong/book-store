package com.example.bookstore.service;

import model.Category;
import model.DTO.Page;
import model.DTO.PagingSearchDTO;

import java.util.List;

public interface CategoryService {
    boolean create(Category entity);
    List<Category> findAll();
    Category findById(int id);
    boolean update(Category entity);
    boolean deleteById(int id);
    Page<Category> findAllPaged(PagingSearchDTO pagingSearchDTO);
    int countAllCategory(String keyword);
}
