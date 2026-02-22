package org.example.dao;

import org.example.entity.Product;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDaoImpl implements ProductDao{
    String uname="postgres";
    String pass="";
    String url="jdbc:postgresql://localhost:5433/demo";

    @Override
    public List<Product> findAll() {
        List<Product>list=new ArrayList<>();
        String sql="select * from Product";

        try(Connection con= DriverManager.getConnection(url,uname,pass)){
            System.out.println("Connection established successfully");
            PreparedStatement ps=con.prepareStatement(sql);
            ResultSet rs=ps.executeQuery();

            while(rs.next()){
                int id=rs.getInt("id");
                String name=rs.getString("name");
                String brand=rs.getString("brand");
                String category=rs.getString("category");
                double price=rs.getDouble("price");
                double rating=rs.getDouble("rating");
                double discountPercentage=rs.getDouble("discountPercentage");
                Product product=new Product(id,name,price,brand,category,rating,discountPercentage);
                list.add(product);
            }
            // create statement
            // execute query
            // process result set

        }catch(SQLException e){
            throw new RuntimeException(e);
        }

        return list;

    }

    @Override
    public void findProductById(int id) {

    }

    @Override
    public void findProductByName(String name) {

    }

    @Override
    public void addProduct(Product product) {
        String sql = "insert into Product(id,name,price,brand,category,rating,discountPercentage) values(?,?,?,?,?,?,?)";

        try (Connection con = DriverManager.getConnection(url, uname, pass)) {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, product.getId());
            ps.setString(2, product.getName());
            ps.setDouble(3, product.getPrice());
            ps.setString(4, product.getBrand());
            ps.setString(5, product.getCategory());
            ps.setDouble(6, product.getRating());
            ps.setDouble(7, product.getDiscountPercentage());

            int effectedRows = ps.executeUpdate();
            System.out.println("Number of rows effected " + effectedRows);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteProductById(int id) {

    }

    @Override
    public void sortByCostAscending() {

    }

    @Override
    public void sortByCostDescending() {

    }

    @Override
    public void sortByDiscountAscending() {

    }

    @Override
    public void sortByDiscountDescending() {

    }

    @Override
    public void sortByRatingAscending() {

    }

    @Override
    public void sortByRatingDescending() {

    }

    @Override
    public List<Product> filterByName(String str) {
        return List.of();
    }

    @Override
    public List<Product> filterByBrand(String str) {
        return List.of();
    }

    @Override
    public List<Product> filterByCategory(String str) {
        return List.of();
    }

    @Override
    public List<Product> filterByMinMaxPrice(double min, double max) {
        return List.of();
    }
}
