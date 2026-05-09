package com.anjuleye.guyuanguanli.entity.enums;

public enum EmployeeStatus {
    ACTIVE("在职"),
    LEFT("离职"),
    PROBATION("试用期"),
    LEAVE("休假");

    private final String label;

    EmployeeStatus(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}

