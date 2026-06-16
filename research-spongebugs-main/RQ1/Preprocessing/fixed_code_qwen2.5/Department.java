package com.sorald;

import java.util.*;

public class Department {
    private String departmentName;
    private String departmentCode;

    public Department(String departmentName, String departmentCode) {
        this.departmentName = departmentName;
        this.departmentCode = departmentCode;
    }

    // Getter for departmentName
    public String getDepartmentName() {
        return departmentName;
    }

    // Setter for departmentName
    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    // Getter for departmentCode
    public String getDepartmentCode() {
        return departmentCode;
    }

    // Setter for departmentCode
    public void setDepartmentCode(String departmentCode) {
        this.departmentCode = departmentCode;
    }
}