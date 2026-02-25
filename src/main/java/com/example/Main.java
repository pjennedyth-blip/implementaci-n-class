package com.example;

public class Main {

    public static void main(String[] args) {

        
        Product product1 = new Product();
        product1.setId("P001");
        product1.setName("Mouse");
        product1.setPrice(50.5);
        product1.setStock(20);

        
        Product product2 = new Product("P002", "Teclado", 80.0, 15);

        
        System.out.println("Nombre del producto 1: " + product1.getName());
        System.out.println("Precio del producto 2: " + product2.getPrice());

        
        product2.setStock(10);

       
        System.out.println("\nInformación completa:");
        System.out.println(product1.toString());
        System.out.println(product2.toString());
    }
}
