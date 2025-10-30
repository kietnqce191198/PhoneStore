/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.OrderItemDAO;
import dao.PaymentDAO;
import dao.PhoneDAO;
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
import model.OrderItem;
import model.Orders;
import model.Phone;

/**
 *
 * @author duynu
 */
@WebServlet(name = "OrderItemServlet", urlPatterns = {"/orderitem"})
public class OrderItemServlet extends HttpServlet {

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
            out.println("<title>Servlet OrderItemServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet OrderItemServlet at " + request.getContextPath() + "</h1>");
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

        OrderItemDAO odao = new OrderItemDAO();
        PhoneDAO pdao = new PhoneDAO();
        PaymentDAO pmdao = new PaymentDAO();
        List<Phone> listphone = pdao.getAllPhone();

        request.setAttribute("listphone", listphone);

        List<OrderItem> listitem = new ArrayList<>();
        int cus_id = Integer.parseInt(request.getParameter("cid"));
        Orders checkCusId = odao.checkCusInOrder(cus_id);

        if (checkCusId == null) {
            listitem = null;
        } else {
            System.out.println(cus_id);
            //lấy order_id mới nhất
            int order_id = checkCusId.getOrder_id();
            System.out.println("order_id: " + order_id);
            //kiểm tra xem order_id này đã thanh toán chưa
            boolean checkOrderId = pmdao.checkOrderIdInPayment(order_id);
            System.out.println(checkOrderId);
            if (checkOrderId) {
                listitem = null;
            } else {
                System.out.println(cus_id + cus_id);
                listitem = odao.getAllItemByCusId(cus_id, order_id);
                HttpSession session = request.getSession();
                session.setAttribute("listitem", listitem);
            }
        }

        String action = request.getParameter("action");

        if (action == null) {
            action = "updateitem";
        }

        if (action.equalsIgnoreCase("updateitem")) {

            request.getRequestDispatcher("cart.jsp").forward(request, response);
        } else if (action.equalsIgnoreCase("additem")) {

            request.getRequestDispatcher("phone.jsp").forward(request, response);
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
        OrderItemDAO odao = new OrderItemDAO();
        PhoneDAO pdao = new PhoneDAO();
        HttpSession session = request.getSession();
        String action = request.getParameter("action");
        int order_id = Integer.parseInt(request.getParameter("oid"));
        int phone_id = Integer.parseInt(request.getParameter("pid"));
        int cus_id = Integer.parseInt(request.getParameter("cid"));

        Phone phone = pdao.getPhoneById(phone_id);

        OrderItem orderitem = odao.getPhoneInOrderItem(phone_id, order_id);
        if (action.equalsIgnoreCase("increase")) {
            int quantity = orderitem.getQuantity();
            quantity = quantity + 1;

            if (quantity > phone.getStock()) {

                String errorCart = "Hiện tại " + phone.getName() + " còn " + phone.getStock() + " sản phẩm. Không thể tăng thêm.";
                session.setAttribute("errorCart", errorCart);
                response.sendRedirect("orderitem?action=updateitem&cid=" + cus_id);
                return;
            }

            odao.updateQuantity(order_id, phone_id, quantity);
            float sum = odao.getTotal(order_id);
            odao.updateOrder(order_id, sum);
            response.sendRedirect("orderitem?action=updateitem&cid=" + cus_id);
        } else if (action.equalsIgnoreCase("decrease")) {
            int quantity = orderitem.getQuantity();
            quantity = quantity - 1;

            //nếu số lượng khách chọn giảm xuống 0 thì xóa item khỏi giỏ hàng
            if (quantity == 0) {
                odao.deleteItem(phone_id, order_id);
                float sum = odao.getTotal(order_id);
                odao.updateOrder(order_id, sum);
                response.sendRedirect("orderitem?action=updateitem&cid=" + cus_id);
            } else {
                odao.updateQuantity(order_id, phone_id, quantity);
                float sum = odao.getTotal(order_id);
                odao.updateOrder(order_id, sum);
                response.sendRedirect("orderitem?action=updateitem&cid=" + cus_id);
            }

        } else if (action.equalsIgnoreCase("deleteitem")) {
            odao.deleteItem(phone_id, order_id);
            float sum = odao.getTotal(order_id);
            odao.updateOrder(order_id, sum);
            response.sendRedirect("orderitem?action=updateitem&cid=" + cus_id);

        } else if (action.equalsIgnoreCase("change")) {
            int quantity = Integer.parseInt(request.getParameter("quantity"));

            if (quantity > phone.getStock()) {
                String errorCart = "Hiện tại " + phone.getName() + " còn " + phone.getStock() + " sản phẩm.";
                session.setAttribute("errorCart", errorCart);
                response.sendRedirect("orderitem?action=updateitem&cid=" + cus_id);

            } else if (quantity == 0) {
                odao.deleteItem(phone_id, order_id);
                float sum = odao.getTotal(order_id);
                odao.updateOrder(order_id, sum);
                response.sendRedirect("orderitem?action=updateitem&cid=" + cus_id);
            }else{
                odao.updateQuantity(order_id, phone_id, quantity);
                float sum = odao.getTotal(order_id);
                odao.updateOrder(order_id, sum);
                response.sendRedirect("orderitem?action=updateitem&cid=" + cus_id);
            }
            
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
