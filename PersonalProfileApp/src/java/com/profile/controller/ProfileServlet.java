package com.profile.controller;

import com.profile.model.ProfileBean;
import com.profile.dao.profileDAO;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.RequestDispatcher;

@WebServlet("/ProfileServlet")
public class ProfileServlet extends HttpServlet {

    private profileDAO profileDAO = new profileDAO();

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        // Create JavaBean object
        ProfileBean profile = new ProfileBean();

        // Receive information from HTML form
        profile.setName(request.getParameter("name"));
        profile.setStudentID(request.getParameter("studentId"));
        profile.setProgramme(request.getParameter("programme"));
        profile.setEmail(request.getParameter("email"));
        profile.setHobbies(request.getParameter("hobbies"));
        profile.setIntroduction(request.getParameter("introduction"));

        try {

            // Save profile into database
            boolean success = profileDAO.insertProfile(profile);

            if (success) {

                // Pass profile information to JSP
                request.setAttribute("profile", profile);

                // Forward request to JSP
                RequestDispatcher dispatcher =
                        request.getRequestDispatcher("profile.jsp");

                dispatcher.forward(request, response);

            } else {
                response.sendError(500, "Failed to save profile.");
            }

        } catch (SQLException e) {
            throw new ServletException("Database error", e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        try {

            List<ProfileBean> profiles;

            if ("search".equals(action)) {

                // Receive search keyword
                String keyword = request.getParameter("keyword");

                if (keyword == null) {
                    keyword = "";
                }

                // Search profiles from database
                profiles = profileDAO.searchProfiles(keyword);

            } else {

                // Retrieve all profiles from database
                profiles = profileDAO.getAllProfiles();
            }

            // Pass profile list to JSP
            request.setAttribute("profiles", profiles);

            // Forward request to JSP
            RequestDispatcher dispatcher =
                    request.getRequestDispatcher("viewProfiles.jsp");

            dispatcher.forward(request, response);

        } catch (SQLException e) {
            throw new ServletException("Database error", e);
        }
    }
}