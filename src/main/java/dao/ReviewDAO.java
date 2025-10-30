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
import model.Reviews;
import utils.DBContext;

/**
 *
 * @author duynu
 */
public class ReviewDAO extends DBContext{

    public ReviewDAO() {
        super();
    }

    public List<Reviews> getAllReviewByPhoneId(int phone_id) {
        String sql = "SELECT * FROM reviews WHERE phone_id = ?";
        
        List<Reviews> list = new ArrayList<>();
        
        try{
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, phone_id);
            
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                int id = rs.getInt("id");
                int phoneid = rs.getInt("phone_id");
                int cus_id = rs.getInt("customer_id");
                String comment = rs.getString("comment");
                Date review_date = rs.getDate("review_date");
                
                list.add(new Reviews(id, phoneid, cus_id, comment, review_date));
            }
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        return list;
    }

    public void createReview(int phone_id, int cus_id, String comment) {
        String sql = "INSERT INTO reviews (phone_id, customer_id, comment) VALUES (?, ?, ?)";
        
        try{
           PreparedStatement ps = conn.prepareStatement(sql);
           ps.setInt(1, phone_id);
           ps.setInt(2, cus_id);
           ps.setString(3, comment);
           
           ps.executeUpdate();
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

    public void deleteRivew(int review_id) {
        String sql = "DELETE FROM reviews WHERE id = ?";
        
        try{
           PreparedStatement ps = conn.prepareStatement(sql);
           ps.setInt(1, review_id);
           
           
           ps.executeUpdate();
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
    
    
    
    
}
