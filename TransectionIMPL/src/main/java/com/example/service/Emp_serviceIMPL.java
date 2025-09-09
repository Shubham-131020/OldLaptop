package com.example.service;

import com.example.entity.Employee;
import com.example.entity.ProductOrder;
import com.example.repo.IEmp_Repo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;


@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.REPEATABLE_READ)
@Service

public class Emp_serviceIMPL implements IEmp_Service {

    @Autowired
    private IEmp_Repo repo;

@Cacheable(value = "emp")
@Transactional(propagation = Propagation.REQUIRED)
    @Override
    public Iterable<Employee> fetchAllEmployeeBy() {
        return repo.findAll();
    }
@Transactional(propagation = Propagation.MANDATORY)
    @CachePut(value = "emp",key = "#emp")
    @Override
    public Employee registerEmployee(Employee emp) {
        return repo.save(emp);
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
@Cacheable(value = "emp",key = "#id")
    @Override
    public Employee fetchById(Integer id) {
        return repo.findById(id).get();
    }

    @Transactional(propagation = Propagation.NOT_SUPPORTED)
    @CachePut(value = "emp",key = "#employee")
    @Override
    public Employee UpdateEmployee(Employee employee) {
        return null;
    }
@Transactional(propagation = Propagation.NEVER)
    @CacheEvict(value = "emp",key = "#id")
    @Override
    public void deleteEmployeeById(Integer id) {
repo.deleteById(id);
    }
    @Transactional(propagation =Propagation.SUPPORTS)
    @Cacheable(value = "productCache", key = "#id + '-' + #name")
    @Override
    public Employee fetchByIdAndName(Integer id, String name) {
        return repo.findByIdAndName(id, name).get();
    }




}
