<%@ page import="model.Category" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Thêm sách mới</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.ckeditor.com/4.22.1/standard/ckeditor.js"></script>
</head>
<body class="bg-light">
<div class="container py-5">
    <h2 class="mb-4">📘 Thêm sách mới</h2>

    <form action="add-book" method="post" enctype="multipart/form-data">
        <div class="mb-3">
            <label class="form-label">Tiêu đề</label>
            <input type="text" name="title" class="form-control" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Tác giả</label>
            <input type="text" name="author" class="form-control" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Giá</label>
            <input type="number" step="0.01" name="price" class="form-control" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Thể loại</label>
            <select name="categoryId" class="form-select">
                <option value="">-- Chọn thể loại --</option>
                <%
                    List<Category> categories = (List<Category>) request.getAttribute("categories");
                    if (categories != null) {
                        for (Category c : categories) {
                %>
                <option value="<%= c.getId() %>"><%= c.getName() %></option>
                <%
                        }
                    }
                %>
            </select>
        </div>

        <div class="mb-3">
            <label class="form-label">Thumbnail</label>
            <input type="file" name="thumbnail" class="form-control" accept="image/*">
        </div>

        <div class="mb-3">
            <label class="form-label">Mô tả</label>
            <textarea name="description" id="description" class="form-control" rows="6"></textarea>
        </div>

        <button type="submit" class="btn btn-primary">Lưu sách</button>
        <a href="book-list" class="btn btn-secondary">Quay lại</a>
    </form>
</div>

<script>
    CKEDITOR.replace('description', {
        filebrowserUploadUrl: '<%= request.getContextPath() %>/upload-image',
        imageUploadUrl: '<%= request.getContextPath() %>/upload-image',
        extraPlugins: 'uploadimage',
        removePlugins: 'imagebase64',
        height: 300
    });
</script>
</body>
</html>
