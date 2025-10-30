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
import model.Payments;
import model.Phone;

/**
 *
 * @author duynu
 */
@WebServlet(name = "PaymentServlet", urlPatterns = {"/payment"})
public class PaymentServlet extends HttpServlet {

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
            out.println("<title>Servlet PaymentServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet PaymentServlet at " + request.getContextPath() + "</h1>");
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
        PhoneDAO pdao = new PhoneDAO();
        OrderItemDAO odao = new OrderItemDAO();
        PaymentDAO pmdao = new PaymentDAO();
        List<Phone> listphone = pdao.getAllPhone();
        request.setAttribute("listphone", listphone);
        String action = request.getParameter("action");

        if (action.equalsIgnoreCase("payment")) {
            int order_id = Integer.parseInt(request.getParameter("oid"));
            Orders order = odao.getOrderById(order_id);
            request.setAttribute("order", order);
            request.getRequestDispatcher("payment.jsp").forward(request, response);
            
        }else if(action.equalsIgnoreCase("history")){
            int cus_id = Integer.parseInt(request.getParameter("cid"));
            List<Orders> listorder = pmdao.getOrderByCusomerId(cus_id);
            List<Payments> listpayment = new ArrayList<>();
            List<OrderItem> listpayitem = new ArrayList<>();
            for(Orders o : listorder){
                int order_id = o.getOrder_id();
                List<Payments> list = pmdao.getAllPaymentByOrderId(order_id);
                listpayment.addAll(list);
            }
            
            if(listpayment != null && !listpayment.isEmpty()){
                for(Payments p : listpayment){
                    int order_id = p.getOrder_id();
                    List<OrderItem> list = odao.getAllItemByOrderId(order_id);
                    listpayitem.addAll(list);
                }
            }
            
            
            request.setAttribute("listorder", listorder);
            request.setAttribute("listpayment", listpayment);
            request.setAttribute("listpayitem", listpayitem);
            
            
            request.getRequestDispatcher("history.jsp").forward(request, response);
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
        PaymentDAO pmdao = new PaymentDAO();
        PhoneDAO pdao = new PhoneDAO();
        
        
        
        int order_id = Integer.parseInt(request.getParameter("oid"));
        String method = request.getParameter("method");
        Orders order = odao.getOrderById(order_id);
        int total = order.getTotal_amount();

        pmdao.paymentOrder(order_id, method, total);
        
        List<OrderItem> listitem = odao.getAllItemByOrderId(order_id);
        
        for(OrderItem oi : listitem){
            Phone p = pdao.getPhoneById(oi.getPhoneid());
            int id = p.getId();
            int stock = p.getStock() - oi.getQuantity();
            
            pdao.updateStock(id, stock);
        }
        
        HttpSession session = request.getSession();
        session.setAttribute("listitem", null);
        response.sendRedirect("phonehome");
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
