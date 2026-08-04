package com.oms.order_service.security;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class AuthenticatedUser {

    private Long userId;
    private String email;
    private List<String> roles;

}