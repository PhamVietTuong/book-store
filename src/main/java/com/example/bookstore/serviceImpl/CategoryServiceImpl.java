package com.example.bookstore.serviceImpl;

import com.example.bookstore.repository.CategoryRepository;
import com.example.bookstore.repositoryImpl.CategoryRepositoryImpl;
import com.example.bookstore.service.BookService;
import com.example.bookstore.service.CategoryService;
import model.Book;
import model.Category;
import model.DTO.Page;
import model.DTO.PagingSearchDTO;

import javax.sql.DataSource;
import java.util.List;

public class CategoryServiceImpl implements CategoryService {

    private CategoryRepository categoryRepository;

    public CategoryServiceImpl(DataSource ds) {
        this.categoryRepository = new CategoryRepositoryImpl(ds);
    }

//    @Override
//    public Book create(Book entity) {
//        return this.categoryRepository.create(entity);
//    }

    @Override
    public boolean create(Category entity) {
        return this.categoryRepository.create(entity);
    }

    @Override
    public List<Category> findAll() {
        return this.categoryRepository.findAll();
    }

    @Override
    public Category findById(int id) {
        return this.categoryRepository.findById(id);
    }

    @Override
    public boolean update(Category entity) {
        return this.categoryRepository.update(entity);
    }

    @Override
    public boolean deleteById(int id) {
        return this.categoryRepository.deleteById(id);
    }

    @Override
    public Page<Category> findAllPaged(PagingSearchDTO pagingSearchDTO) {
        List<Category> categorys = this.categoryRepository.findAllPaged(pagingSearchDTO);
        int totalItem = this.categoryRepository.countAll(pagingSearchDTO.getKeyword());
        return new Page<>(categorys, pagingSearchDTO.getPageIndex(), totalItem, pagingSearchDTO.getPageSize());
    }

    @Override
    public int countAllCategory(String keyword) {
        return this.categoryRepository.countAll(keyword);
    }
}