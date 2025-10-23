package com.example.bookstore;

import model.Book;
import com.example.bookstore.Util.DataSourceUtil;
import com.example.bookstore.repositoryImpl.BookRepositoryImpl;
import com.example.bookstore.service.BookService;
import com.example.bookstore.serviceImpl.BookServiceImpl;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import javax.sql.DataSource;
import java.io.IOException;

@WebServlet("/view-book")
public class ViewBookServlet extends HttpServlet {
    private BookService bookService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        DataSource ds = DataSourceUtil.getDataSource();
        this.bookService = new BookServiceImpl(ds);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        DataSource ds = DataSourceUtil.getDataSource();
        int id = Integer.parseInt(req.getParameter("id"));

        Book book  = bookService.findById(id);

        if (book == null) {
            req.getRequestDispatcher("/notfound.jsp").forward(req, resp);
            return;
        }

        req.setAttribute("book", book);
        req.getRequestDispatcher("/view-book.jsp").forward(req, resp);
    }

}