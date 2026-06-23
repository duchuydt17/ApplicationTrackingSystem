package org.ats.dao;

import org.ats.entities.Department;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DepartmentDaoImplTest {

    @Test
    void test() {
        Department department = new Department();
        department.setDepartmentName("IT");
        department.setDescription("IT team");

        DepartmentDao departmentDao = new DepartmentDaoImpl();
        departmentDao.createDepartment(department);
    }

    @Test
    void test1() {

        DepartmentDao departmentDao = new DepartmentDaoImpl();
        System.out.println(departmentDao.getDepartment());
    }
}