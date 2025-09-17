package com.example.employeedemo.Service;

import java.util.Optional;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.employeedemo.exception.RequestNotFoundException;
import com.example.employeedemo.model.Employee;
import com.example.employeedemo.repository.EmployeeRepository;
import com.example.employeedemo.service.EmployeeService;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {
    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeService employeeService;

    @Test
    public void testGetEmployeeById(){
        //arange
        Employee employee = new Employee(1,"Rohith", "CSE", 23);
        //act 
        Mockito.when(employeeRepository.findById(1)).thenReturn(Optional.of(employee));
        Employee result = employeeService.getEmployeeById(1);
        //assert
        Assertions.assertEquals("Rohith", result.getName());
    }

    @Test
    public void testGetEmployeeByIdException(){
        Employee employee = new Employee(1, "Rohith", "CSE", 23);
        Mockito.when(employeeRepository.findById(2)).thenReturn(Optional.empty());
        Assertions.assertThrows(RequestNotFoundException.class,() -> employeeService.getEmployeeById(2));
        Mockito.verify(employeeRepository).findById(2);
    }

    @Test
    public void testCreateEmployee(){
        Employee employee = new Employee(1,"Rohith", "CSE", 23);
        Mockito.when(employeeRepository.save(employee)).thenReturn(employee);
        Employee result = employeeService.createEmployee(employee);
        Assertions.assertEquals("Rohith", result.getName());
    }

    @Test
    public void testDeleteEmployeeById(){
        Mockito.when(employeeRepository.existsById(1)).thenReturn(true);
        String result = employeeService.deleteEmployee(1);
        Assertions.assertEquals("Employee with id : 1 deleted", result);
    }

    @Test
    public void testDeleteEmployeeByIdException(){
        Mockito.when(employeeRepository.existsById(2)).thenReturn(false);
        Assertions.assertThrows(RequestNotFoundException.class, () -> employeeService.deleteEmployee(2));
    }

    @Test
    public void testUpdateEmployee(){
        Employee employee = new Employee(1, "Rohith", "CSE", 23);
        Employee updatedEmployee = new Employee(null, "Sai", "AI/ML", 23);

        Mockito.when(employeeRepository.save(Mockito.any(Employee.class)))
       .thenReturn(updatedEmployee);

        Mockito.when(employeeRepository.findById(1)).thenReturn(Optional.of(employee));
        Employee result = employeeService.updateEmployee(1, updatedEmployee);

        Assertions.assertEquals("AI/ML", result.getDepartment());
    }

    @Test
    public void testUpdateEmployeeException(){
        Employee employee = new Employee(1, "Rohith", "CSE", 23);
        Mockito.when(employeeRepository.findById(2)).thenReturn(Optional.empty());
        Assertions.assertThrows(RequestNotFoundException.class, () -> employeeService.updateEmployee(2, employee));
    }
}
