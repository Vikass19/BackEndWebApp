package com.example.BackEndWebApp.repository;

import com.example.BackEndWebApp.model.ProductModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface ProductRepo extends JpaRepository<ProductModel , Integer> {

}
