package com.vijay.chennam.dto;

import com.vijay.chennam.model.Employee;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeResponseDto extends EmployeeResponseStatus {
    private Employee employee;
}
