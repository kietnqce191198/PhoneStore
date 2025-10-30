/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.jsp.jstl.sql.Result;
import model.OrderItem;
import model.Orders;
import utils.DBContext;

/**
 *
 * @author duynu
 */
public class OrderItemDAO extends DBContext {

    public OrderItemDAO() {
        super();
    }

    public Orders checkCusInOrder(int cid) {
        String sql = "SELECT TOP 1 id, customer_id, order_date, total_amount\n"
                + "FROM orders\n"
                + "WHERE customer_id = ?\n"
                + "ORDER BY id DESC;";

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, cid);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int orderid = rs.getInt("id");
                int cusid = rs.getInt("customer_id");
                Date date = rs.getDate("order_date");
                int total = rs.getInt("total_amount");

                return (new Orders(orderid, cusid, date, total));
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    public void updateOrder(int orderid, float sum) {
        String sql = "UPDATE orders SET total_amount = ? \n"
                + "  Where id = ?";

        try {
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setFloat(1, sum);
            ps.setInt(2, orderid);

            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void createOrder(int cid) {
        String sql = "INSERT INTO orders (customer_id) VALUES (?)";

        Date today = Date.valueOf(LocalDate.now());

        try {
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, cid);
            //ps.setDate(1, today);

            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void createOrderItem(int pid, int orderid, float price) {
        String sql = "INSERT INTO order_items (order_id, phone_id, quantity, unit_price) VALUES (?, ?, ?, ?)";

        try {
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, orderid);
            ps.setInt(2, pid);
            ps.setInt(3, 1);
            ps.setFloat(4, price);

            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public float getTotal(int orderid) {
        String sql = "SELECT\n"
                + "SUM(quantity * unit_price) AS total_amount\n"
                + "FROM \n"
                + "order_items\n"
                + "WHERE\n"
                + "order_id = ?\n"
                + "GROUP BY\n"
                + "order_id;";

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, orderid);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getFloat("total_amount");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return -1;
    }

    public OrderItem getPhoneInOrderItem(int pid, int orderid) {
        String sql = "SELECT order_items.*\n"
                + "FROM   order_items\n"
                + "WHERE (phone_id = ?) AND (order_id = ?)";

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, pid);
            ps.setInt(2, orderid);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                int id = rs.getInt("id");
                int order_id = rs.getInt("order_id");
                int phone_id = rs.getInt("phone_id");
                int quantity = rs.getInt("quantity");
                float price = rs.getInt("unit_price");

                return (new OrderItem(id, orderid, phone_id, quantity, price));
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    public void updateQuantity(int orderid, int pid, int quantity) {
        String sql = "UPDATE order_items SET quantity = ? WHERE order_id = ? AND phone_id = ?";

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, quantity);
            ps.setInt(2, orderid);
            ps.setInt(3, pid);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public List<OrderItem> getAllItemByCusId(int cid, int orderid) {
        String sql = "SELECT order_items.*\n"
                + "FROM   order_items INNER JOIN\n"
                + "             orders ON order_items.order_id = orders.id\n"
                + "WHERE (orders.customer_id = ?) AND (order_items.order_id = ?)";

        List<OrderItem> list = new ArrayList<>();
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, cid);
            ps.setInt(2, orderid);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                int order_id = rs.getInt("order_id");
                int phone_id = rs.getInt("phone_id");
                int quantity = rs.getInt("quantity");
                float price = rs.getFloat("unit_price");

                list.add(new OrderItem(id, order_id, phone_id, quantity, price));

            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return list;
    }

    public void deleteItem(int phone_id, int order_id) {
        String sql = "DELETE FROM order_items Where order_id = ? AND phone_id = ?";

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, order_id);
            ps.setInt(2, phone_id);

            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public int sumQuantity(int order_id) {
        String sql = "SELECT SUM(quantity) AS total_quantity\n"
                + "FROM [dbo].[order_items]\n"
                + "WHERE order_id = ?;";
        try{
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, order_id);
            ResultSet rs = ps.executeQuery();
            
            if(rs.next()){
                return rs.getInt("total_quantity");
            }
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        
        return 0;
    }

    public Orders getOrderById(int order_id) {
        String sql = "SELECT * FROM orders WHERE id =?";
        
        try{
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, order_id);
            
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                int id = rs.getInt("id");
                int cus_id = rs.getInt("customer_id");
                Date order_date = rs.getDate("order_date");
                int total = rs.getInt("total_amount");
                
                return (new Orders(order_id, cus_id, order_date, total));
            }
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        return null;
    }

    public List<OrderItem> getAllItemByOrderId(int order_id) {
        String sql = "SELECT * FROM order_items WHERE order_id = ?";
        List<OrderItem> list = new ArrayList<>();
        try{
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, order_id);
            
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                int id = rs.getInt("id");
                int orderid = rs.getInt("order_id");
                int phone_id = rs.getInt("phone_id");
                int quantity = rs.getInt("quantity");
                float price = rs.getFloat("unit_price");

                list.add(new OrderItem(id, orderid, phone_id, quantity, price));
                
            }
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        return list;
    }

}
