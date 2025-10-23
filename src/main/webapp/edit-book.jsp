<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="model.Book" %>
<%@ page import="model.Category" %>
<%@ page import="java.util.List" %>
<%
    Book book = (Book) request.getAttribute("book");
%>
<html>
<head>
    <title>Chỉnh sửa sách</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.ckeditor.com/4.22.1/standard/ckeditor.js"></script>
</head>
<body class="bg-light">
<div class="container py-5">
    <h1 class="mb-4">✏️ Chỉnh sửa sách</h1>

    <form method="post" action="<%= request.getContextPath() %>/edit-book" enctype="multipart/form-data">
        <input type="hidden" name="id" value="<%= book.getId() %>">

        <div class="row">
            <div class="col-md-8">
                <div class="mb-3">
                    <label class="form-label">Tiêu đề</label>
                    <input type="text" class="form-control" name="title"
                           value="<%= book.getTitle() %>" required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Tác giả</label>
                    <input type="text" class="form-control" name="author"
                           value="<%= book.getAuthor() %>" required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Giá</label>
                    <input type="number" step="0.01" class="form-control"
                           name="price" value="<%= book.getPrice() %>" required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Thể loại</label>
                    <select name="categoryId" class="form-select" required>
                        <option value="">-- Chọn thể loại --</option>
                        <%
                            List<Category> categories = (List<Category>) request.getAttribute("categories");
                            for (Category c : categories) {
                        %>
                        <option value="<%= c.getId() %>" <%= (book.getCategoryId() == c.getId()) ? "selected" : "" %>>
                            <%= c.getName() %>
                        </option>
                        <% } %>
                    </select>
                </div>

                <div class="mb-3">
                    <label class="form-label">Mô tả</label>
                    <textarea id="description" name="description" class="form-control" rows="6">
                        <%= book.getDescription() %>
                    </textarea>
                </div>
            </div>

            <div class="col-md-4">
                <div class="mb-3 text-center">
                    <label class="form-label fw-semibold">Thumbnail</label><br>

                    <% if (book != null && book.getThumbnail() != null && !book.getThumbnail().isEmpty()) { %>
                    <img id="thumbPreview" class="img-fluid mb-2 border rounded shadow-sm"
                         src="<%= request.getContextPath() + "/" + book.getThumbnail() %>"
                         alt="Thumbnail" style="max-height: 250px; object-fit: contain;">
                    <% } else { %>
                    <img id="thumbPreview" class="img-fluid mb-2 border rounded shadow-sm"
                         src="https://via.placeholder.com/240x160?text=No+Image"
                         alt="Thumbnail" style="max-height: 250px; object-fit: contain;">
                    <% } %>

                    <input type="file" id="thumbnail" name="thumbnail" class="form-control" accept="image/*">
                    <small class="text-muted d-block mt-2">JPEG/PNG/WebP ≤ 5MB</small>
                </div>

            </div>
        </div>

        <div class="mt-3">
            <button type="submit" class="btn btn-success">💾 Lưu thay đổi</button>
            <a href="<%= request.getContextPath() %>/book-list" class="btn btn-secondary">⬅️ Quay lại</a>
        </div>
    </form>
</div>

<script>
    CKEDITOR.replace('description', {
        filebrowserUploadUrl: '<%= request.getContextPath() %>/upload-image',
        imageUploadUrl: '<%= request.getContextPath() %>/upload-image',
        extraPlugins: 'uploadimage',
        removePlugins: 'imagebase64',
        height: 320
    });


    const input = document.getElementById('thumbnail');
    const preview = document.getElementById('thumbPreview');

    if (input && preview) {
        input.addEventListener('change', function (e) {
            const file = e.target.files && e.target.files[0];
            if (!file) return;

            const url = URL.createObjectURL(file);
            preview.src = url;
        });
    }
</script>
</body>
</html>
