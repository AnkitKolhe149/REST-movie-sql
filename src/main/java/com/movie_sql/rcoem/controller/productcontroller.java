//package com.movie_sql.rcoem.controller;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.CrossOrigin;
//import org.springframework.web.bind.annotation.DeleteMapping;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PutMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.movie_sql.rcoem.service.ProductService;
//import com.movie_sql.rcoem.product;
//
//
//@RestController
//@RequestMapping("/api/v1/products")
//@CrossOrigin(origins = "http://localhost:3000")
//public class productcontroller {
//
//    @Autowired
//    private ProductService service;
//
//  
//
//    @PostMapping("/add")
//    public product addProduct(@RequestBody product product) {
//        return service.saveproduct(product);
//    }
//
//    
//
//    @GetMapping("/all")
//    public List<product> findAllProducts() {
//        return service.getproduct();
//    }
//
//   
//
//    @GetMapping("/find/{id}")
//    public product findProductById(@PathVariable int id) {
//        return service.getProductById(id);
//    }
//
// 
//
//    @PutMapping("/update")
//    public product updateProduct(@RequestBody product product) {
//        return service.updateproduct(product);
//    }
//
//
//    @DeleteMapping("/delete/{id}")
//    public String deleteProduct(@PathVariable int id) {
//        return service.deleteproduct(id);
//    }
//}
//
//
//
///*
// * Endpoints
//Method		Endpoint					Purpose
//POST		/api/v1/products/add		Add Product
//GET			/api/v1/products/all		Get All Products
//GET			/api/v1/products/find/1		Get Product By ID
//PUT			/api/v1/products/update		Update Product
//DELETE		/api/v1/products/delete/1	Delete Product
//*
// */
//package com.movie_sql.rcoem.controller;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import com.movie_sql.rcoem.service.ProductService;
//import com.movie_sql.rcoem.product;
//
//import jakarta.validation.Valid;
//
//@RestController
//@RequestMapping("/api/v1/products")
//@CrossOrigin(origins = "http://localhost:3000")
//public class productcontroller {
//
//    @Autowired
//    private ProductService service;
//
//    // ✅ Add Product
//    @PostMapping("/add")
//    public ResponseEntity<product> addProduct(@Valid @RequestBody product product) {
//        product savedProduct = service.saveproduct(product);
//        return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
//    }
//
//    // ✅ Get All Products
//    @GetMapping("/all")
//    public ResponseEntity<List<product>> findAllProducts() {
//        List<product> products = service.getproduct();
//        return ResponseEntity.ok(products);
//    }
//
//    // ✅ Get Product By ID
//    @GetMapping("/find/{id}")
//    public ResponseEntity<product> findProductById(@PathVariable int id) {
//        product product = service.getProductById(id);
//        if (product != null) {
//            return ResponseEntity.ok(product);
//        } else {
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
//        }
//    }
//
//    // ✅ Update Product
//    @PutMapping("/update")
//    public ResponseEntity<product> updateProduct(@Valid @RequestBody product product) {
//        product updatedProduct = service.updateproduct(product);
//        if (updatedProduct != null) {
//            return ResponseEntity.ok(updatedProduct);
//        } else {
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
//        }
//    }
//
//    // ✅ Delete Product
//    @DeleteMapping("/delete/{id}")
//    public ResponseEntity<String> deleteProduct(@PathVariable int id) {
//        String result = service.deleteproduct(id);
//        if (result.contains("deleted")) {
//            return ResponseEntity.ok(result);
//        } else {
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(result);
//        }
//    }
//}

package com.movie_sql.rcoem.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import com.movie_sql.rcoem.service.ProductService;
import com.movie_sql.rcoem.product;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/products")
@CrossOrigin(origins = "http://localhost:3000")
public class productcontroller {

    @Autowired
    private ProductService service;

    // ✅ Add Product
    @PostMapping("/add")
    public ResponseEntity<product> addProduct(@Valid @RequestBody product product) {
        product savedProduct = service.saveproduct(product);
        return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
    }

    // ✅ Get All Products
    @GetMapping("/all")
    public ResponseEntity<List<product>> findAllProducts() {
        return ResponseEntity.ok(service.getproduct());
    }

    // ✅ Get Product By ID
    @GetMapping("/find/{id}")
    public ResponseEntity<product> findProductById(@PathVariable int id) {
        product product = service.getProductById(id);
        return (product != null) ? ResponseEntity.ok(product) : ResponseEntity.notFound().build();
    }

    // ✅ Update Product
    @PutMapping("/update")
    public ResponseEntity<product> updateProduct(@Valid @RequestBody product product) {
        product updatedProduct = service.updateproduct(product);
        return (updatedProduct != null) ? ResponseEntity.ok(updatedProduct) : ResponseEntity.notFound().build();
    }

    // ✅ Delete Product
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable int id) {
        String result = service.deleteproduct(id);
        return result.contains("deleted") ? ResponseEntity.ok(result) : ResponseEntity.status(HttpStatus.NOT_FOUND).body(result);
    }

    // ✅ Validation Error Handler (inside controller)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach(error -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }
}

