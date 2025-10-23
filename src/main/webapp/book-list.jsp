<%@ page import="model.Book" %>
<%@ page import="java.util.List" %>
<%@ page import="model.DTO.PagingSearchDTO" %>
<%@ page import="model.DTO.BookRowViewModel" %>
<%@ page import="model.DTO.Page" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Books</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container py-5">

    <%
        model.User user = (model.User) session.getAttribute("user");
        if (user != null) {
    %>
    <div class="d-flex justify-content-between align-items-center mb-4">
        <div>
            👋 Xin chào, <strong><%= user.getUsername() %></strong>
        </div>
        <a href="<%= request.getContextPath() %>/logout" class="btn btn-outline-danger">
            <i class="bi bi-box-arrow-right"></i> Đăng xuất
        </a>
    </div>
    <% } %>

    <h1 class="mb-4 text-center">📚 Danh sách Sách</h1>

    <form class="row g-2 mb-3" method="get" action="<%= request.getContextPath() %>/book-list">
        <div class="col-md-4">
            <input type="text" name="keyword" class="form-control" placeholder="Tìm theo tiêu đề hoặc tác giả"
                   value="<%= request.getParameter("keyword") != null ? request.getParameter("keyword") : "" %>">
        </div>
        <div class="col-md-3 d-flex gap-2">
            <button class="btn btn-primary" type="submit">
                <i class="bi bi-search"></i> Tìm kiếm
            </button>
            <a href="<%= request.getContextPath() %>/book-list" class="btn btn-secondary">Reset</a>
        </div>
    </form>

    <a href="<%= request.getContextPath() %>/add-book" class="btn btn-outline-success mb-3">
        <i class="bi bi-plus-circle"></i> Thêm sách mới
    </a>

    <%
        PagingSearchDTO pageRequest = (model.DTO.PagingSearchDTO) request.getAttribute("pageRequest");
        Page<BookRowViewModel> result = (Page<BookRowViewModel>) request.getAttribute("result");

        List<BookRowViewModel> bookList = result != null ? result.getData() : java.util.Collections.emptyList();
        int currentPage = result != null ? result.getCurrentPage() : 1;
        int totalPages = result != null ? result.getTotalPage() : 1;

        String keyword = pageRequest != null ? pageRequest.getKeyword() : "";
        String sortField = pageRequest != null ? pageRequest.getSortField() : "";
        String orderField = pageRequest != null ? pageRequest.getOrderField() : "asc";
        int pageIndex = currentPage;

        if (bookList != null && !bookList.isEmpty()) {
    %>
    <table class="table table-striped table-hover align-middle">
        <thead class="table-primary">
        <tr>
            <th>#</th>

            <th>
                <a href="?pageIndex=1&keyword=<%= keyword != null ? keyword : "" %>&sortField=title&orderField=<%= "title".equals(sortField) && "asc".equals(orderField) ? "desc" : "asc" %>">
                    Tiêu đề
                    <% if ("title".equals(sortField)) { %> <i class="bi <%= "asc".equals(orderField) ? "bi-caret-up-fill" : "bi-caret-down-fill" %>"></i> <% } %>
                </a>
            </th>

            <th>
                <a href="?pageIndex=1&keyword=<%= keyword != null ? keyword : "" %>&sortField=author&orderField=<%= "author".equals(sortField) && "asc".equals(orderField) ? "desc" : "asc" %>">
                    Tác giả
                    <% if ("author".equals(sortField)) { %>
                    <i class="bi <%= "asc".equals(orderField) ? "bi-caret-up-fill" : "bi-caret-down-fill" %>"></i>
                    <% } %>
                </a>
            </th>

            <th>
                <a href="?pageIndex=1&keyword=<%= keyword != null ? keyword : "" %>&sortField=price&orderField=<%= "price".equals(sortField) && "asc".equals(orderField) ? "desc" : "asc" %>">
                    Giá
                    <% if ("price".equals(sortField)) { %>
                    <i class="bi <%= "asc".equals(orderField) ? "bi-caret-up-fill" : "bi-caret-down-fill" %>"></i>
                    <% } %>
                </a>
            </th>

            <th>
                <a href="?pageIndex=1&keyword=<%= keyword %>&sortField=categoryName&orderField=<%= "categoryName".equals(sortField) && "asc".equals(orderField) ? "desc" : "asc" %>">
                    Thể loại
                    <% if ("categoryName".equals(sortField)) { %>
                    <i class="bi <%= "asc".equals(orderField) ? "bi-caret-up-fill" : "bi-caret-down-fill" %>"></i>
                    <% } %>
                </a>
            </th>

            <th class="text-end">Hành động</th>
        </tr>
        </thead>
        <tbody>
        <%
            int index = 1 + (pageIndex - 1) * 10; // hiển thị số thứ tự đúng với trang hiện tại
            for (BookRowViewModel book : bookList) {
        %>
        <tr>
            <td><%= index++ %></td>
            <td><%= book.getTitle() %></td>
            <td><%= book.getAuthor() %></td>
            <td><%= book.getPrice() %> ₫</td>
            <td><%= book.getCategoryName() %></td>
            <td class="text-end">
                <a href="<%= request.getContextPath() %>/view-book?id=<%= book.getId() %>" class="btn btn-sm btn-outline-primary">
                    <i class="bi bi-eye"></i>
                </a>
                <a href="<%= request.getContextPath() %>/edit-book?id=<%= book.getId() %>" class="btn btn-sm btn-outline-warning">
                    <i class="bi bi-pencil"></i>
                </a>
                <a href="<%= request.getContextPath() %>/delete-book?id=<%= book.getId() %>"
                   class="btn btn-sm btn-outline-danger"
                   onclick="return confirm('Bạn có chắc chắn muốn xóa sách này không?');">
                    <i class="bi bi-trash"></i>
                </a>
            </td>
        </tr>
        <% } %>
        </tbody>
    </table>
    <nav aria-label="Page navigation">
        <ul class="pagination justify-content-center mt-4">

            <li class="page-item <%= (currentPage == 1) ? "disabled" : "" %>">
                <a class="page-link"
                   href="?pageIndex=<%= currentPage - 1 %>&keyword=<%= keyword != null ? keyword : "" %>&sortField=<%= sortField != null ? sortField : "" %>&orderField=<%= orderField != null ? orderField : "" %>">
                    &laquo;
                </a>
            </li>

            <%
                for (int i = 1; i <= totalPages; i++) {
            %>
            <li class="page-item <%= (i == currentPage) ? "active" : "" %>">
                <a class="page-link"
                   href="?pageIndex=<%= i %>&keyword=<%= keyword != null ? keyword : "" %>&sortField=<%= sortField != null ? sortField : "" %>&orderField=<%= orderField != null ? orderField : "" %>">
                    <%= i %>
                </a>
            </li>
            <% } %>

            <li class="page-item <%= (currentPage == totalPages) ? "disabled" : "" %>">
                <a class="page-link"
                   href="?pageIndex=<%= currentPage + 1 %>&keyword=<%= keyword != null ? keyword : "" %>&sortField=<%= sortField != null ? sortField : "" %>&orderField=<%= orderField != null ? orderField : "" %>">
                    &raquo;
                </a>
            </li>
        </ul>
    </nav>


    <% } else { %>
    <div class="alert alert-warning text-center">Không có sách nào trong hệ thống.</div>
    <% } %>
</div>

</body>
</html>
