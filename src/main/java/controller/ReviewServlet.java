/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.CustomersDAO;
import dao.PhoneDAO;
import dao.ReviewDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.List;
import model.Customers;
import model.Phone;
import model.Reviews;

/**
 *
 * @author duynu
 */
@WebServlet(name = "ReviewServlet", urlPatterns = {"/review"})
public class ReviewServlet extends HttpServlet {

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
            out.println("<title>Servlet ReviewServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet ReviewServlet at " + request.getContextPath() + "</h1>");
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
        PhoneDAO pdao = new PhoneDAO();
        ReviewDAO rdao = new ReviewDAO();
        CustomersDAO cdao = new CustomersDAO();
        
        List<Phone> listphone = pdao.getAllPhone();

        if (action == null) {
            action = "review";
        }

        if (action.equalsIgnoreCase("review")) {
            System.out.println("review");
            request.setAttribute("listphone", listphone);
            
            request.getRequestDispatcher("review.jsp").forward(request, response);
        } else if (action.equalsIgnoreCase("readreview")) {
            int phone_id = Integer.parseInt(request.getParameter("pid"));

            List<Reviews> listreview = rdao.getAllReviewByPhoneId(phone_id);
            List<Customers> listcustomer = new ArrayList<>();
            
            for(Reviews r : listreview){
                int cus_id = r.getCus_id();
                
                Customers c = cdao.getCustomersByID(cus_id);
                listcustomer.add(c);
            }
            
            Phone phone = pdao.getPhoneById(phone_id);

            request.setAttribute("listcustomer", listcustomer);
            request.setAttribute("listreview", listreview);
            request.setAttribute("phone", phone);

            request.getRequestDispatcher("comment.jsp").forward(request, response);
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

        ReviewDAO rdao = new ReviewDAO();
        String action = request.getParameter("action");

        if (action == null) {
            action = "postcomment";
        }

        if (action.equalsIgnoreCase("postcomment")) {

            int phone_id = Integer.parseInt(request.getParameter("pid"));
            int cus_id = Integer.parseInt(request.getParameter("cid"));
            String comment = request.getParameter("comment");

            rdao.createReview(phone_id, cus_id, comment);
            response.sendRedirect("review?action=readreview&pid=" + phone_id);

        }else if(action.equalsIgnoreCase("deletecomment")){
            int review_id = Integer.parseInt(request.getParameter("review_id"));
            int phone_id = Integer.parseInt(request.getParameter("pid")); 
            rdao.deleteRivew(review_id);
            response.sendRedirect("review?action=readreview&pid=" + phone_id);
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
