package com.movie_sql.rcoem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.movie_sql.rcoem.product;

@Repository
public interface productrepository extends JpaRepository<product, Integer> {

    List<product> findByNameStartingWith(String name);
}

