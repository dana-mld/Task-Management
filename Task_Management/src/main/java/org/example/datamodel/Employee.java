package org.example.datamodel;

import org.example.dataaccess.EmployeeIdManager;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;

public class Employee implements Serializable {
   @Serial
    private static final long serialVersionUID = 1L;
    private final int idEmployee;
    private final String name;

    public Employee(String name) {
        this.idEmployee = EmployeeIdManager.getNextId(); //this is from EmployeeIdManager class from dataaccess package
        this.name = name;
    }

    public int getIdEmployee() {
        return idEmployee;
    }

    public String getName() {
        return name;
    }

    public String toString() {
        return "Employee: " + name + ", ID: " + idEmployee;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Employee employee = (Employee) obj;
        return idEmployee == employee.idEmployee;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idEmployee);  //hash code based on id
    }


}
