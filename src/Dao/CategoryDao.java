/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;
import Models.Category;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import java.sql.*;

/**
 *
 * @author rajwi
 */
public class CategoryDao {
    public static void save(Category category)
    {
        String query = "insert into category(categoryname)values('"+category.getCategoryname()+"')";
        Dboperations.setDataorDelete(query, "Category Added successfully");
    }
    
    
    
    
    public static ArrayList<Category> getAllRecords()
    {
        ArrayList<Category> arraylist = new ArrayList<Category>();
        try
        {
            ResultSet rs = Dboperations.getData("select * from category");
            while(rs.next())
            {
                Category category = new Category();
                category.setId(rs.getInt("id"));
                category.setCategoryname(rs.getString("categoryname"));
                arraylist.add(category);
                
            }
        }
        catch(Exception e)
        {
            JOptionPane.showMessageDialog(null, e);
        }
        return arraylist;
    }
    
    
}
