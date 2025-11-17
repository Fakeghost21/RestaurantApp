package com.ibm.springdemo.infra;

public enum Constants {
    IN_PROGRESS("IN_PROGRESS"),
    IN_DELIVERY("IN_DELIVERY"),
    DELIVERED("DELIVERED"),
    CANCELLED("CANCELLED");

    private final String name;
    private final String status;

    Constants(String status) {
        this.status = status;
        this.name = name();
    }

    public String getName() {
        return name;
    }

    public String getStatus() {
        return status;
    }

    public static boolean isConstant(String c) {
        for (Constants constant : values()) {
            if (constant.getStatus().equals(c)) {
                return true;
            }
        }
        return false;
    }
}
