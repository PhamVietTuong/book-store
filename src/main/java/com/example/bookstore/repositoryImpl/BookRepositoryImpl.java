package com.example.bookstore.repositoryImpl;

import com.example.bookstore.mapper.BookMapper;
import model.Book;
import com.example.bookstore.repository.BookRepository;
import model.DTO.BookRowViewModel;
import model.DTO.PagingSearchDTO;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class BookRepositoryImpl implements BookRepository {
    private final DataSource ds;

    public BookRepositoryImpl(DataSource ds) {
        this.ds = ds;
    }

    @Override
    public List<Book> findAll() {
        List<Book> list = new ArrayList<>();
        String sql = "SELECT * FROM books";
        try (Connection conn = ds.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Book(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getDouble("price"),
                        rs.getInt("categoryId"),
                        rs.getString("thumbnail"),
                        rs.getString("description")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public Book findById(int id) {
        String sql = "SELECT * FROM books WHERE id=?";
        try (Connection conn = ds.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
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
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

//    @Override
//    public Book create(Book book) {
//        String sql = "INSERT INTO books(title, author, price) VALUES(?,?,?)";
//        try (Connection conn = ds.getConnection();
//             PreparedStatement ps = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
//            ps.setString(1, book.getTitle());
//            ps.setString(2, book.getAuthor());
//            ps.setDouble(3, book.getPrice());
//            int affectedRows = ps.executeUpdate();
//            if (affectedRows > 0) {
//                ResultSet keys = ps.getGeneratedKeys();
//                if (keys.next()) {
//                    book.setId(keys.getInt(1));
//                }
//                return book;
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        return null; // nếu insert fail
//    }

    @Override
    public boolean create(Book book) {
        String sql = "INSERT INTO books(title, author, price, categoryId, thumbnail, description) VALUES(?,?,?,?,?,?)";
        try (Connection conn = ds.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setDouble(3, book.getPrice());
            ps.setInt(4, book.getCategoryId());
            ps.setString(5, book.getThumbnail());
            ps.setString(6, book.getDescription());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<BookRowViewModel> findAllPaged(PagingSearchDTO pagingSearchDTO) {
        List<BookRowViewModel> list = new ArrayList<>();
        String keyword = pagingSearchDTO.getKeyword();
        String sortField = pagingSearchDTO.getSortField();
        String orderField = pagingSearchDTO.getOrderField();

        if (sortField == null || !(sortField.equals("title")
                || sortField.equals("author")
                || sortField.equals("price")
                || sortField.equals("categoryName"))) {
            sortField = "b.id";
        }

        if (orderField == null || !(orderField.equalsIgnoreCase("asc") || orderField.equalsIgnoreCase("desc"))) {
            orderField = "asc";
        }

        StringBuilder sql = new StringBuilder("""
        SELECT 
            b.id AS bookId, 
            b.title, 
            b.author, 
            b.price,
            c.id AS categoryId, 
            c.name AS categoryName
        FROM books b
        LEFT JOIN category c ON b.categoryId = c.id
    """);
        if (keyword != null && !keyword.isBlank()) {
            sql.append(" WHERE title LIKE ? OR author LIKE ?");
        }

        sql.append(" ORDER BY ").append(sortField).append(" ").append(orderField);
        sql.append(" LIMIT ? OFFSET ?");

        try (Connection conn = ds.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            int idx = 1;
            if (keyword != null && !keyword.isBlank()) {
                ps.setString(idx++, "%" + keyword + "%");
                ps.setString(idx++, "%" + keyword + "%");
            }
            ps.setInt(idx++, pagingSearchDTO.getPageSize());
            ps.setInt(idx, pagingSearchDTO.getOffset());

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(BookMapper.fromResultSetToRowViewModel(rs));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public int countAll(String keyword) {
        int total = 0;
        StringBuilder sql = new StringBuilder("SELECT COUNT(*) AS total FROM books");

        if (keyword != null && !keyword.isBlank()) {
            sql.append(" WHERE title LIKE ? OR author LIKE ?");
        }

        try (Connection conn = ds.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            if (keyword != null && !keyword.isBlank()) {
                ps.setString(1, "%" + keyword + "%");
                ps.setString(2, "%" + keyword + "%");
            }

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    total = rs.getInt("total");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return total;
    }

    @Override
    public boolean update(Book book) {
        String sql = "UPDATE books SET title=?, author=?, price=?, categoryId=?, thumbnail=?, description=? WHERE id=?";
        try (Connection conn = ds.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setDouble(3, book.getPrice());
            ps.setInt(4, book.getCategoryId());
            ps.setString(5, book.getThumbnail());
            ps.setString(6, book.getDescription());
            ps.setInt(7, book.getId());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean deleteById(int id) {
        String sql = "DELETE FROM books WHERE id=?";
        try (Connection conn = ds.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Book findByTitle(String title) {
        String sql = "SELECT * FROM books WHERE title=?";
        try (Connection conn = ds.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, title);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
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
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
