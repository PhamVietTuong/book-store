package com.example.bookstore.repository;

import model.DTO.PagingSearchDTO;

import java.util.List;

public interface Repository<T> {
//    T create(T t);
    boolean create(T t);
    List<T> findAll();
    T findById(int id);
    boolean update(T entity);
    boolean deleteById(int id);
    int countAll(String keyword);
}
