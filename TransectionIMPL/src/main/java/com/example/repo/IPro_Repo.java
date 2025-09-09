package com.example.repo;

import com.example.entity.ProductOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IPro_Repo extends JpaRepository<ProductOrder,Integer> {
}
