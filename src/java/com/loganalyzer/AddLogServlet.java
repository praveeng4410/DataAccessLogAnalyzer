package com.loganalyzer;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/AddLogServlet")

public class AddLogServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        PrintWriter out = response.getWriter();

        try {

            int accessId =
            Integer.parseInt(request.getParameter("accessId"));

            String message =
            request.getParameter("message");

            String accessType = "";

            if(message.contains("Unauthorized")) {

                accessType = "Unauthorized";

            } else {

                accessType = "Authorized";
            }

            Connection con =
            DBConnection.getConnection();

            String query =
            "insert into access_logs values(?,?,?)";

            PreparedStatement ps =
            con.prepareStatement(query);

            ps.setInt(1, accessId);
            ps.setString(2, accessType);
            ps.setString(3, message);

            int i = ps.executeUpdate();

            if(i > 0) {

                response.sendRedirect("display.jsp");

            } else {

                out.println("Insertion Failed");
            }

        } catch(Exception e) {

            out.println(e);

            e.printStackTrace();
        }
    }
}