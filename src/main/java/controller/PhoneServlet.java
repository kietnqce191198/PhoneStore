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
import java.util.List;
import model.OrderItem;
import model.Orders;
import model.Phone;

/**
 *
 * @author duynu
 */
@WebServlet(name = "PhoneServlet", urlPatterns = {"/phone"})
public class PhoneServlet extends HttpServlet {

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
            out.println("<title>Servlet PhoneServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet PhoneServlet at " + request.getContextPath() + "</h1>");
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
        String action = request.getParameter("action");

        if (action == null) {
            request.getRequestDispatcher("phone.jsp").forward(request, response);
        } else if (action.equalsIgnoreCase("apple")) {
//            List<Phone> listphone = pdao.getAllPhone();
//            request.setAttribute("listphone", listphone);
            List<Phone> listtype = pdao.getAllType(action);
            request.setAttribute("listapple", listtype);
            request.getRequestDispatcher("phoneApple.jsp").forward(request, response);

        } else if (action.equalsIgnoreCase("samsung")) {
            List<Phone> listtype = pdao.getAllType(action);
            request.setAttribute("listsamsung", listtype);
            request.getRequestDispatcher("phoneSamsung.jsp").forward(request, response);

        } else if (action.equalsIgnoreCase("xiaomi")) {
            List<Phone> listtype = pdao.getAllType(action);
            request.setAttribute("listxiaomi", listtype);
            request.getRequestDispatcher("phoneXiaomi.jsp").forward(request, response);

        } else if (action.equalsIgnoreCase("oppo")) {
            List<Phone> listtype = pdao.getAllType(action);
            request.setAttribute("listoppo", listtype);
            request.getRequestDispatcher("phoneOppo.jsp").forward(request, response);

        } else if (action.equalsIgnoreCase("vivo")) {
            List<Phone> listtype = pdao.getAllType(action);
            request.setAttribute("listvivo", listtype);
            request.getRequestDispatcher("phoneVivo.jsp").forward(request, response);
        } else if (action.equalsIgnoreCase("addtocart")) {
            //nhấn vào giỏ hàng
            OrderItemDAO odao = new OrderItemDAO();
            PaymentDAO pmdao = new PaymentDAO();
            //lấy id phone và customer
            int cid = Integer.parseInt(request.getParameter("cid"));
            int pid = Integer.parseInt(request.getParameter("pid"));
            //kiểm tra customer có tạo đơn hàng chưa
            Orders checkCusId = odao.checkCusInOrder(cid);

            //láy thông tin sản phẩm bằng phone_id
            Phone phone = pdao.getPhoneById(pid);

            if (checkCusId == null) {//chưa tạo đơn 
                //Tạo đơn hàng mới
                odao.createOrder(cid);
                //Tạo xong lấy order_id
                checkCusId = odao.checkCusInOrder(cid);
                int orderid = checkCusId.getOrder_id();
                //lấy đơn giá
                float price = phone.getPrice();
                //Tạo orderItem mới
                odao.createOrderItem(pid, orderid, price);
                float sum = odao.getTotal(orderid);
                odao.updateOrder(orderid, sum);

            } else {//tạo đơn rồi
                //lấy order_id mới nhất
                int order_id = checkCusId.getOrder_id();
                //kiểm tra xem order_id này đã thanh toán chưa
                boolean checkOrderId = pmdao.checkOrderIdInPayment(order_id);

                if (checkOrderId) {//order_id đã thanh toán rồi
                    //Tạo đơn mới (order_id mới)
                    odao.createOrder(cid);
                    //lấy order_id mới tạo
                    checkCusId = odao.checkCusInOrder(cid);
                    int orderid = checkCusId.getOrder_id();
                    float price = phone.getPrice();
                    //Tạo order_item
                    odao.createOrderItem(pid, orderid, price);
                    //cập nhật total(số lượng đang là 1)
                    float sum = odao.getTotal(orderid);
                    odao.updateOrder(orderid, sum);

                } else {
                    //lấy order_id mới nhất. Tới đây tức là đã có sẵn đơn này rồi
                    float price = phone.getPrice();
                    //check xem item mới có trùng với item(phone_id) có sẵn trong order_id không
                    OrderItem checkPhoneId = odao.getPhoneInOrderItem(pid, order_id);

                    if (checkPhoneId != null) {//có phone_id này rồi
                        int quantity = checkPhoneId.getQuantity();
                        quantity = quantity + 1;
                        odao.updateQuantity(order_id, pid, quantity);
                        float sum = odao.getTotal(order_id);
                        odao.updateOrder(order_id, sum);
                    } else {//chưa có phone_id này
                        //Tạo item mới
                        odao.createOrderItem(pid, order_id, price);
                        float sum = odao.getTotal(order_id);
                        odao.updateOrder(order_id, sum);
                    }

                }
            }
            
            request.getRequestDispatcher("orderitem?action=additem&cid="+cid).forward(request, response);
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
        processRequest(request, response);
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
