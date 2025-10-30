/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.PhoneDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.List;
import model.Phone;

/**
 *
 * @author duynu
 */
@WebServlet(name = "AdminServlet", urlPatterns = {"/admin"})
public class AdminServlet extends HttpServlet {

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
            out.println("<title>Servlet AdminServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet AdminServlet at " + request.getContextPath() + "</h1>");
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

        List<Phone> list = pdao.getAllPhone();
        if(action == null){
            action = "edit";
        }
        if (action.equalsIgnoreCase("edit")) {
            request.setAttribute("listphone", list);
            request.getRequestDispatcher("edit.jsp").forward(request, response);
        } else if (action.equalsIgnoreCase("update")) {
            int phone_id = Integer.parseInt(request.getParameter("pid"));
            Phone phone = pdao.getPhoneById(phone_id);
            
            request.setAttribute("phone", phone);
            request.getRequestDispatcher("admin_update.jsp").forward(request, response);
        }else if(action.equalsIgnoreCase("create")){
            request.getRequestDispatcher("admin_create.jsp").forward(request, response);
        }else if(action.equalsIgnoreCase("delete")){
            int phone_id = Integer.parseInt(request.getParameter("pid"));
            Phone phone = pdao.getPhoneById(phone_id);
            
            request.setAttribute("phone", phone);
            request.getRequestDispatcher("admin_delete.jsp").forward(request, response);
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

        PhoneDAO pdao = new PhoneDAO();
        String action = request.getParameter("action");

        List<Phone> list = pdao.getAllPhone();
        List<Phone> listphone = new ArrayList<>();

        if (action == null) {
            action = "search";
        }

        if (action.equalsIgnoreCase("search")) {
            String search = request.getParameter("search").trim();
            for (Phone p : list) {
                if (p.getName().toLowerCase().contains(search.toLowerCase())) {
                    System.out.println("thêm");
                    listphone.add(p);
                }
            }
            System.out.println(search);
            for (Phone p : listphone) {
                System.out.println(p.getName());
            }

            request.setAttribute("listphone", listphone);
            request.getRequestDispatcher("edit.jsp").forward(request, response);
            
        } else if (action.equalsIgnoreCase("update")) {
            int id = Integer.parseInt(request.getParameter("pid"));
            String name = request.getParameter("pName");
            int price = Integer.parseInt(request.getParameter("pPrice"));
            String description = request.getParameter("pDescription");
            int brand_id = Integer.parseInt(request.getParameter("brand"));
            int stock = Integer.parseInt(request.getParameter("pStock"));
            String img = request.getParameter("pImg");

            pdao.updatePhone(id, name, price, description, brand_id, stock, img);

            response.sendRedirect("admin");
        }else if(action.equalsIgnoreCase("delete")){
            int id = Integer.parseInt(request.getParameter("pid"));
            
            pdao.deletePhone(id);
            response.sendRedirect("admin");
        }else if(action.equalsIgnoreCase("create")){
            String name = request.getParameter("pName");
            int price = Integer.parseInt(request.getParameter("pPrice"));
            String description = request.getParameter("pDescription");
            int brand_id = Integer.parseInt(request.getParameter("brand"));
            int stock = Integer.parseInt(request.getParameter("pStock"));
            String img = request.getParameter("pImg");
            
            pdao.createPhone(name, price, description, brand_id, stock, img);
            
            response.sendRedirect("admin");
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
