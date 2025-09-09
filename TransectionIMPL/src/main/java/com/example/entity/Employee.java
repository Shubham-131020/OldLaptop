package com.example.entity;

//import jakarta.annotation.Nonnull;
import jakarta.annotation.Nonnull;
import jakarta.persistence.*;

import lombok.*;
import org.hibernate.generator.Generator;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class Employee {
    //@SequenceGenerator(name = "seq1",initialValue = 1,allocationSize = 1)
    //@GeneratedValue(generator = "seq1",strategy = GenerationType.IDENTITY)

    @Id
    //@GeneratedValue(strategy = GenerationType.IDENTITY)
    @SequenceGenerator(name = "seq1", initialValue = 1, allocationSize = 1)
    @GeneratedValue(generator = "seq1", strategy = GenerationType.IDENTITY)
    private Integer empId;
    @Column(length = 50)
    @Nonnull
    private String empName;
    @Column(length = 20)
    @Nonnull
    private String empDesg;
    @NonNull
    private Double salary;
@Embedded
    private  Address address;
    /*public Integer getEmpId() {
        return empId;
    }

    public void setEmpId(Integer empId) {
        this.empId = empId;
    }

   // @Nonnull
    public String getEmpName() {
        return empName;
    }

    public void setEmpName( String empName) {
        this.empName = empName;
    }

    //@Nonnull
    public String getEmpDesg() {
        return empDesg;
    }



    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }
}*/

    public void setEmpName( String empName) {
        this.empName = empName;
    }
}