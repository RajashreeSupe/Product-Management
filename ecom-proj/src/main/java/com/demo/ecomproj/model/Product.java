package com.demo.ecomproj.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;
//To create table we use Entity bcoz JPA needs Entity.

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {
    //Id as a primary key
    @Id
    //To Auto generate the Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String description;
    private String brand;
    private BigDecimal price;
    private String category;
    //Jackson Library is use to convert your object into JSON and vice versa.
    //@JsonFormat(shape= JsonFormat.Shape.STRING,pattern = "dd-MM-yyyy")
    private Date releaseDate;
    private boolean productAvailable;
    private int stockQuantity;

    private String imageName;
    private String imageType;
    //byte[] is use to store the image in database & as we want to store it in DB we have to store it in the form large object so we have use @LOB

    @Lob
    private byte[] imageDate;
}


