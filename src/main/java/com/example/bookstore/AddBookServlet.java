package com.example.bookstore;

import com.example.bookstore.Util.DataSourceUtil;
import com.example.bookstore.Util.FileUploadUtil;
import com.example.bookstore.service.CategoryService;
import com.example.bookstore.serviceImpl.CategoryServiceImpl;
import jakarta.servlet.http.Part;
import model.Book;
import com.example.bookstore.repositoryImpl.BookRepositoryImpl;
import com.example.bookstore.service.BookService;
import com.example.bookstore.serviceImpl.BookServiceImpl;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Category;

import javax.sql.DataSource;
import java.io.IOException;
import java.util.List;

import static java.sql.DriverManager.getConnection;

@WebServlet("/add-book")
public class AddBookServlet extends HttpServlet {
    private BookService bookService;
    private CategoryService categoryService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        DataSource ds = DataSourceUtil.getDataSource();
        this.bookService = new BookServiceImpl(ds);
        this.categoryService = new CategoryServiceImpl(ds);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Category> categories = categoryService.findAll();
        req.setAttribute("categories", categories);
        req.getRequestDispatcher("add-book.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        String title = req.getParameter("title");
        String author = req.getParameter("author");
        double price = Double.parseDouble(req.getParameter("price"));

        String categoryIdParam = req.getParameter("categoryId");
        Integer categoryId = null;
        if (categoryIdParam != null && !categoryIdParam.isBlank()) {
            categoryId = Integer.parseInt(categoryIdParam);
        }

        String description = req.getParameter("description");

        // Upload thumbnail
        Part thumbnailPart = req.getPart("thumbnail");
        String appPath = FileUploadUtil.safeAppRealPath(getServletContext());
        String thumbnailPath = null;

        if (thumbnailPart != null && thumbnailPart.getSize() > 0) {
            thumbnailPath = FileUploadUtil.uploadImageReturnPath(thumbnailPart, "images", appPath);
        }

        Book newBook = new Book(0, title, author, price, categoryId, thumbnailPath, description);
        boolean success = bookService.create(newBook);

        if (success) {
            resp.sendRedirect("book-list");
        } else {
            req.setAttribute("errorMessage", "Failed to add book. Please try again.");
            req.getRequestDispatcher("add-book.jsp").forward(req, resp);
        }
    }
}
