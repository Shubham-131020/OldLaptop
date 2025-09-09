package com.example.repo;

import com.example.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface IEmp_Repo extends JpaRepository<Employee,Integer> {


    @Query("SELECT e FROM Employee e WHERE e.empId = :id AND e.empName = :name")
    Optional<Employee> findByIdAndName(@Param("id") Integer id, @Param("name") String name);

}
