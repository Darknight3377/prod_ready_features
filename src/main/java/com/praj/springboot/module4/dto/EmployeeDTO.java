package com.praj.springboot.module4.dto;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class EmployeeDTO {

    private Long id;

    private String name;

    private String email;

    private Integer age;

    private String role;

    private LocalDate dateOfJoining;

    private Double Salary;

    private Boolean isActive;

    private String password;

    public EmployeeDTO(Object o, String prince, String mail, int i, String user, LocalDate of, double v, boolean b) {
    }
}
