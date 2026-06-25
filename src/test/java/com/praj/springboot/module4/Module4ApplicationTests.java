package com.praj.springboot.module4;

import com.praj.springboot.module4.clients.EmployeeClient;
import com.praj.springboot.module4.dto.EmployeeDTO;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class Module4ApplicationTests {

	@Autowired
	private EmployeeClient employeeClient;

	@Test
	@Order(2)
	void getAllEmployees() {
        List<EmployeeDTO> employeeDTOList = employeeClient.getAllEmployees();
		System.out.println(employeeDTOList);
	}

	@Test
	@Order(1)
	void createNewEmployee(){
		EmployeeDTO employeeDTO = new EmployeeDTO(null, "Prince", "test@test.com", 2, "USER", LocalDate.of(2022, 07, 22), 160000.0, true);
		EmployeeDTO savedEmployee = employeeClient.createEmployee(employeeDTO);
		System.out.println(savedEmployee);
	}

}
