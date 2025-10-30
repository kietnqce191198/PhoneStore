/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.CustomersDAO;
import dao.OrderItemDAO;
import dao.PaymentDAO;
import dao.UserDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;
import model.Customers;
import model.OrderItem;
import model.Orders;
import model.User;

/**
 *
 * @author duynu
 */
@WebServlet(name = "Login", urlPatterns = {"/login"})
public class Login extends HttpServlet {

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
            out.println("<title>Servlet Login</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet Login at " + request.getContextPath() + "</h1>");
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
        String referer = request.getHeader("Referer");

        if (referer == null) {
            referer = "phonehome";
        }
        request.setAttribute("referer", referer);
        request.getRequestDispatcher("login.jsp").forward(request, response);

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
        String user = request.getParameter("user");
        String pass = request.getParameter("pass");
        UserDAO udao = new UserDAO();
        OrderItemDAO odao = new OrderItemDAO();
        PaymentDAO pmdao = new PaymentDAO();
        CustomersDAO cdao = new CustomersDAO();
        User u = udao.login(user, pass);
        int user_id = u.getId();
        if (user_id != 0) {

            HttpSession session = request.getSession();
            session.setAttribute("user", u);
            Customers c = cdao.getCustomersByUserID(user_id);
            session.setAttribute("customer", c);
            int cus_id = c.getCus_id();

            List<OrderItem> listitem = new ArrayList<>();

            Orders checkCusId = odao.checkCusInOrder(cus_id);

            if (checkCusId == null) {
                listitem = null;
            } else {

                //lấy order_id mới nhất
                int order_id = checkCusId.getOrder_id();

                //kiểm tra xem order_id này đã thanh toán chưa
                boolean checkOrderId = pmdao.checkOrderIdInPayment(order_id);

                if (checkOrderId) {
                    listitem = null;
                } else {

                    listitem = odao.getAllItemByCusId(cus_id, order_id);
                    for (OrderItem oi : listitem) {

                    }
                    session.setAttribute("listitem", listitem);
                }
            }
            String referer = request.getParameter("referer");
            if(referer.contains("/register")){
                referer = "phonehome";
            }
            
            if(referer.contains("/customer")){
                referer = "phonehome";
            }
            if(referer.contains("/login")){
                referer = "phonehome";
            }
            response.sendRedirect(referer);

        } else {
            HttpSession session = request.getSession();
            session.setAttribute("err", "Invalid Username or Password");
            response.sendRedirect("login");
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
