package com.jsp.Emp_mng_sys.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.jsp.Emp_mng_sys.entity.Employee;
import com.jsp.Emp_mng_sys.repository.EmployeeRepository;

@Service
public class EmployeeService {

    private EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public String createEmp(Employee employee) {
        employeeRepository.save(employee);
        return "Data inserted";
    }

    public Optional<Employee> fetchById(String id) {
        return employeeRepository.findById(id);
     
    }

    public List<Employee> fetchAll() {
        return employeeRepository.findAll();
    }

    public String deleteById(String id) {
        employeeRepository.deleteById(id);
        return "Data deleted";
    }

    public String deleteAll() {
        employeeRepository.deleteAll();
        return "All data deleted";
    }
    
    public String updateEmp(String id, Employee employee) {

        Employee existingEmployee = employeeRepository.findById(id).get();

        existingEmployee.setName(employee.getName());
        existingEmployee.setEmail(employee.getEmail());
        existingEmployee.setSalary(employee.getSalary());
        existingEmployee.setDept(employee.getDept());

        employeeRepository.save(existingEmployee);

        return "Employee updated successfully";
    }
   

   

}