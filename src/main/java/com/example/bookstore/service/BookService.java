package com.example.bookstore.service;

import model.Book;
import model.DTO.BookRowViewModel;
import model.DTO.Page;
import model.DTO.PagingSearchDTO;

import java.util.List;

public interface BookService {
    Book findByTitle(String title);
//    Book create(Book entity);
    boolean create(Book entity);
    List<Book> findAll();
    Book findById(int id);
    boolean update(Book entity);
    boolean deleteById(int id);
    Page<BookRowViewModel> findAllPaged(PagingSearchDTO pagingSearchDTO);
    int countAllBooks(String keyword);
}
