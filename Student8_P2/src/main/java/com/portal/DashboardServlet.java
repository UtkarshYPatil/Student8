package com.portal;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

// one servlet for the three dashboards; the URL decides which role is needed
@WebServlet({"/admin", "/student", "/faculty"})
public class DashboardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String requiredRole = request.getServletPath().substring(1); // "/admin" -> "admin"

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("role") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }
        if (!requiredRole.equals(session.getAttribute("role"))) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "You are not allowed to open the " + requiredRole + " dashboard.");
            return;
        }
        request.getRequestDispatcher("/WEB-INF/views/" + requiredRole + ".jsp").forward(request, response);
    }
}
