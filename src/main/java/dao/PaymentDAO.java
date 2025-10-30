/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Orders;
import model.Payments;
import utils.DBContext;

/**
 *
 * @author duynu
 */
public class PaymentDAO extends DBContext {

    public PaymentDAO() {
        super();
    }

    public boolean checkOrderIdInPayment(int orderid) {
        String sql = "SELECT * FROM payments WHERE order_id = ?";

        try {
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, orderid);

            ResultSet rs = ps.executeQuery();

            
            return rs.next();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return false;
    }

    public void paymentOrder(int order_id, String method, int total) {
        String sql = "INSERT INTO payments (order_id, method, amount) VALUES (?, ?, ?)";
        
        try{
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, order_id);
            ps.setString(2, method);
            ps.setInt(3, total);
            
            ps.executeUpdate();
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

    public List<Orders> getOrderByCusomerId(int cus_id) {
        String sql = "SELECT * FROM orders WHERE customer_id = ?";
        List<Orders> list = new ArrayList<>();
        try{
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, cus_id);
            
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                int order_id = rs.getInt("id");
                int customer_id = rs.getInt("customer_id");
                Date order_date = rs.getDate("order_date");
                int total = rs.getInt("total_amount");
                list.add(new Orders(order_id, cus_id, order_date, total));
            }
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        return list;
    }

    public List<Payments> getAllPaymentByOrderId(int order_id) {
        String sql = "SELECT * FROM payments WHERE order_id = ?";
        List<Payments> list = new ArrayList<>();
        
        try{
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, order_id);
            
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                int pay_id = rs.getInt("id");
                int orderid = rs.getInt("order_id");
                Date pay_date = rs.getDate("pay_date");
                int amount = rs.getInt("amount");
                String method = rs.getString("method");
                
                list.add(new Payments(pay_id, orderid, pay_date, amount, method));
            }
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        return list;
    }

}
