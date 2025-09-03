package com.abhishek.EMS.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.abhishek.EMS.dao.EmsDao;
import com.abhishek.EMS.employee.Employee;

@Service
public class EmsService {

    @Autowired
    private EmsDao dao;

    public String addEmp(Employee e) {
        return dao.addEmp(e);
    }

    public String deleteEmp(int id) {
        return dao.deleteEmp(id);
    }

    public String updateEmp(Employee e, int id) {
        return dao.updateEmp(e, id);
    }

    public Employee singleEmp(int id) {
        return dao.singleEmp(id);
    }

    public List<Employee> getAll() {
        return dao.getAll();
    }
}
