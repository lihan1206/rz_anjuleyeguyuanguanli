package com.anjuleye.guyuanguanli.entity.enums;

public enum HousingSubsidyStatus {
    PAID("已发放"),
    PENDING("未发放");

    private final String label;

    HousingSubsidyStatus(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}

