package com.vijay.chennam.repository;

import com.vijay.chennam.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    Employee findByFirstNameAndLastName(String firstName, String lastName);

    List<Employee> findByAddress(String address);

    Employee findByAddressAndEmpId(String address, Long id);
}
