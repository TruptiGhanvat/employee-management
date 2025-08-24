package com.ems.dao.impl;

import com.ems.dao.EmployeeDAO;
import com.ems.model.Employee;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Transactional
public class EmployeeDAOImpl implements EmployeeDAO {

    @Autowired
    private SessionFactory sessionFactory;

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Employee> getAllEmployees() {
        return entityManager.createQuery("from Employee", Employee.class).getResultList();
    }

    @Override
    public void saveEmployee(Employee employee) {

        entityManager.persist(employee);
    }

    @Override
    public Employee getEmployeeById(int id) {

        return entityManager.find(Employee.class, id);
    }

    @Override
    public void updateEmployee(Employee employee) {

        entityManager.merge(employee);
    }

    @Override
    public void deleteEmployee(int id) {
        Employee emp = entityManager.find(Employee.class, id);
        if (emp != null) {
            entityManager.remove(emp);
        }
    }
}
