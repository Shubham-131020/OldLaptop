package com.example.controller;

import com.example.entity.Employee;
import com.example.service.IEmp_Service;
import com.example.service.ProductOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/emp")
public class EmployeeController {


    @Autowired
    private IEmp_Service service;
    @Autowired
    private ProductOrderService services;
    @GetMapping("/")
    public String home()
    {
        return "Register";
    }
    @GetMapping("/all")
    public Iterable<Employee> getAllProduct()
    {
        return service.fetchAllEmployeeBy();
    }
    @PostMapping("/register")
    public Employee saveProduct(@RequestBody Employee emp)
    {
        Employee employee = service.registerEmployee(emp);
        return employee;
    }
     @PutMapping("/update/{id}/{name}")
     public Employee upDateById(@PathVariable("id") int id,@PathVariable("name") String name)
     {
         Employee employee = service.fetchById(id);
         employee.setEmpName(name);
         return service.UpdateEmployee(employee);
     }
    @DeleteMapping("/delete/{id}")
    public Employee DeletById(@PathVariable("id")Integer id)
    {
        Employee product = service.fetchById(id);
        service.deleteEmployeeById(id);
        return product;
    }
    @GetMapping("/fetch/{id}")
    public Employee getProductById(@PathVariable("id") Integer id)
    {
        return service.fetchById(id);
    }

    @GetMapping("/byName/{id}/{name}")
    public Employee fetchByIdAndName(@PathVariable("id") Integer id, @PathVariable("name") String name) {
        Employee emp = service.fetchByIdAndName(id,name);

        return emp;
    }



  /*  @DeleteMapping("/cache/clear")
    public ResponseEntity<String> clearProductCache() {
        service.clearCacheAutomatically();
        return ResponseEntity.ok("Product cache cleared successfully");
    }*/


@PostMapping("/upload")
public  ResponseEntity saveImage(@RequestParam("file") MultipartFile file) throws IOException {
    services.saveImage(file);
    return ResponseEntity.ok(HttpStatus.CREATED);
}

@GetMapping("/download/{id}")
public ResponseEntity getImage(@PathVariable("id") Integer id)
{

    services.getSavedImg(id);
    return ResponseEntity.ok(HttpStatus.CREATED);
}

}
