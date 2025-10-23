package com.example.bookstore.mapper;

import model.Book;
import model.DTO.BookRowViewModel;

import java.sql.ResultSet;
import java.sql.SQLException;

public class BookMapper {
    public static Book fromResultSet(ResultSet rs) throws SQLException {
        return new Book(
                rs.getInt("id"),
                rs.getString("title"),
                rs.getString("author"),
                rs.getDouble("price"),
                rs.getInt("categoryId"),
                rs.getString("thumbnail"),
                rs.getString("description")
        );
    }

    public static BookRowViewModel fromResultSetToRowViewModel(ResultSet rs) throws SQLException {
        return new BookRowViewModel(
                rs.getInt("bookId"),
                rs.getString("author"),
                rs.getDouble("price"),
                rs.getString("title"),
                rs.getInt("categoryId"),
                rs.getString("categoryName")
        );
    }
}
