package com.vijay.chennam.service;

import com.vijay.chennam.dto.EmployeeListResposeDto;
import com.vijay.chennam.dto.EmployeeResponseDto;
import com.vijay.chennam.dto.EmployeeResponseStatus;
import com.vijay.chennam.exception.EmployeeNotFoundException;
import com.vijay.chennam.model.Employee;
import com.vijay.chennam.repository.EmployeeRepository;
import com.vijay.chennam.utils.ResponseUtils;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {


    private final EmployeeRepository employeeRepository;

    @Override
    public EmployeeResponseDto saveEmp(Employee employee) {

        EmployeeResponseDto empRespDto = new EmployeeResponseDto();
        Employee emp = employeeRepository.save(employee);
        empRespDto.setEmployee(emp);
        empRespDto.setStatus(ResponseUtils.SUCCESS_STATUS);
        empRespDto.setMessage(ResponseUtils.SUCCESS_ADD_MESSAGE);

        return empRespDto;
    }

    @Override
    public EmployeeResponseDto getEmpById(Long empId) {

        EmployeeResponseDto empRespDto = new EmployeeResponseDto();
        Employee employee = validateAndGetEmpById(empId);
        empRespDto.setEmployee(employee);
        empRespDto.setStatus(ResponseUtils.SUCCESS_MESSAGE);
        empRespDto.setMessage(ResponseUtils.SUCCESS_STATUS);
        return empRespDto;
    }

    @Override
    public EmployeeListResposeDto getAllEmps() {
        List<Employee> listResp = employeeRepository.findAll();
        return getEmployeeListResposeDto(listResp);
    }

    @Override
    public EmployeeListResposeDto getByAddress(String address) {
        List<Employee> empsList = employeeRepository.findByAddress(address);
        return getEmployeeListResposeDto(empsList);
    }

    @Override
    public EmployeeResponseDto getNameFields(String firstName, String lastName) {

        EmployeeResponseDto empRespDto = new EmployeeResponseDto();
        Employee e = employeeRepository.findByFirstNameAndLastName(firstName, lastName);
        empRespDto.setEmployee(e);
        empRespDto.setStatus(ResponseUtils.SUCCESS_MESSAGE);
        empRespDto.setMessage(ResponseUtils.SUCCESS_STATUS);
        return empRespDto;
    }

    @Override
    public EmployeeResponseDto updateEmpById(Long empId, Employee updatedEmployee) {
        EmployeeResponseDto empRespDto = new EmployeeResponseDto();

        Optional<Employee> existingEmployee = employeeRepository.findById(empId);

        if (existingEmployee.isPresent()) {

            Employee employee = existingEmployee.get();
            updateExistingEmployee(updatedEmployee, employee);
            employeeRepository.save(employee);

            empRespDto.setEmployee(updatedEmployee);
            empRespDto.setStatus(ResponseUtils.SUCCESS_STATUS);
            empRespDto.setMessage(ResponseUtils.SUCCESS_UPDATED_MESSAGE);
            return empRespDto;
        } else {
            throw new EmployeeNotFoundException();
        }

    }

    private static void updateExistingEmployee(Employee employeeExists, Employee updateEmployee) {

        updateEmployee.setFirstName(employeeExists.getFirstName());
        updateEmployee.setLastName(employeeExists.getLastName());
        updateEmployee.setAddress(employeeExists.getAddress());
        updateEmployee.setDepartment(employeeExists.getDepartment());
        updateEmployee.setSalary(employeeExists.getSalary());
        updateEmployee.setHireDate(employeeExists.getHireDate());
        updateEmployee.setAge(employeeExists.getAge());
    }

    @Override
    public EmployeeResponseDto updateEmpFields(Long empId, Map<String, Object> fields) {

        EmployeeResponseDto empRespDto = new EmployeeResponseDto();
        Optional<Employee> existingEmployeeOpt = employeeRepository.findById(empId);

        if (existingEmployeeOpt.isEmpty()) {
            throw new EmployeeNotFoundException();
        }
        Employee existingEmployee = existingEmployeeOpt.get();

        fields.forEach((key, value) -> {
            Field field = ReflectionUtils.findField(Employee.class, key);
            if (field == null) {
                throw new IllegalArgumentException("Field " + key + " not found on Employee class");
            }
            field.setAccessible(true);
            try {
                ReflectionUtils.setField(field, existingEmployee, value);
            } catch (IllegalArgumentException e) {
                throw new RuntimeException("Failed to set field " + key, e);
            }
        });
        employeeRepository.save(existingEmployee);

        empRespDto.setEmployee(existingEmployee);
        empRespDto.setStatus(ResponseUtils.SUCCESS_STATUS);
        empRespDto.setMessage(ResponseUtils.SUCCESS_UPDATED_MESSAGE);
        return empRespDto;
    }

    @Override
    public EmployeeResponseStatus deleteEmpById(Long empId) {

        EmployeeResponseStatus empDeleteStatus = new EmployeeResponseStatus();
        validateAndGetEmpById(empId);
        employeeRepository.deleteById(empId);
        empDeleteStatus.setStatus(ResponseUtils.SUCCESS_STATUS);
        empDeleteStatus.setMessage(ResponseUtils.SUCCESS_DELETED_MESSAGE);
        return empDeleteStatus;
    }

    @Override
    public EmployeeResponseStatus deleteAllEmps() {
        EmployeeResponseStatus empStatus = new EmployeeResponseStatus();

        employeeRepository.deleteAll();
        empStatus.setStatus(ResponseUtils.SUCCESS_STATUS);
        empStatus.setMessage(ResponseUtils.SUCCESS_ALL_EMPS_DELETED_MESSAGE);
        return empStatus;
    }

    private Employee validateAndGetEmpById(Long empId) {
        if (empId == null) {
            throw new IllegalArgumentException("Employee ID cannot be null");
        }
        return employeeRepository.findById(empId).orElseThrow(EmployeeNotFoundException::new);
    }

    private static EmployeeListResposeDto getEmployeeListResposeDto(List<Employee> empsList) {
        EmployeeListResposeDto empListRespDto = new EmployeeListResposeDto();
        if (empsList.isEmpty()) {
            empListRespDto.setStatus(ResponseUtils.SUCCESS_STATUS);
            empListRespDto.setMessage(ResponseUtils.NO_DATA_MESSAGE);
        }
        empListRespDto.setEmployees(empsList);
        empListRespDto.setStatus(ResponseUtils.SUCCESS_MESSAGE);
        empListRespDto.setMessage(ResponseUtils.SUCCESS_STATUS);
        return empListRespDto;
    }

    @Override
    public EmployeeResponseDto getByAddressAndEmpId(String address, Long empId) {
        EmployeeResponseDto empStatus = new EmployeeResponseDto();

        Employee ee = employeeRepository.findByAddressAndEmpId(address, empId);

        empStatus.setEmployee(ee);
        empStatus.setStatus(ResponseUtils.SUCCESS_STATUS);
        empStatus.setMessage(ResponseUtils.SUCCESS_MESSAGE);
        return empStatus;
    }
}