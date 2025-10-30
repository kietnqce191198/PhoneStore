/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.CustomersDAO;
import dao.UserDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Customers;
import model.User;

/**
 *
 * @author duynu
 */
@WebServlet(name = "CustomersServlet", urlPatterns = {"/customers"})
public class CustomersServlet extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet CustomersServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet CustomersServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if (action == null) {
            action = "uptate";
        }

        if (action.equalsIgnoreCase("pass")) {
            request.getRequestDispatcher("password.jsp").forward(request, response);

        } else {
            request.getRequestDispatcher("update.jsp").forward(request, response);
        }

    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        CustomersDAO cdao = new CustomersDAO();
        UserDAO udao = new UserDAO();
        
        String action = request.getParameter("action");

        if (action == null) {
            action = "update";
        }

        if (action.equalsIgnoreCase("pass")) {
            int uid = Integer.parseInt(request.getParameter("uid"));
            String current_pass = request.getParameter("currentpass");
            String username = request.getParameter("user");
            String pass1 = request.getParameter("pass_1");
            String pass2 = request.getParameter("pass_2");
            
            User u = udao.login(username, current_pass);
            
            if(u.getId() == 0){
                request.getSession().setAttribute("error_pass", "mật khẩu hiện tại không đúng");
                response.sendRedirect("customers?action=pass");
                return;
            }
            
            if (pass1.equalsIgnoreCase(pass2)) {
                String password = udao.hashMD5(pass1); 
                udao.changePassword(uid, password);
                response.sendRedirect("login");

            } else {
                
                request.getSession().setAttribute("change_error", "mật khẩu không khớp");
                response.sendRedirect("customers?action=pass");
            }

        } else {
            int cusid = Integer.parseInt(request.getParameter("cusid"));
            String name = request.getParameter("fullname");
            String phonenum = request.getParameter("phonenumber");
            String address = request.getParameter("address");

            HttpSession session = request.getSession();
            cdao.updateCustomer(cusid, name, phonenum, address);
            Customers c = cdao.getCustomersByUserID(cusid);
            session.setAttribute("customer", c);
            response.sendRedirect("phonehome");
        }

    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
