package com.example.bookstore;

import com.example.bookstore.Util.DataSourceUtil;
import com.example.bookstore.Util.FileUploadUtil;
import com.example.bookstore.service.CategoryService;
import com.example.bookstore.serviceImpl.CategoryServiceImpl;
import jakarta.servlet.annotation.MultipartConfig;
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

@WebServlet("/edit-book")
@MultipartConfig(
        fileSizeThreshold = 1024 * 1024 * 1, // 1MB
        maxFileSize = 1024 * 1024 * 10,      // 10MB
        maxRequestSize = 1024 * 1024 * 50    // 50MB
)
public class EditBookServlet extends HttpServlet {
    private BookService bookService;
    private CategoryService categoryService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        DataSource ds = DataSourceUtil.getDataSource();
        this.bookService = new BookServiceImpl(ds);
        this.categoryService = new CategoryServiceImpl(ds);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idParam = req.getParameter("id");
        if (idParam != null) {
            int id = Integer.parseInt(idParam);
            Book book  = bookService.findById(id);
            List<Category> categories = categoryService.findAll();
            req.setAttribute("categories", categories);

            req.setAttribute("book", book);
            req.getRequestDispatcher("/edit-book.jsp").forward(req, resp);
        } else {
            resp.sendRedirect(req.getContextPath() + "/book-list");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        String title = req.getParameter("title");
        String author = req.getParameter("author");
        double price = Double.parseDouble(req.getParameter("price"));
        int categoryId = Integer.parseInt(req.getParameter("categoryId"));
        String description = req.getParameter("description");

        Part thumbnailPart = req.getPart("thumbnail");
        String appPath = FileUploadUtil.safeAppRealPath(getServletContext());

        Book oldBook = bookService.findById(id);
        String thumbnailPath = oldBook.getThumbnail();

        if (thumbnailPart != null && thumbnailPart.getSize() > 0) {
            String newPath = FileUploadUtil.uploadImageReturnPath(thumbnailPart, "images", appPath);
            if (newPath != null && !newPath.isBlank()) {
                thumbnailPath = newPath;
            }
        }

        Book book = new Book(id, title, author, price, categoryId, thumbnailPath, description);
        bookService.update(book);
        resp.sendRedirect(req.getContextPath() + "/book-list");
    }
}
