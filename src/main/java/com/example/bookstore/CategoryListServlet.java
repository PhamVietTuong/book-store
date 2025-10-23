package com.example.bookstore;

import com.example.bookstore.Util.DataSourceUtil;
import com.example.bookstore.Util.RequestUtil;
import com.example.bookstore.service.CategoryService;
import com.example.bookstore.serviceImpl.CategoryServiceImpl;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Category;
import model.DTO.Page;
import model.DTO.PagingSearchDTO;

import javax.sql.DataSource;
import java.io.IOException;

@WebServlet("/category-list")
public class CategoryListServlet extends HttpServlet {
    private CategoryService categoryService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        DataSource ds = DataSourceUtil.getDataSource();
        this.categoryService = new CategoryServiceImpl(ds);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int pageIndex = RequestUtil.getInit(req, "pageIndex", 1);
        int pageSize = RequestUtil.getInit(req, "pageSize", 10);
        String keyword = RequestUtil.getString(req, "keyword", "");
        String sortField = RequestUtil.getString(req, "sortField", "");
        String orderField = RequestUtil.getString(req, "orderField", "");

        PagingSearchDTO pageRequest = new PagingSearchDTO(keyword, orderField, sortField, pageIndex, pageSize);
        Page<Category> result = categoryService.findAllPaged(pageRequest);

        req.setAttribute("pageRequest", pageRequest);
        req.setAttribute("result", result);

        req.getRequestDispatcher("/category-list.jsp").forward(req, resp);
    }
}
