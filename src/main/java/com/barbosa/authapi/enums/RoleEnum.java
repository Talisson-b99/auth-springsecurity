package com.barbosa.authapi.enums;


import lombok.Data;
import lombok.Getter;

@Getter
public enum RoleEnum {
    ADMIN("admin"),
    USER("user");

    private String role;

     RoleEnum(String role) {
        this.role = role;
    }
}
