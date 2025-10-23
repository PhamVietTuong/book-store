<%@ page import="model.Category" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Category List</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container py-5">

    <h1 class="mb-4 text-center">📂 Danh sách Danh mục</h1>

    <form class="row g-2 mb-3" method="get" action="<%= request.getContextPath() %>/category-list">
        <div class="col-md-4">
            <input type="text" name="keyword" class="form-control" placeholder="Tìm theo tên danh mục"
                   value="<%= request.getParameter("keyword") != null ? request.getParameter("keyword") : "" %>">
        </div>
        <div class="col-md-2">
            <select name="orderField" class="form-select">
                <option value="asc" <%= "asc".equals(request.getParameter("orderField")) ? "selected" : "" %>>Tăng dần</option>
                <option value="desc" <%= "desc".equals(request.getParameter("orderField")) ? "selected" : "" %>>Giảm dần</option>
            </select>
        </div>
        <div class="col-md-3 d-flex gap-2">
            <button class="btn btn-primary" type="submit">
                <i class="bi bi-search"></i> Tìm kiếm
            </button>
            <a href="<%= request.getContextPath() %>/category-list" class="btn btn-secondary">Reset</a>
        </div>
    </form>

    <a href="<%= request.getContextPath() %>/add-category" class="btn btn-outline-success mb-3">
        <i class="bi bi-plus-circle"></i> Thêm danh mục mới
    </a>

    <%
        model.DTO.PagingSearchDTO pageRequest = (model.DTO.PagingSearchDTO) request.getAttribute("pageRequest");
        model.DTO.Page<Category> result = (model.DTO.Page<Category>) request.getAttribute("result");

        List<Category> categoryList = result != null ? result.getData() : java.util.Collections.emptyList();
        int currentPage = result != null ? result.getCurrentPage() : 1;
        int totalPages = result != null ? result.getTotalPage() : 1;

        String keyword = pageRequest != null ? pageRequest.getKeyword() : "";
        String sortField = pageRequest != null ? pageRequest.getSortField() : "";
        String orderField = pageRequest != null ? pageRequest.getOrderField() : "asc";
        int pageIndex = currentPage;
    %>

    <% if (categoryList != null && !categoryList.isEmpty()) { %>
    <table class="table table-striped table-hover align-middle">
        <thead class="table-primary">
        <tr>
            <th>#</th>
            <th>
                <a href="?pageIndex=1&keyword=<%= keyword %>&sortField=name&orderField=<%= "name".equals(sortField) && "asc".equals(orderField) ? "desc" : "asc" %>">
                    Tên danh mục
                    <% if ("name".equals(sortField)) { %>
                    <i class="bi <%= "asc".equals(orderField) ? "bi-caret-up-fill" : "bi-caret-down-fill" %>"></i>
                    <% } %>
                </a>
            </th>
            <th class="text-end">Hành động</th>
        </tr>
        </thead>
        <tbody>
        <%
            int index = 1 + (pageIndex - 1) * 10;
            for (Category c : categoryList) {
        %>
        <tr>
            <td><%= index++ %></td>
            <td><%= c.getName() %></td>
            <td class="text-end">
                <a href="<%= request.getContextPath() %>/edit-category?id=<%= c.getId() %>" class="btn btn-sm btn-outline-warning">
                    <i class="bi bi-pencil"></i>
                </a>
                <a href="<%= request.getContextPath() %>/delete-category?id=<%= c.getId() %>"
                   class="btn btn-sm btn-outline-danger"
                   onclick="return confirm('Bạn có chắc chắn muốn xóa danh mục này không?');">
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
                <a class="page-link" href="?pageIndex=<%= currentPage - 1 %>&keyword=<%= keyword %>&sortField=<%= sortField %>&orderField=<%= orderField %>">&laquo;</a>
            </li>

            <%
                for (int i = 1; i <= totalPages; i++) {
            %>
            <li class="page-item <%= (i == currentPage) ? "active" : "" %>">
                <a class="page-link" href="?pageIndex=<%= i %>&keyword=<%= keyword %>&sortField=<%= sortField %>&orderField=<%= orderField %>"><%= i %></a>
            </li>
            <% } %>

            <li class="page-item <%= (currentPage == totalPages) ? "disabled" : "" %>">
                <a class="page-link" href="?pageIndex=<%= currentPage + 1 %>&keyword=<%= keyword %>&sortField=<%= sortField %>&orderField=<%= orderField %>">&raquo;</a>
            </li>
        </ul>
    </nav>

    <% } else { %>
    <div class="alert alert-warning text-center">Không có danh mục nào.</div>
    <% } %>

</div>
</body>
</html>
