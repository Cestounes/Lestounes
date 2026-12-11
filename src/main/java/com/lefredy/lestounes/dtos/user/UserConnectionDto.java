package com.lefredy.lestounes.dtos.user;

import com.lefredy.lestounes.constants.eRoles;
import com.lefredy.lestounes.schemas.User;

import java.util.EnumSet;
import java.util.UUID;

public class UserConnectionDto extends UserResponseDto {
    UUID userId;
    String username;
    EnumSet<eRoles> roles;
    String jwt;

    public String getJwt() {
        return jwt;
    }

    public void setJwt(String jwt) {
        this.jwt = jwt;
    }

    public UserConnectionDto(User user, String jwt) {
        super(user);
        this.userId = user.getId();
        this.username = user.getUsername();
        this.roles = user.getRoles();
        this.jwt = jwt;
    }
}
