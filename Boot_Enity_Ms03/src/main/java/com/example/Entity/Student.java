package com.example.Entity;

import jakarta.annotation.Nonnull;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@ Data
@AllArgsConstructor
@NoArgsConstructor
public class Student {
    @Id
    private Integer sId;
    @Nonnull
    private String sName;
    @Nonnull
    private String address;
    @Nonnull
    private String pincode;
}
