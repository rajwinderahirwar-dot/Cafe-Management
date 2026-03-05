/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

import Models.Product;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import java.sql.*;

public class ProductDao {
    
    public static void save(Product product) {
        String query = "insert into product(name,category,price) values('" + product.getProductName() + "','" + product.getProductCategory() + "','" + product.getProductPrice() + "')";
        Dboperations.setDataorDelete(query, "Product Added Successfully");
    }
    
    public static ArrayList<Product> getAllRecords() {
        ArrayList<Product> arraylist = new ArrayList();
        try {
            ResultSet rs = Dboperations.getData("select * from product");
            while (rs.next()) {
                Product product = new Product();
                product.setProductId(rs.getInt("id"));
                product.setProductName(rs.getString("name"));
                product.setProductCategory(rs.getString("category"));
                product.setProductPrice(rs.getString("price"));
                arraylist.add(product);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e);
        }
        return arraylist;
    }
    
    public static void update(Product product) {
        String query = "update product set name = '" + product.getProductName() + "',category = '" + product.getProductCategory() + "',price = '" + product.getProductPrice() + "' where id = '" + product.getProductId() + "'";
        Dboperations.setDataorDelete(query, "Product Updated Successfully");
    }
    
    public static void delete(String id) {
        String query = "delete from product where id = '" + id + "'";
        Dboperations.setDataorDelete(query, "Product Deleted Successfully");
    }
    
    public static ArrayList<Product> getAllRecordsByCategory(String category) {
        ArrayList<Product> arraylist = new ArrayList<>();
        try {
            ResultSet rs = Dboperations.getData("select * from product where category='" + category + "'");
            while (rs.next()) {
                Product product = new Product();
                product.setProductName(rs.getString("name"));
                arraylist.add(product);
                
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
        return arraylist;
    }
    
    public static ArrayList<Product> filterProductByName(String name, String category) {
        ArrayList<Product> arraylist = new ArrayList<>();
        try {
            ResultSet rs = Dboperations.getData("select * from product where name like'%" + name + "%' and category ='" + category + "' ");
            while (rs.next()) {
                Product product = new Product();
                product.setProductName(rs.getString("name"));
                arraylist.add(product);
                
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
        return arraylist;
    }
    
    public static Product getProductByname(String name) {
        Product product = new Product();
        try {
            ResultSet rs = Dboperations.getData("select * from product where name ='" + name + "'");
            while(rs.next())
            {
                product.setProductName(rs.getString(2));
                product.setProductCategory(rs.getString(3));
                product.setProductPrice(rs.getString(4));
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, name);
        }
        return product;
        
    }
    
}
