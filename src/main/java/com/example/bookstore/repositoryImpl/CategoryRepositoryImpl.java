package com.example.bookstore.repositoryImpl;

import com.example.bookstore.repository.CategoryRepository;
import model.Book;
import com.example.bookstore.repository.BookRepository;
import model.Category;
import model.DTO.PagingSearchDTO;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CategoryRepositoryImpl implements CategoryRepository {
    private final DataSource ds;

    public CategoryRepositoryImpl(DataSource ds) {
        this.ds = ds;
    }

    @Override
    public List<Category> findAll() {
        List<Category> list = new ArrayList<>();
        String sql = "SELECT * FROM category";
        try (Connection conn = ds.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Category(
                        rs.getInt("id"),
                        rs.getString("name")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public Category findById(int id) {
        String sql = "SELECT * FROM category WHERE id=?";
        try (Connection conn = ds.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Category(
                        rs.getInt("id"),
                        rs.getString("name")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean create(Category category) {
        String sql = "INSERT INTO category(name) VALUES(?)";
        try (Connection conn = ds.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, category.getName());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<Category> findAllPaged(PagingSearchDTO pagingSearchDTO) {
        List<Category> list = new ArrayList<>();
        String keyword = pagingSearchDTO.getKeyword();
        String sortField = pagingSearchDTO.getSortField();
        String orderField = pagingSearchDTO.getOrderField();

        if (sortField == null || !(sortField.equals("name"))) {
            sortField = "id";
        }
        if (orderField == null || !(orderField.equalsIgnoreCase("asc") || orderField.equalsIgnoreCase("desc"))) {
            orderField = "asc";
        }

        StringBuilder sql = new StringBuilder("SELECT * FROM category");
        if (keyword != null && !keyword.isBlank()) {
            sql.append(" WHERE name LIKE ?");
        }

        sql.append(" ORDER BY ").append(sortField).append(" ").append(orderField);
        sql.append(" LIMIT ? OFFSET ?");

        try (Connection conn = ds.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            int idx = 1;
            if (keyword != null && !keyword.isBlank()) {
                ps.setString(idx++, "%" + keyword + "%");
            }
            ps.setInt(idx++, pagingSearchDTO.getPageSize());
            ps.setInt(idx, pagingSearchDTO.getOffset());

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Category(
                            rs.getInt("id"),
                            rs.getString("name")
                    ));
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
        StringBuilder sql = new StringBuilder("SELECT COUNT(*) AS total FROM category");

        if (keyword != null && !keyword.isBlank()) {
            sql.append(" WHERE name LIKE ?");
        }

        try (Connection conn = ds.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            if (keyword != null && !keyword.isBlank()) {
                ps.setString(1, "%" + keyword + "%");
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
    public boolean update(Category category) {
        String sql = "UPDATE category SET name=? WHERE id=?";
        try (Connection conn = ds.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, category.getName());
            ps.setInt(2, category.getId());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean deleteById(int id) {
        String sql = "DELETE FROM category WHERE id=?";
        try (Connection conn = ds.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}

