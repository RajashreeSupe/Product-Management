package com.demo.ecomproj.controller;


import com.demo.ecomproj.model.Product;
import com.demo.ecomproj.service.ProductService;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class productController {
    @Autowired
    private ProductService service;

    @GetMapping("/products")
    //Response Entity is use to get the Status Code as well as the list

//    public List<Product> getAllProduct(){
//        return service.getAllProducts();
//    }
    public ResponseEntity<List<Product>> getAllProduct(){
        return new ResponseEntity<>(service.getAllProducts(), HttpStatus.OK);
    }
    @GetMapping("/product/{id}")
//    public Product getProduct(@PathVariable int id){
//        return service.getProductById(id);
//    }
    public ResponseEntity<Product> getProduct(@PathVariable int id) {
        Product product = service.getProductById(id);

        if (product != null)
            return new ResponseEntity<>(product, HttpStatus.OK);
        else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    //we use request part bcoz we also want to send the image so we have divided it in 2 parts
    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestPart Product product,
                                        @RequestPart MultipartFile imageFile){
        try {
            Product product1 = service.addProduct(product, imageFile);
            return new ResponseEntity<>(product1 ,HttpStatus.CREATED);
        }
        catch(Exception e)
        {
            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @GetMapping("/product/{productId}/image")
    public ResponseEntity<byte[]> getImageByProductId(@PathVariable int productId){
        Product product = service.getProductById(productId);
        byte[] imageFile =product.getImageDate();
        return ResponseEntity.ok()
                .contentType(MediaType.valueOf(product.getImageType()))
                .body(imageFile);
    }

    @PutMapping("/product/{id}")
        public ResponseEntity<String> updateProduct(@PathVariable int id ,@RequestPart Product product,
        @RequestPart MultipartFile imageFile) {
        Product product1 = null;
        try {
            product1 = service.updateProduct(id ,product,imageFile);
        } catch (IOException e) {
            return new ResponseEntity<>("Failed To Update",HttpStatus.BAD_REQUEST);
        }
        if(product1 !=null)
            return new ResponseEntity<>("Updated",HttpStatus.OK);
            else
                return new ResponseEntity<>("Failed To Update",HttpStatus.BAD_REQUEST);
    }

    @DeleteMapping("/product/{id}")
   public ResponseEntity<String> deleteProduct(@PathVariable int id) {
        Product product = service.getProductById(id);
        if (product != null) {
            service.deleteProduct(id);
            return new ResponseEntity<>("Deleted",HttpStatus.OK);
        }
        else
            return new ResponseEntity<>("Product not Found",HttpStatus.NOT_FOUND);
    }
    @GetMapping("/products/search")

    public ResponseEntity<List<Product>> searchProducts(@RequestParam String keyword)
    {
        System.out.println("Searching with" +keyword);
        List<Product> products = service.searchProducts(keyword);
        return new  ResponseEntity<>(products,HttpStatus.OK);
    }
}
