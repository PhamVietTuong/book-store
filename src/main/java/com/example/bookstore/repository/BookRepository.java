package com.example.bookstore.repository;

import model.Book;
import model.DTO.BookRowViewModel;
import model.DTO.PagingSearchDTO;

import java.util.List;

public interface BookRepository extends Repository<Book> {
    Book findByTitle(String title);
    List<BookRowViewModel> findAllPaged(PagingSearchDTO pagingSearchDTO);
}
