package com.tedu.vehicle.security;

import org.springframework.stereotype.Component;

@Component
public class SecurityContextHolder {

    public Integer getUserIdBySecurityContext() {
        SelfUserDetails selfUserDetails = (SelfUserDetails) org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return selfUserDetails.getUserId();
    }

}
