/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.security.MessageDigest;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.User;
import utils.DBContext;

/**
 *
 * @author duynu
 */
public class UserDAO extends DBContext {

    public UserDAO() {
        super();
    }

    public List<User> getAll() {
        String sql = "SELECT * FROM users";
        List<User> list = new ArrayList<>();
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String username = rs.getString("username");
                String password = rs.getString("password");
                
                int role = rs.getInt("role");

                list.add(new User(id, username, password, role));
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return list;
    }
    
    public String hashMD5(String pass) {
        try {
            MessageDigest mes = MessageDigest.getInstance("MD5");
            byte[] mesMD5 = mes.digest(pass.getBytes());
                //[0x0a, 0x7a, 0x12, 0x09,...]
            StringBuilder str = new StringBuilder();
            for (byte b : mesMD5) {
                //0x0a
                String ch = String.format("%02x", b);
                //0a
                str.append(ch);
            }
                //str = 0a7a1209
            return str.toString();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return "";
    }

    public User login(String user, String pass) {
        User u = new User();
        String spl = "select * from users where username=? and password = ?";

        try {
            PreparedStatement ps = conn.prepareStatement(spl);
            ps.setString(1, user);
            ps.setString(2, hashMD5(pass));
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int id = rs.getInt("id");
                String username = rs.getString("username");
                String password = rs.getString("password");
                
                int role = rs.getInt("role");
                u.setId(id);
                u.setUsername(username);
                u.setPassword(password);
          
                u.setRole(role);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return u;
    }

    public void registerUser(String username, String password, String fullname) {
        String sql = "INSERT INTO users (username, password, role) VALUES (?, ?, '1')"; // default role 1 for customer
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            //ps.setInt(4, 1); // Mặc định role 1 cho user
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("registerCustomer: " + e.getMessage());
        }

    }

    
    
    public boolean checkExist(String username) {
        String sql = "SELECT * FROM users WHERE username = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            return rs.next(); // nếu có dữ liệu => tồn tại
        } catch (Exception e) {
            System.out.println("checkExist: " + e.getMessage());
        }
        return false;
    }

    public int getUserID(){
        String sql = "SELECT MAX(id) AS maxID FROM [dbo].[users]";
        
        try{
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            if(rs.next()){
                return rs.getInt("maxID");
            }
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        
        return -1;
    }

    public void changePassword(int uid, String pass) {
        String sql = "UPDATE users SET password = ? \n"
                + "  Where id = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, pass);
            ps.setInt(2, uid);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("updateCustomer: " + e.getMessage());
        }
    }

}
