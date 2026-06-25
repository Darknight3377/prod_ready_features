package com.praj.springboot.module4.clients.Impl;

import com.praj.springboot.module4.advice.APIResponse;
import com.praj.springboot.module4.clients.EmployeeClient;
import com.praj.springboot.module4.dto.EmployeeDTO;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
    Logger log = LoggerFactory.getLogger(EmployeeClientImpl.class);

    @Override
    public List<EmployeeDTO> getAllEmployees() {
        log.info("Trying to retrieve employees");
//        log.error("error log");
//        log.warn("warning log");
//        log.info("info log");
//
//        //these won't show by default, to show we need to specify in application.propertes
//        log.debug("debug log");
//        log.trace("trace log");
        try {
            APIResponse<List<EmployeeDTO>> employees= restClient.get()
                    .uri("employees")
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {
                    });
            log.info("Successfully retrieved employees data : {}, {}", employees.getData(), "hello"); //multiple params to logs
            return employees.getData();
        } catch (Exception e) {
            log.error("Exception occured",e);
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
                        log.error(new String("Error occured"+ res.getBody().readAllBytes()));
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
