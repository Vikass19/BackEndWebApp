package com.example.BackEndWebApp.model;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;

@Setter
@Getter

@Entity
public class ProductModel {
    @Id
    private int prodId;
    private String prodName;
    private int price;

    public ProductModel() {

    }

    public ProductModel(int prodId, String prodName , int price) {
        this.price = price;
        this.prodId = prodId;
        this.prodName = prodName;
    }

    @Override
    public String toString() {
        return "ProductModel{" +
                "prodId=" + prodId +
                ", prodName='" + prodName + '\'' +
                ", price=" + price +
                '}';
    }
}
