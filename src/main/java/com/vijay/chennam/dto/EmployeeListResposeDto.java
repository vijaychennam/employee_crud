package com.vijay.chennam.dto;

import com.vijay.chennam.model.Employee;
import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeListResposeDto extends EmployeeResponseStatus {
    private List<Employee> employees;
}
