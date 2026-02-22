package org.example.dao;

import org.example.entity.Product;

import java.util.List;

public interface ProductDao {
    List<Product> findAll();
    void findProductById(int id);
    void findProductByName(String name);
    void addProduct(Product product);
    void deleteProductById(int id);
    void sortByCostAscending();
    void sortByCostDescending();
    void sortByDiscountAscending();
    void sortByDiscountDescending();
    void sortByRatingAscending();
    void sortByRatingDescending();
    List<Product> filterByName(String str);
    List<Product> filterByBrand(String str);
    List<Product> filterByCategory(String str);
    List<Product>filterByMinMaxPrice(double min, double max);



}
