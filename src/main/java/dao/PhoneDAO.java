/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Phone;
import utils.DBContext;

/**
 *
 * @author duynu
 */
public class PhoneDAO extends DBContext {

    public PhoneDAO() {
        super();
    }

    public List<Phone> getAllPhone() {
        String sql = "SELECT \n"
                + "    p.id,\n"
                + "    p.name,\n"
                + "    p.price,\n"
                + "    p.description,\n"
                + "    b.name AS brand_name,\n"
                + "    p.stock,\n"
                + "    p.image\n"
                + "FROM phones p\n"
                + "JOIN brands b ON p.brand_id = b.id;";

        List<Phone> list = new ArrayList<>();

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int price = rs.getInt("price");
                String description = rs.getString("description");
                String brand_name = rs.getString("brand_name");
                int stock = rs.getInt("stock");
                String image = rs.getString("image");

                list.add(new Phone(id, name, price, description, brand_name, stock, image));
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return list;
    }

    public List<Phone> getAllType(String action) {
        String sql = "SELECT \n"
                + "    p.id,\n"
                + "    p.name,\n"
                + "    p.price,\n"
                + "    p.description,\n"
                + "    b.name AS brand_name,\n"
                + "    p.stock,\n"
                + "    p.image\n"
                + "FROM phones p\n"
                + "JOIN brands b ON p.brand_id = b.id\n"
                + "WHERE b.name = ?;";
        List<Phone> list = new ArrayList<>();

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, action);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int price = rs.getInt("price");
                String description = rs.getString("description");
                String brand_name = rs.getString("brand_name");
                int stock = rs.getInt("stock");
                String image = rs.getString("image");

                list.add(new Phone(id, name, price, description, brand_name, stock, image));
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return list;
    }

    public Phone getPhoneById(int pid) {
        String sql = "SELECT phones.id, phones.name, phones.price, phones.description, brands.name AS brand, phones.stock, phones.image\n"
                + "FROM   brands INNER JOIN\n"
                + "             phones ON brands.id = phones.brand_id\n"
                + "WHERE (phones.id = ?)";

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, pid);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                int phoneid = rs.getInt("id");
                String name = rs.getString("name");
                int price = rs.getInt("price");
                String descrip = rs.getString("description");
                String brand = rs.getString("brand");
                int stock = rs.getInt("stock");
                String img = rs.getString("image");
                
                return (new Phone(pid, name, price, descrip, brand, stock, img));
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }
    
    public void createPhone(String name, int price, String description, int brand_id, int stock, String img) {
        String sql = "INSERT INTO phones (name, price, description, brand_id, stock, image) VALUES (?, ?, ?, ?, ?, ?)";
        
        try{
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, name);
            ps.setInt(2, price);
            ps.setString(3, description);
            ps.setInt(4, brand_id);
            ps.setInt(5, stock);
            ps.setString(6, img);
            
            
            ps.executeUpdate();
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

    public void updatePhone(int id, String name, int price, String description, int brand_id, int stock, String img) {
        String sql = "UPDATE phones SET name = ?, price = ?, description = ?, brand_id = ?, stock = ?, image = ? \n"
                + "  Where id = ?";
        
        try{
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, name);
            ps.setInt(2, price);
            ps.setString(3, description);
            ps.setInt(4, brand_id);
            ps.setInt(5, stock);
            ps.setString(6, img);
            ps.setInt(7, id);
            
            ps.executeUpdate();
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

    public void deletePhone(int id) {
        String sql = "DELETE FROM phones Where id = ?";
        
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            

            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void updateStock(int id, int stock) {
       String sql = "UPDATE phones SET stock = ?\n"
                + "  Where id = ?";
       
       try{
            PreparedStatement ps = conn.prepareStatement(sql);
           
            ps.setInt(1, stock);
            
            ps.setInt(2, id);
            
            ps.executeUpdate();
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

    


}
