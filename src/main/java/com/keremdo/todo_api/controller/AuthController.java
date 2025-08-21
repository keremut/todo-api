package com.keremdo.todo_api.controller;


import com.keremdo.todo_api.dto.AuthRequest;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.keremdo.todo_api.util.JwtUtil;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthenticationManager _authManager;
    private final JwtUtil _jwtUtil;

        public AuthController(AuthenticationManager authManager,JwtUtil jwtUtil)
        {
            this._authManager = authManager;
            this._jwtUtil = jwtUtil;
        }


    @PostMapping("/login")
    public String Login(@RequestBody AuthRequest request)
    {
        Authentication authentication = _authManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        return _jwtUtil.generateToken(request.getUsername());
    }

}
