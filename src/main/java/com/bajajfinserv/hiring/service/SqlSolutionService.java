package com.bajajfinserv.hiring.service;

import org.springframework.stereotype.Service;

@Service
public class SqlSolutionService {

    public String getSolutionQuery() {
        // Based on Question 1 (since REG12347 ends with 7 - odd)
        // Problem: Count employees younger than each employee in their department
        return "SELECT e.EMP_ID, e.FIRST_NAME, e.LAST_NAME, d.DEPARTMENT_NAME, " +
               "COUNT(CASE WHEN e2.DOB > e.DOB THEN 1 END) AS YOUNGER_EMPLOYEES_COUNT " +
               "FROM EMPLOYEE e " +
               "JOIN DEPARTMENT d ON e.DEPARTMENT = d.DEPARTMENT_ID " +
               "LEFT JOIN EMPLOYEE e2 ON e.DEPARTMENT = e2.DEPARTMENT AND e2.EMP_ID != e.EMP_ID " +
               "GROUP BY e.EMP_ID, e.FIRST_NAME, e.LAST_NAME, d.DEPARTMENT_NAME, e.DOB " +
               "ORDER BY e.EMP_ID DESC";
    }
}