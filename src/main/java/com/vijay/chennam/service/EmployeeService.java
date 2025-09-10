package com.vijay.chennam.service;

import com.vijay.chennam.dto.EmployeeListResposeDto;
import com.vijay.chennam.dto.EmployeeResponseDto;
import com.vijay.chennam.dto.EmployeeResponseStatus;
import com.vijay.chennam.model.Employee;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public interface EmployeeService {

    // saveEmp
    EmployeeResponseDto saveEmp(Employee employee);

    // getEmp by ID
    EmployeeResponseDto getEmpById(Long empId);

    // getAllEmps
    EmployeeListResposeDto getAllEmps();

    // updateEmpById
    EmployeeResponseDto updateEmpById(Long empId, Employee employee);

    // update employee fields
    EmployeeResponseDto updateEmpFields(Long empId, Map<String, Object> fields);

    // deleteEmpById
    EmployeeResponseStatus deleteEmpById(Long empId);

    // delete All Employees
    EmployeeResponseStatus deleteAllEmps();

    // get Emp by firstName and lastName
    EmployeeResponseDto getNameFields(String firstName, String lastName);

    // get Emp by address
    EmployeeListResposeDto getByAddress(String address);

    // get by emp address and id
    EmployeeResponseDto getByAddressAndEmpId(String address, Long id);
}
