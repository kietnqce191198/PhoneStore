/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Customers;
import model.User;
import utils.DBContext;

/**
 *
 * @author duynu
 */
public class CustomersDAO extends DBContext {

    UserDAO udao = new UserDAO();

    public CustomersDAO() {
        super();
    }

    public List<Customers> getAll() {
        String sql = "SELECT * FROM customers";
        List<Customers> list = new ArrayList<>();
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("fullname");
                String phonenum = rs.getString("phonenumber");
                String address = rs.getString("address");
                int user_id = rs.getInt("user_id");

                list.add(new Customers(id, name, phonenum, address, user_id));
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return list;
    }

    public Customers getCustomersByUserID(int user_id) {

        String sql = "SELECT customers.id, customers.fullname, customers.phonenumber, customers.address, customers.user_id\n"
                + "FROM   customers\n"
                + "Where customers.user_id = ?";

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, user_id);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                int cus_id = rs.getInt("id");
                String name = rs.getString("fullname");
                String phonenumber = rs.getString("phonenumber");
                String address = rs.getString("address");
                int userid = rs.getInt("user_id");

                return (new Customers(cus_id, name, phonenumber, address, user_id));
                
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    public void updateCustomer(int cusid, String fullname, String phonenumber, String address) {
        String sql = "UPDATE customers SET fullname = ?, phonenumber = ?, address = ? \n"
                + "  Where id = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, fullname);
            ps.setString(2, phonenumber);
            ps.setString(3, address);
            ps.setInt(4, cusid);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("updateCustomer: " + e.getMessage());
        }
    }

    public void registerCustomer(String fullname, String phonenumber, String address) {

        String sql = "INSERT INTO customers (fullname, phonenumber, address, user_id) VALUES (?, ?, ?, ?)";

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, fullname);
            ps.setString(2, phonenumber);
            ps.setString(3, address);
            int userid = udao.getUserID();
            ps.setInt(4, userid);
            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public Customers getCustomersByID(int cus_id) {
        String sql = "SELECT * FROM customers WHERE id = ?";
        
        try{
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, cus_id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                int id = rs.getInt("id");
                String name = rs.getString("fullname");
                String phonenumber = rs.getString("phonenumber");
                String address = rs.getString("address");
                int u_id = rs.getInt("user_id");
                
                return (new Customers(id, name, phonenumber, address, u_id));
            }
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        return null;
    }
}
