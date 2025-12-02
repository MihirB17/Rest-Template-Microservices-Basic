package com.fullstack.controller;

import com.fullstack.entity.Department;
import com.fullstack.service.IDepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/departments")
public class DepartmentController {

    private final IDepartmentService departmentService;

    @PostMapping("/save")
    public ResponseEntity<Department> save(@RequestBody Department department){
        return new ResponseEntity<>(departmentService.save(department), HttpStatus.CREATED);
    }

    @GetMapping("/findbyid/{deptId}")
    public ResponseEntity<Optional<Department>> findDept(@PathVariable long deptId){
        return new ResponseEntity<>(departmentService.findById(deptId),HttpStatus.OK);
    }




}
