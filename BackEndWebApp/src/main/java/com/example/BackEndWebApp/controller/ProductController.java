package com.example.BackEndWebApp.controller;

import com.example.BackEndWebApp.model.ProductModel;
import com.example.BackEndWebApp.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {
     @Autowired
    ProductService service;

     @RequestMapping("/products")
     public List<ProductModel> getProducts(){
         return service.getProducts();
     }

     @RequestMapping("/products/{prodId}")
     public ProductModel getProductById( @PathVariable int prodId ){
         return service.getProductById(prodId);
     }
     @PostMapping("/products")
     public void addProduct( @RequestBody ProductModel prod){
         System.out.println(prod);
         service.addProduct(prod);
     }

     @PutMapping("/update")
    public void updateProduct(@RequestBody ProductModel prod){
         service.updateProduct(prod);
     }
    @DeleteMapping("/delete/{id}")
     public void deleteProduct(@PathVariable int id){
         System.out.println("deleted product");
         service.deleteProduct(id);
     }

}
