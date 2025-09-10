package com.vijay.chennam.controller;

import com.vijay.chennam.dto.EmployeeListResposeDto;
import com.vijay.chennam.dto.EmployeeResponseDto;
import com.vijay.chennam.dto.EmployeeResponseStatus;
import com.vijay.chennam.model.Employee;
import com.vijay.chennam.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/empServ")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    // save employee
    @PostMapping("/saveEmp")
    @ResponseStatus(HttpStatus.CREATED)
    public EmployeeResponseDto saveEmp(@RequestBody Employee employee) {
        return employeeService.saveEmp(employee);
    }

    // get employee by id"
    @GetMapping("/getEmpById/{empId}")
    @ResponseStatus(HttpStatus.OK)
    public EmployeeResponseDto getById(@PathVariable("empId") Long empId) {
        return employeeService.getEmpById(empId);
    }

    // get all employees
    @GetMapping(value = "/getAllEmployees")
    @ResponseStatus(HttpStatus.OK)
    public EmployeeListResposeDto getAllEmployees() {
        return employeeService.getAllEmps();
    }

    // get employee by firstName and lastName
    @GetMapping("/nameFields")
    @ResponseStatus(HttpStatus.OK)
    public EmployeeResponseDto getNameFields(@RequestParam(defaultValue = "VG Krishna") String firstName, @RequestParam(defaultValue = "Chennam") String lastName) {
        return employeeService.getNameFields(firstName, lastName);
    }

    // get employee by firstName and lastName
    @GetMapping("/byAddress/{address}")
    @ResponseStatus(HttpStatus.OK)
    public EmployeeListResposeDto getByAddr(@PathVariable("address") String address) {
        return employeeService.getByAddress(address);
    }
    //getByAddressAndEmpId

    @GetMapping("/byAddress/{address}/{empId}")
    @ResponseStatus(HttpStatus.OK)
    public EmployeeResponseDto getByAddressAndEmpId(@PathVariable("address") String address, @PathVariable("empId") Long empId) {
        return employeeService.getByAddressAndEmpId(address, empId);
    }

    // update employee
    @PutMapping("/updateEmp/{empId}")
    @ResponseStatus(HttpStatus.OK)
    public EmployeeResponseDto updateEmp(@PathVariable("empId") Long empId, @RequestBody Employee employee) {
        return employeeService.updateEmpById(empId, employee);
    }

    // partial update
    @PatchMapping("/updateEmp/{empId}")
    @ResponseStatus(HttpStatus.OK)
    public EmployeeResponseDto updateEmpFields(@PathVariable("empId") Long empId, @RequestBody Map<String, Object> fields) {
        return employeeService.updateEmpFields(empId, fields);
    }

    // delete employee by id
    @DeleteMapping("/deleteById/{empId}")
    @ResponseStatus(HttpStatus.OK)
    public EmployeeResponseStatus deleteById(@PathVariable("empId") Long empId) {
        return employeeService.deleteEmpById(empId);
    }

    // delete all employees
    @DeleteMapping("/deleteAllEmployees")
    @ResponseStatus(HttpStatus.OK)
    public EmployeeResponseStatus deleteAllEmployees() {
        return employeeService.deleteAllEmps();
    }

}