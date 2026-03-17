package com.klu;

public class MainApp {

 public static void main(String[] args) {

  ProductDAO dao = new ProductDAO();

  Product p1 = new Product("Laptop","Dell Laptop",60000,5);
  Product p2 = new Product("Mobile","Samsung Phone",20000,10);

  dao.insertProduct(p1);
  dao.insertProduct(p2);

  Product p = dao.getProduct(1);

  System.out.println("Product Name : "+p.getName());

  dao.updateProduct(1,65000,4);

  dao.deleteProduct(2);

  System.out.println("CRUD Completed");

 }
}