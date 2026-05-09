package com.anjuleye.guyuanguanli.entity.enums;

public enum UserRole {
    ADMIN("管理员"),
    HR("人事"),
    EMPLOYEE("员工");

    private final String label;

    UserRole(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}

