package org.ats.dao;

import org.ats.entities.Department;

import java.util.List;

public interface DepartmentDao {

    List<Department> getDepartment();

    Department createDepartment(Department department);

}
