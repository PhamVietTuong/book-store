package com.example.bookstore;

import com.example.bookstore.service.EmailService;
import com.example.bookstore.serviceImpl.SmtpEmailService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import model.EmailRequest;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@WebServlet("/email")
@MultipartConfig(
        maxFileSize = 1024 * 1024 * 10,      // 10MB
        maxRequestSize = 1024 * 1024 * 20,   // 20MB
        fileSizeThreshold = 1024 * 1024 * 2  // 2MB
)
public class EmailServlet extends HttpServlet {
    private EmailService emailService;

    @Override
    public void init() throws ServletException {
        super.init();
        emailService = new SmtpEmailService();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Set encoding
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        try {
            // Lấy thông tin từ form
            String to = request.getParameter("to");
            String cc = request.getParameter("cc");
            String bcc = request.getParameter("bcc");
            String subject = request.getParameter("subject");
            String textBody = request.getParameter("textBody");
            String htmlBody = request.getParameter("htmlBody");

            // Validate dữ liệu cơ bản
            if (to == null || to.trim().isEmpty()) {
                redirectWithMessage(response, "Vui lòng nhập email người nhận!", "error");
                return;
            }

            if (subject == null || subject.trim().isEmpty()) {
                redirectWithMessage(response, "Vui lòng nhập tiêu đề email!", "error");
                return;
            }

            if (textBody == null || textBody.trim().isEmpty()) {
                redirectWithMessage(response, "Vui lòng nhập nội dung email!", "error");
                return;
            }

            // Tạo EmailRequest object
            EmailRequest emailRequest = new EmailRequest();
            emailRequest.setTo(parseEmailList(to));
            emailRequest.setCc(parseEmailList(cc));
            emailRequest.setBcc(parseEmailList(bcc));
            emailRequest.setSubject(subject.trim());
            emailRequest.setTextBody(textBody.trim());

            if (htmlBody != null && !htmlBody.trim().isEmpty()) {
                emailRequest.setHtmlBody(htmlBody.trim());
            }

            // Lấy file đính kèm
            List<Part> attachments = new ArrayList<>();

            Part imagePart = request.getPart("imageFile");
            if (imagePart != null && imagePart.getSize() > 0) {
                attachments.add(imagePart);
            }

            Part otherPart = request.getPart("otherFile");
            if (otherPart != null && otherPart.getSize() > 0) {
                attachments.add(otherPart);
            }

            // Gửi email
            emailService.send(getServletContext(), emailRequest, attachments);

            // Thành công
            redirectWithMessage(response,
                    "✅ Email đã được gửi thành công đến " + to + "!",
                    "success");

        } catch (Exception e) {
            e.printStackTrace();
            redirectWithMessage(response,
                    "❌ Lỗi khi gửi email: " + e.getMessage(),
                    "error");
        }
    }

    /**
     * Parse danh sách email từ chuỗi, phân tách bởi dấu phẩy
     */
    private List<String> parseEmailList(String emailStr) {
        if (emailStr == null || emailStr.trim().isEmpty()) {
            return null;
        }

        return Arrays.stream(emailStr.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toList());
    }

    /**
     * Redirect về trang gửi email với thông báo
     */
    private void redirectWithMessage(HttpServletResponse response,
                                     String message,
                                     String status) throws IOException {
        try {
            String encodedMessage = URLEncoder.encode(message, "UTF-8");
            response.sendRedirect("email.jsp?message=" + encodedMessage + "&status=" + status);
        } catch (UnsupportedEncodingException e) {
            response.sendRedirect("email.jsp?message=Error&status=error");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Redirect về trang form nếu truy cập bằng GET
        response.sendRedirect("email.jsp");
    }
}
