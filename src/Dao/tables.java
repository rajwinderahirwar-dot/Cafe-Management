/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

import javax.swing.JOptionPane;

/**
 *
 * @author rajwi
 */
public class tables {
    public static void main(String[] args){
        try{
            String userTable = "create table users(Id int primary key AUTO_INCREMENT,name varchar(300),email varchar(200),password varchar(200),address varchar(300),securityQuestion varchar(200),answer varchar(300),mobileNumber varchar(10), status varchar(20), UNIQUE(email))";
            String adminDetails = "insert into users(name,email,password,address,securityQuestion,answer,mobileNumber,status) values('Admin','admin@gmail.com','admin','India','2.What is your favourite color?','red',1223344556,'true')";
            String Catergory = "create table category(id int primary key AUTO_INCREMENT, categoryname varchar(200))";
            String Product = "create table product(id int primary key AUTO_INCREMENT, name varchar(300), category varchar(300), price varchar(100))";
            String BillTable = "create table bill(id int primary key,name varchar(200),mobileNumber varchar(200),email varchar(200),date varchar(50),total varchar(200),createdBy varchar(200))";
            Dboperations.setDataorDelete(userTable, "Users Table created successfully");
            Dboperations.setDataorDelete(adminDetails, "Admin Table created successfully");
            Dboperations.setDataorDelete(Catergory, "Category Table created successfully");
            Dboperations.setDataorDelete(Product, "Product Table created successfully");
            Dboperations.setDataorDelete(BillTable, "Bill Table Created Successfully");
        }
        catch(Exception e)
        {
            JOptionPane.showMessageDialog(null, e);
        }
    }
}
