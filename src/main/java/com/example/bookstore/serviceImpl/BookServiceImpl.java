package com.example.bookstore.serviceImpl;

import com.example.bookstore.repositoryImpl.BookRepositoryImpl;
import model.Book;
import com.example.bookstore.repository.BookRepository;
import com.example.bookstore.service.BookService;
import model.DTO.BookRowViewModel;
import model.DTO.Page;
import model.DTO.PagingSearchDTO;

import javax.sql.DataSource;
import java.util.List;

public class BookServiceImpl implements BookService {

    private BookRepository bookRepository;

    public BookServiceImpl(DataSource ds) {
        this.bookRepository = new BookRepositoryImpl(ds);
    }

    @Override
    public Book findByTitle(String title) {
        return this.bookRepository.findByTitle(title);
    }

//    @Override
//    public Book create(Book entity) {
//        return this.bookRepository.create(entity);
//    }

    @Override
    public boolean create(Book entity) {
        return this.bookRepository.create(entity);
    }

    @Override
    public List<Book> findAll() {
        return this.bookRepository.findAll();
    }

    @Override
    public Book findById(int id) {
        return this.bookRepository.findById(id);
    }

    @Override
    public boolean update(Book entity) {
        return this.bookRepository.update(entity);
    }

    @Override
    public boolean deleteById(int id) {
        return this.bookRepository.deleteById(id);
    }

    @Override
    public Page<BookRowViewModel> findAllPaged(PagingSearchDTO pagingSearchDTO) {
        List<BookRowViewModel> books = this.bookRepository.findAllPaged(pagingSearchDTO);
        int totalItem = this.bookRepository.countAll(pagingSearchDTO.getKeyword());
        return new Page<>(books, pagingSearchDTO.getPageIndex(), totalItem, pagingSearchDTO.getPageSize());
    }

    @Override
    public int countAllBooks(String keyword) {
        return this.bookRepository.countAll(keyword);
    }
}
