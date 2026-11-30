package org.msa.msa5spring.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.msa.msa5spring.entity.Employee;
import org.msa.msa5spring.mapper.EmployeeMapper;
import org.msa.msa5spring.request.EmployeePaginationRequestDTO;
import org.msa.msa5spring.response.GlobalResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/mybatis")
public class MybatisController {
    private final EmployeeMapper employeeMapper;

    // public MybatisController(EmployeeMapper employeeMapper) {
    //     this.employeeMapper = employeeMapper;
    // } @RequiredArgsConstructor가 생성자 자동 생성

    @GetMapping("/employees")
    public ResponseEntity<GlobalResponseDTO<List<Employee>>> employeesIndex(@Valid EmployeePaginationRequestDTO employeePaginationRequestDTO){
       Integer offset = (employeePaginationRequestDTO.page()-1)*employeePaginationRequestDTO.limit();

        List<Employee> result = employeeMapper.pagination(offset,employeePaginationRequestDTO.limit());

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(
                        new GlobalResponseDTO<>(
                                "00",
                                "정상처리",
                                result
                        )
                );
    }

    @GetMapping("/employees/{id}")
    public ResponseEntity<GlobalResponseDTO<Employee>> show(@PathVariable Long id){
        Employee result = employeeMapper.findByPk(id);

        return  ResponseEntity
                .status(HttpStatus.OK)
                .body(
                        new GlobalResponseDTO<>(
                                "00",
                                "정상처리",
                                result
                        )
                );
    }
}
