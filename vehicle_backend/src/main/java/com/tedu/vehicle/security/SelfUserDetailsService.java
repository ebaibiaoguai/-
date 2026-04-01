package com.tedu.vehicle.security;


import com.tedu.vehicle.dao.VehicleUserMapper;
import com.tedu.vehicle.pojo.model.VehicleUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.HashSet;
import java.util.Set;


@Component
public class SelfUserDetailsService implements UserDetailsService {

    @Autowired
    VehicleUserMapper vehicleUserMapper;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        if (StringUtils.isEmpty(username)) {
            throw new UsernameNotFoundException("用户名不能为空");
        }
        VehicleUser vehicleUser = vehicleUserMapper.findUserByPhone(username);
        if (vehicleUser == null) {
            throw new UsernameNotFoundException("没有该用户");
        }
        SelfUserDetails userInfo = new SelfUserDetails();
        userInfo.setUsername(vehicleUser.getUsername());
        userInfo.setPassword(vehicleUser.getPassword());
        userInfo.setUserId(vehicleUser.getId());

        Set<GrantedAuthority> authoritiesSet = new HashSet();
        //暂时涉及不到权限码，此处举例说明：example
        GrantedAuthority authority = new SimpleGrantedAuthority("example");

        authoritiesSet.add(authority);
        userInfo.setAuthorities(authoritiesSet);

        return userInfo;
    }
}
