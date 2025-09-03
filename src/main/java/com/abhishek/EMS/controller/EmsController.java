package com.abhishek.EMS.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.abhishek.EMS.employee.Employee;
import com.abhishek.EMS.service.EmsService;

@RestController
@RequestMapping("/emp")
public class EmsController {

    @Autowired
    private EmsService service;

    @PostMapping("/save")
    public String addEmp(@RequestBody Employee e) {
        return service.addEmp(e);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteEmp(@PathVariable int id) {
        return service.deleteEmp(id);
    }

    @PutMapping("/update/{id}")
    public String updateEmp(@RequestBody Employee e, @PathVariable int id) {
        return service.updateEmp(e, id);
    }

    @GetMapping("/get/{id}")
    public Employee get(@PathVariable int id) {
        return service.singleEmp(id);
    }

    @GetMapping("/getall")
    public List<Employee> getAll() {
        return service.getAll();
    }
}
