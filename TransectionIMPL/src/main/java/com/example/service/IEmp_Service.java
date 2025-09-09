package com.example.service;

import com.example.entity.Employee;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface IEmp_Service {



    public Iterable<Employee> fetchAllEmployeeBy();
    public Employee registerEmployee(Employee emp);
    public Employee fetchById(Integer id);
    public Employee UpdateEmployee(Employee employee);
    public void deleteEmployeeById(Integer id);
    public Employee fetchByIdAndName(Integer id, String name);
    //public void saveImage(MultipartFile file) throws IOException;


}
