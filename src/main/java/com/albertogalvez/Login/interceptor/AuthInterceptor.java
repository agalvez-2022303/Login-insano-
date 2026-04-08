package com.albertogalvez.Login.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HttpSession session = request.getSession();
        String uri = request.getRequestURI();

        // Permitir login, register, recursos estáticos, test, hola
        if (uri.equals("/login") || uri.equals("/register") ||
                uri.startsWith("/css/") || uri.startsWith("/js/") || uri.startsWith("/images/") ||
                uri.equals("/test") || uri.equals("/hola") || uri.equals("/h2-console") ||
                uri.startsWith("/h2-console")) {
            return true;
        }

        // Verificar usuario logueado
        if (session.getAttribute("user") == null) {
            response.sendRedirect("/login");
            return false;
        }

        return true;
    }
}