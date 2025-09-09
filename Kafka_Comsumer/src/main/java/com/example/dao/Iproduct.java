/*
package com.example.dao;

import com.example.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface Iproduct extends JpaRepository<Product,Integer> {

    @Query("SELECT p FROM Product p WHERE p.prod_Name = :name")
    Product findByProdName(@Param("name") String name);

}
*/
