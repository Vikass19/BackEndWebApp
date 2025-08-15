package com.example.BackEndWebApp.service;


import com.example.BackEndWebApp.model.ProductModel;
import com.example.BackEndWebApp.repository.ProductRepo;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

@Getter
@Service
public class ProductService {

    @Autowired
    ProductRepo repo;

//    List<ProductModel> products = new ArrayList<>(
//            Arrays.asList(
//
//                    new ProductModel(101 , "Iphone" , 50000) ,
//                    new ProductModel(102 , "Canon camera" , 70000) ,
//                    new ProductModel(103 , "Sneaker white" , 70000)
//            )
//    );

    public ProductModel getProductById(int prodId){
        return repo.findById(prodId)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + prodId));
    }


    public void addProduct(ProductModel prod){
        repo.save(prod);
    }

    public void updateProduct(ProductModel prod) {
        repo.save(prod);
//        int indx = 0;
//        for(int i = 0; i < products.size(); i++){
//            if(products.get(i).getProdId() == prod.getProdId()){
//                indx = i;
//                products.set(indx , prod);
//            }
//        }
    }

    public void deleteProduct(int id) {
        repo.deleteById(id);
//        products.removeIf(prod -> prod.getProdId() == id);
    }

    public List<ProductModel> getProducts() {
       return repo.findAll();
    }
}
