package com.vijay.chennam.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;

@Data
@Entity
@Builder
@Table(name = "employee")
@NoArgsConstructor
@AllArgsConstructor
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long empId;

    @Column(length = 20)
    private String firstName;

    @Column(length = 12)
    private String lastName;

    @Column(length = 20)
    private String address;
    private int age;
    private String department;
    private Double salary;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date hireDate;
}
