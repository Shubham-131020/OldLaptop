package com.example.service;

import com.example.entity.ProductOrder;
import com.example.repo.IPro_Repo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
@Service
public class ProductOrderService {
   @Autowired
    private IPro_Repo iProRepo;



    public void saveImage(MultipartFile file) throws IOException {
        ProductOrder po=new ProductOrder();
        po.setProImage(file.getBytes());
        iProRepo.save(po);
    }
    public ProductOrder getSavedImg(Integer id)
    {
        return iProRepo.findById(id).get();
    }
}
