<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Gửi Email với File Đính Kèm</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            padding: 20px;
        }

        .container {
            background: white;
            border-radius: 15px;
            box-shadow: 0 20px 60px rgba(0,0,0,0.3);
            max-width: 700px;
            width: 100%;
            padding: 40px;
        }

        h1 {
            color: #667eea;
            text-align: center;
            margin-bottom: 10px;
            font-size: 28px;
        }

        .subtitle {
            text-align: center;
            color: #666;
            margin-bottom: 30px;
            font-size: 14px;
        }

        .form-group {
            margin-bottom: 20px;
        }

        label {
            display: block;
            margin-bottom: 8px;
            color: #333;
            font-weight: 600;
            font-size: 14px;
        }

        input[type="text"],
        input[type="email"],
        textarea {
            width: 100%;
            padding: 12px 15px;
            border: 2px solid #e0e0e0;
            border-radius: 8px;
            font-size: 14px;
            transition: all 0.3s;
            font-family: inherit;
        }

        input[type="text"]:focus,
        input[type="email"]:focus,
        textarea:focus {
            outline: none;
            border-color: #667eea;
            box-shadow: 0 0 0 3px rgba(102, 126, 234, 0.1);
        }

        textarea {
            resize: vertical;
            min-height: 120px;
        }

        .file-input-wrapper {
            position: relative;
            overflow: hidden;
            display: inline-block;
            width: 100%;
        }

        .file-input-wrapper input[type="file"] {
            position: absolute;
            left: -9999px;
        }

        .file-input-label {
            display: flex;
            align-items: center;
            justify-content: center;
            padding: 12px 20px;
            background: #f8f9fa;
            border: 2px dashed #667eea;
            border-radius: 8px;
            cursor: pointer;
            transition: all 0.3s;
            color: #667eea;
            font-weight: 600;
        }

        .file-input-label:hover {
            background: #e8ecff;
            border-color: #5568d3;
        }

        .file-input-label svg {
            margin-right: 10px;
        }

        .file-name {
            margin-top: 8px;
            font-size: 12px;
            color: #666;
            font-style: italic;
        }

        .help-text {
            font-size: 12px;
            color: #999;
            margin-top: 5px;
        }

        .btn-submit {
            width: 100%;
            padding: 15px;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            border: none;
            border-radius: 8px;
            font-size: 16px;
            font-weight: 600;
            cursor: pointer;
            transition: all 0.3s;
            margin-top: 10px;
        }

        .btn-submit:hover {
            transform: translateY(-2px);
            box-shadow: 0 10px 25px rgba(102, 126, 234, 0.4);
        }

        .btn-submit:active {
            transform: translateY(0);
        }

        .alert {
            padding: 15px;
            border-radius: 8px;
            margin-bottom: 20px;
            font-size: 14px;
        }

        .alert-success {
            background: #d4edda;
            color: #155724;
            border: 1px solid #c3e6cb;
        }

        .alert-error {
            background: #f8d7da;
            color: #721c24;
            border: 1px solid #f5c6cb;
        }

        .row {
            display: flex;
            gap: 15px;
        }

        .col {
            flex: 1;
        }

        @media (max-width: 600px) {
            .row {
                flex-direction: column;
            }

            .container {
                padding: 25px;
            }
        }
    </style>
</head>
<body>
<div class="container">
    <h1>📧 Gửi Email</h1>
    <p class="subtitle">Gửi email với file đính kèm dễ dàng</p>

    <%
        String message = request.getParameter("message");
        String status = request.getParameter("status");
        if (message != null) {
    %>
    <div class="alert alert-<%= "success".equals(status) ? "success" : "error" %>">
        <%= message %>
    </div>
    <% } %>

    <form action="email" method="post" enctype="multipart/form-data">
        <div class="form-group">
            <label for="to">Người nhận *</label>
            <input type="email" id="to" name="to" required
                   placeholder="example@email.com">
            <div class="help-text">Nhiều email cách nhau bởi dấu phẩy</div>
        </div>

        <div class="row">
            <div class="col">
                <div class="form-group">
                    <label for="cc">CC</label>
                    <input type="text" id="cc" name="cc"
                           placeholder="cc@email.com">
                </div>
            </div>
            <div class="col">
                <div class="form-group">
                    <label for="bcc">BCC</label>
                    <input type="text" id="bcc" name="bcc"
                           placeholder="bcc@email.com">
                </div>
            </div>
        </div>

        <div class="form-group">
            <label for="subject">Tiêu đề *</label>
            <input type="text" id="subject" name="subject" required
                   placeholder="Nhập tiêu đề email">
        </div>

        <div class="form-group">
            <label for="textBody">Nội dung (Text) *</label>
            <textarea id="textBody" name="textBody" required
                      placeholder="Nhập nội dung email..."></textarea>
        </div>

        <div class="form-group">
            <label for="htmlBody">Nội dung (HTML - tùy chọn)</label>
            <textarea id="htmlBody" name="htmlBody"
                      placeholder="<h1>Xin chào!</h1><p>Đây là nội dung HTML</p>"></textarea>
        </div>

        <div class="form-group">
            <label>File ảnh đính kèm</label>
            <div class="file-input-wrapper">
                <input type="file" id="imageFile" name="imageFile"
                       accept="image/*" onchange="displayFileName(this, 'imageName')">
                <label for="imageFile" class="file-input-label">
                    <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                        <path d="M21 15v4a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2v-4"></path>
                        <polyline points="17 8 12 3 7 8"></polyline>
                        <line x1="12" y1="3" x2="12" y2="15"></line>
                    </svg>
                    Chọn file ảnh
                </label>
            </div>
            <div id="imageName" class="file-name">Chưa chọn file</div>
        </div>

        <div class="form-group">
            <label>File đính kèm khác</label>
            <div class="file-input-wrapper">
                <input type="file" id="otherFile" name="otherFile"
                       onchange="displayFileName(this, 'otherName')">
                <label for="otherFile" class="file-input-label">
                    <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                        <path d="M21 15v4a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2v-4"></path>
                        <polyline points="17 8 12 3 7 8"></polyline>
                        <line x1="12" y1="3" x2="12" y2="15"></line>
                    </svg>
                    Chọn file bất kỳ
                </label>
            </div>
            <div id="otherName" class="file-name">Chưa chọn file</div>
        </div>

        <button type="submit" class="btn-submit">
            ✉️ Gửi Email Ngay
        </button>
    </form>
</div>

<script>
    function displayFileName(input, targetId) {
        const target = document.getElementById(targetId);
        if (input.files && input.files[0]) {
            const fileName = input.files[0].name;
            const fileSize = (input.files[0].size / 1024).toFixed(2);
            target.textContent = `📎 ${fileName} (${fileSize} KB)`;
            target.style.color = '#667eea';
        } else {
            target.textContent = 'Chưa chọn file';
            target.style.color = '#666';
        }
    }
</script>
</body>
</html>