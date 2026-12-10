package br.com.castelani.screenfrases.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @GetMapping("/validar")
    public ResponseEntity<Void> validarLogin() {
        // Spring Security já validou usuário e senha quando chega aqui
        return ResponseEntity.ok().build();
    }
}