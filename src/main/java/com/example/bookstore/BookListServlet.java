package com.example.bookstore;

import com.example.bookstore.Util.DataSourceUtil;
import com.example.bookstore.Util.RequestUtil;
import com.example.bookstore.service.CategoryService;
import com.example.bookstore.serviceImpl.CategoryServiceImpl;
import jakarta.servlet.http.HttpSession;
import model.Book;
import com.example.bookstore.service.BookService;
import com.example.bookstore.serviceImpl.BookServiceImpl;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Category;
import model.DTO.BookRowViewModel;
import model.DTO.Page;
import model.DTO.PagingSearchDTO;

import javax.sql.DataSource;
import java.io.IOException;
import java.util.List;

@WebServlet("/book-list")
public class BookListServlet extends HttpServlet {
    private BookService bookService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        DataSource ds = DataSourceUtil.getDataSource();
        this.bookService = new BookServiceImpl(ds);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int pageIndex = RequestUtil.getInit(req, "pageIndex", 1);
        int pageSize = RequestUtil.getInit(req, "pageSize", 10);
        String keyword = RequestUtil.getString(req, "keyword", "");
        String sortField = RequestUtil.getString(req, "sortField", "");
        String orderField = RequestUtil.getString(req, "orderField", "");

        PagingSearchDTO pageRequest = new PagingSearchDTO(keyword, orderField, sortField, pageIndex, pageSize);
        Page<BookRowViewModel> result = bookService.findAllPaged(pageRequest);

        req.setAttribute("pageRequest", pageRequest);
        req.setAttribute("result", result);

        req.getRequestDispatcher("/book-list.jsp").forward(req, resp);
    }
}
