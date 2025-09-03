package com.abhishek.EMS.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.abhishek.EMS.employee.Employee;

@Repository
public class EmsDao {

    @Autowired
    private SessionFactory factory;

    // CREATE
    public String addEmp(Employee e) {
        Session ss = null;
        Transaction tr = null;
        String msg = null;
        try {
            ss = factory.openSession();
            tr = ss.beginTransaction();
            ss.persist(e);
            tr.commit();
            msg = "Employee added successfully";
        } catch (Exception ex) {
            if (tr != null) tr.rollback();
            ex.printStackTrace();
            msg = "Error adding employee";
        } finally {
            if (ss != null) ss.close();
        }
        return msg;
    }

    // DELETE
    public String deleteEmp(int id) {
        Session ss = null;
        Transaction tr = null;
        String msg = null;
        try {
            ss = factory.openSession();
            tr = ss.beginTransaction();
            Employee emp = ss.get(Employee.class, id);
            if (emp != null) {
                ss.remove(emp);
                msg = "Employee deleted successfully";
            } else {
                msg = "Employee not found";
            }
            tr.commit();
        } catch (Exception ex) {
            if (tr != null) tr.rollback();
            ex.printStackTrace();
            msg = "Error deleting employee";
        } finally {
            if (ss != null) ss.close();
        }
        return msg;
    }

    // UPDATE
    public String updateEmp(Employee e, int id) {
        Session ss = null;
        Transaction tr = null;
        String msg = null;
        try {
            ss = factory.openSession();
            tr = ss.beginTransaction();
            Employee emp = ss.get(Employee.class, id);
            if (emp != null) {
                emp.setDesignation(e.getDesignation());
                emp.setName(e.getName());
                ss.merge(emp);
                tr.commit();
                msg = "Employee updated successfully";
            } else {
                msg = "Employee not found";
            }
        } catch (Exception ex) {
            if (tr != null) tr.rollback();
            ex.printStackTrace();
            msg = "Error updating employee";
        } finally {
            if (ss != null) ss.close();
        }
        return msg;
    }

    // READ single
    public Employee singleEmp(int id) {
        Session ss = null;
        Employee emp = null;
        try {
            ss = factory.openSession();
            emp = ss.get(Employee.class, id);
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            if (ss != null) ss.close();
        }
        return emp;
    }

    // READ all
    public List<Employee> getAll() {
        Session ss = null;
        List<Employee> list = null;
        String hql = "from Employee";
        try {
            ss = factory.openSession();
            Query<Employee> query = ss.createQuery(hql, Employee.class);
            list = query.list();
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            if (ss != null) ss.close();
        }
        return list;
    }
}
