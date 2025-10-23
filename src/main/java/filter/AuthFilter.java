package filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.User;

import java.io.IOException;

@WebFilter(urlPatterns = {"/book-list"})
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        // Ngăn trình duyệt cache trang sau khi logout
        resp.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        resp.setHeader("Pragma", "no-cache");
        resp.setDateHeader("Expires", 0);

        String path = req.getRequestURI().substring(req.getContextPath().length());
        HttpSession session = req.getSession(false);
        User user = (session != null) ? (User) session.getAttribute("user") : null;

        // Cho phép các trang public (login, static files, v.v.)
        if (path.startsWith("/login") || path.startsWith("/register") || path.startsWith("/css") || path.startsWith("/js")) {
            chain.doFilter(request, response);
            return;
        }

        // Nếu chưa đăng nhập
        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        // Kiểm tra quyền truy cập theo role
        if (path.startsWith("/book-list") && user.getRole() != 1) {
            // Không phải admin
            resp.sendRedirect(req.getContextPath() + "/access-denied.jsp");
            return;
        }

        if (path.startsWith("/user") && user.getRole() != 2) {
            // Không phải user thường
            resp.sendRedirect(req.getContextPath() + "/access-denied.jsp");
            return;
        }

        // Nếu hợp lệ thì cho qua
        chain.doFilter(request, response);
    }
}
