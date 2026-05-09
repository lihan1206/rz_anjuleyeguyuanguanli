package com.anjuleye.guyuanguanli.entity.enums;

public enum AttendanceStatus {
    PRESENT("出勤"),
    LEAVE("请假"),
    ABSENT("旷工");

    private final String label;

    AttendanceStatus(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}

