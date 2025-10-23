package com.example.bookstore;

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

@WebServlet("/delete-book")
public class DeleteBookServlet extends HttpServlet {
    private BookService bookService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        DataSource ds = DataSourceUtil.getDataSource();
        this.bookService = new BookServiceImpl(ds);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idParam = request.getParameter("id");

        if (idParam != null) {
            int id = Integer.parseInt(idParam);

            boolean success  = bookService.deleteById(id);

            if(success){
                response.sendRedirect(request.getContextPath() + "/book-list");
            }
        }
    }
}
