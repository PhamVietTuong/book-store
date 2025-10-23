<%@ page import="model.Book" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>View book</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet"
          integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
</head>
<body class="bg-light">

<div class="container py-5">
    <h2 class="text-center mb-4">📖 Chi tiết sách</h2>

    <%
        Book book = (Book) request.getAttribute("book");
        if (book != null) {
    %>
    <div class="card shadow-lg mx-auto" style="max-width: 600px;">
        <div class="card-body">
            <h3 class="card-title text-primary"><%= book.getTitle() %></h3>
            <p class="card-text"><strong>Tác giả:</strong> <%= book.getAuthor() %></p>
            <p class="card-text"><strong>Giá:</strong> <%= book.getPrice() %> ₫</p>

            <a href="<%= request.getContextPath() %>/book-list" class="btn btn-outline-secondary mt-3">
                ⬅ Quay lại danh sách
            </a>
        </div>
    </div>
    <%
    } else {
    %>
    <div class="alert alert-danger text-center">
        ❌ Không tìm thấy thông tin sách.
    </div>
    <a href="<%= request.getContextPath() %>/book-list" class="btn btn-outline-secondary mt-3">
        ⬅ Quay lại danh sách
    </a>
    <% } %>
</div>

</body>
</html>
