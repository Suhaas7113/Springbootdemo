package com.example.employeedemo.Repository;

import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.example.employeedemo.model.Employee;
import com.example.employeedemo.repository.EmployeeRepository;

@DataJpaTest
public class EmployeeRepositoryTest {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Test
    public void testFindByDepartment(){
        employeeRepository.save(new Employee(null,"Suhaas","ECE",22));
        employeeRepository.save(new Employee(null,"Krishna","CSE",21));
        employeeRepository.save(new Employee(null,"Manideep","ECE",23));

        List<Employee> result = employeeRepository.findByDepartment("ECE");

        Assertions.assertEquals(2, result.size());
    }

}
