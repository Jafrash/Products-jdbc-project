package org.example.ui;

import org.example.dao.ProductDao;
import org.example.dao.ProductDaoImpl;
import org.example.entity.Product;

import java.util.List;


    //TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
    // click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
    public class UserInterface {
        public static void main(String[] args) {
            ProductDao productDao = new ProductDaoImpl();
            productDao.addProduct(new Product(1, "iPhone 13", 70500, "Apple", "SmartPhone", 9.4, 4.5));
            productDao.addProduct(new Product(2, "Galaxy S21", 55000, "Samsung", "SmartPhone", 8.9, 4.3));
            productDao.addProduct(new Product(3, "Pixel 6", 45000, "Google", "SmartPhone", 8.5, 4.0));
            productDao.addProduct(new Product(4, "OnePlus 9", 43000, "OnePlus", "SmartPhone", 8.7, 4.2));
            productDao.addProduct(new Product(5, "Xperia 1 III", 90000, "Sony", "SmartPhone", 8.3, 4.1));

            List<Product>list=productDao.findAll();
            list.stream().forEach((p)-> System.out.println("ID : "+p.getId()+" - Name : "+p.getName()+" - Brand : "+p.getBrand()+" - Category : "+p.getCategory()+" - Cost : "+p.getPrice()+" - Rating : "+p.getRating()+" - Discount Percentage : "+p.getDiscountPercentage()));
            
        }
    }

