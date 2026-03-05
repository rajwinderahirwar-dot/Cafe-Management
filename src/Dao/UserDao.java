/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

import Models.User;
import javax.swing.JOptionPane;
import java.sql.*;
import java.util.ArrayList;

/**
 *
 * @author rajwi
 */
public class UserDao {
    
    public static void save(User users) {
        String query = "insert into users(name,email,password,address,securityQuestion,answer,mobileNumber,status)values('" + users.getName() + "','" + users.getEmail() + "','" + users.getPassword() + "','" + users.getAddress() + "','" + users.getSecurityQuestion() + "','" + users.getAnswer() + "','" + users.getMobileno() + "','false')";
        Dboperations.setDataorDelete(query, "Resgistered Successfully! wait for Admin approval!");
    }
    
    public static User login(String email, String password) {
        User users = null;
        try {
            ResultSet rs = Dboperations.getData("select * from users where email='" + email + "' and password='" + password + "'");
            while (rs.next()) {
                users = new User();
                users.setStatus(rs.getString("status"));
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
        return users;
    }
    
    public static User getSecurityQuestion(String Email) {
        User users = null;
        try {
            ResultSet rs = Dboperations.getData("select * from users where email='" + Email + "'");
            while (rs.next()) {
                users = new User();
                users.setSecurityQuestion(rs.getString("securityQuestion"));
                users.setAnswer(rs.getString("answer"));
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
        return users;
    }

    public static void update(String Email, String newPassword) {
        String query = "update users set password='" + newPassword + "' where email='" + Email + "'";
        Dboperations.setDataorDelete(query, "Password changed Successfully");
    }
    
    public static ArrayList<User> getAllRecords(String email) {
        ArrayList<User> arrayList = new ArrayList<>();
        try {
            ResultSet rs = Dboperations.getData("select * from users where email like '%" + email + "%'");
            while (rs.next()) {
                User users = new User();
                users.setId(rs.getInt("id"));
                users.setName(rs.getString("name"));
                users.setEmail(rs.getString("email"));
                users.setMobileno(rs.getString("mobileNumber"));
                users.setAddress(rs.getString("address"));
                users.setSecurityQuestion(rs.getString("securityQuestion"));
                users.setStatus(rs.getString("status"));
                arrayList.add(users);
                
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
        return arrayList;
    }

    public static void verifyUser(String email) {
        try {
            Connection con = ConnectionProvider.getCon();
            PreparedStatement pst = con.prepareStatement("update users set status='true' where email=?");
            
            pst.setString(1, email);
            pst.executeUpdate();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }

    public static void changepassword(String email, String oldPassword, String newPassword) {
        try {
            ResultSet rs = Dboperations.getData("select * from users where email = '" + email + "' and password ='" + oldPassword + "'");
            if (rs.next()) {
                update(email, newPassword);
            } else {
                JOptionPane.showMessageDialog(null, "Old password is wrong");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }
    
    public static void changeSecurityQuestion(String email,String password,String SecurityQuestion,String answer)
    {
        try
        {
            ResultSet rs = Dboperations.getData("select * from users where email = '"+email+"' and password='"+password+"'");
            if(rs.next())
            {
                update(email, SecurityQuestion, answer);
            }
            else
            {
                JOptionPane.showMessageDialog(null, "Password is wrong!");
            }
        }
        catch(Exception e)
        {
            JOptionPane.showMessageDialog(null, e);
        }
    }
    public static void update(String email,String SecurityQuestion , String answer)
    {
        String query = "update users set SecurityQuestion='"+SecurityQuestion+"',answer='"+answer+"',where email='"+email+"'";
        Dboperations.setDataorDelete(query, "Security Question changed Successfully");
    }
}
