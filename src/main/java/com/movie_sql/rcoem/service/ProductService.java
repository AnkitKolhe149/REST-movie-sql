package com.movie_sql.rcoem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.movie_sql.rcoem.repository.productrepository;
import com.movie_sql.rcoem.product;

@Service
public class ProductService {
@Autowired
private productrepository repository;
	
	public product saveproduct(product product) {
		return repository.save(product);
	}
	
	public List<product>getproduct(){
		return repository.findAll();
	}
	
	public product getProductById(int id) {
        return repository.findById(id).orElse(null);
    }

    public String deleteproduct(int id) {
        if (!repository.existsById(id)) {
            return "Movie not found !! " + id;
        }

        repository.deleteById(id);
        return "Movie removed !! " + id;
    }

    public product updateproduct(product product) {
        if (!repository.existsById(product.getId())) {
            return null;
        }

        return repository.save(product);
    }
}

