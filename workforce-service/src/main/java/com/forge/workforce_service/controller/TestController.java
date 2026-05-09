package com.forge.workforce_service.controller;

import com.forge.workforce_service.entity.InternalEmployee;
import com.forge.workforce_service.repository.InternalEmployeeRepo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Description;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequestMapping("/api/test")
@RestController
@Tag(name = "test controller ",description = "this is test controller class")
public class TestController {

//    @Autowired
//    InternalEmployee internalEmployee;

    @Autowired
    InternalEmployeeRepo internalEmployeeRepo;

    @Operation(summary = "get test string ",description = "this api use to get the test string ")
    @GetMapping("/getTest")
    public String getTest(){
        return "test";
    }

    @Operation(summary = "get test string ",description = "this api use to get the test string ")
    @GetMapping("/getInternalEmployee")
    public List<InternalEmployee> getInternalEmployee(){
        return internalEmployeeRepo.findAll();
    }
}
