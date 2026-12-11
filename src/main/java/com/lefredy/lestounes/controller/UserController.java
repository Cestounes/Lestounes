package com.lefredy.lestounes.controller;

import com.lefredy.lestounes.dtos.user.UserConnectionDto;
import com.lefredy.lestounes.dtos.user.UserDto;
import com.lefredy.lestounes.dtos.user.UserResponseDto;
import com.lefredy.lestounes.exceptions.DocumentNotFoundException;
import com.lefredy.lestounes.schemas.User;
import com.lefredy.lestounes.service.UserService;
import com.lefredy.lestounes.utils.JwtUtil;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(value = "/api/v{version}/users",version = "1")
class UserController {
    private final UserService userService;
    private final JwtUtil jwtUtil;

    public UserController(UserService userService, JwtUtil jwtUtil) {
        this.userService = userService;
        this.jwtUtil = jwtUtil;
    }

    @GetMapping()
    public ResponseEntity<List<UserResponseDto>> getAll(){
    return ResponseEntity.ok(userService.getUsers().stream().map(UserResponseDto::new).toList());
}
@GetMapping("{id}")
        public ResponseEntity<UserResponseDto> getOne(@PathVariable UUID id)throws DocumentNotFoundException {
            return ResponseEntity.ok(new UserResponseDto(userService.getUserById(id)));
}
@GetMapping("auth/refresh-login")
public ResponseEntity<String> refreshLogin(@AuthenticationPrincipal String username){
    return ResponseEntity.ok(jwtUtil.generateToken(username));
}


    @PostMapping("auth/public/sign-up")
    public ResponseEntity<UserConnectionDto> signUp(@Valid @RequestBody UserDto userDto){
        User user = userService.signUp(userDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(new UserConnectionDto(user, jwtUtil.generateToken(user.getUsername())));
    }

    @PostMapping("auth/public/login")
    public ResponseEntity<UserConnectionDto> login(@Valid @RequestBody UserDto userDto){
        User user = userService.login(userDto);
        return ResponseEntity.ok(new UserConnectionDto(user, jwtUtil.generateToken(user.getUsername())));
    }

 @PatchMapping("auth/grant/{id}")
 public ResponseEntity<UserResponseDto> grantOne(@PathVariable UUID id) throws DocumentNotFoundException {
     return ResponseEntity.ok(new UserResponseDto(userService.grantAdmin(id)));
 }
}
