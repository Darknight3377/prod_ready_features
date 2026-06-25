package com.praj.springboot.module4.clients.Impl;

import com.praj.springboot.module4.advice.APIResponse;
import com.praj.springboot.module4.clients.EmployeeClient;
import com.praj.springboot.module4.dto.EmployeeDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeClientImpl implements EmployeeClient {

    private final RestClient restClient;

    @Override
    public List<EmployeeDTO> getAllEmployees() {
        try {
            APIResponse<List<EmployeeDTO>> employees= restClient.get()
                    .uri("employees")
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {
                    });
            return employees.getData();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public EmployeeDTO getEmployeeById(Long employeeId) {
        try {
            APIResponse<EmployeeDTO> employee = restClient.get()
                    .uri("employees/{employeeId}", employeeId)
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {
                    });
            return employee.getData();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public EmployeeDTO createEmployee(EmployeeDTO employeeDTO) {
        try{
            ResponseEntity<APIResponse<EmployeeDTO>> employeeCreated = restClient.post()
                    .uri("employees")
                    .body(employeeDTO)
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError, (req, res) ->{
                        System.out.println(new String("Error occured"+ res.getBody().readAllBytes()));
                    })
                    .toEntity(new ParameterizedTypeReference<>() {
                    });
//            return employeeCreated.getStatusCode()
            return employeeCreated.getBody().getData();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
