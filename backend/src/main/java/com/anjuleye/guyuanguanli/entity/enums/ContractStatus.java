package com.anjuleye.guyuanguanli.entity.enums;

public enum ContractStatus {
    ACTIVE("生效"),
    EXPIRED("到期"),
    TERMINATED("终止");

    private final String label;

    ContractStatus(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}

