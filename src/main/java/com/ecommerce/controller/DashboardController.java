// ===== 4. DashboardController.java - MANTÉM IGUAL =====
package com.ecommerce.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class DashboardController {

    @GetMapping("/home")
    public ResponseEntity<Map<String, Object>> home(Authentication authentication) {
        return ResponseEntity.ok(Map.of(
                "mensagem", "Bem-vindo ao E-commerce!",
                "usuario", authentication.getName(),
                "timestamp", LocalDateTime.now()
        ));
    }

    @GetMapping("/cliente")
    @PreAuthorize("hasRole('CLIENTE')")
    public ResponseEntity<Map<String, Object>> dashboardCliente(Authentication authentication) {
        return ResponseEntity.ok(Map.of(
                "mensagem", "Dashboard do Cliente",
                "usuario", authentication.getName(),
                "recursos", new String[]{"Meus Pedidos", "Carrinho", "Favoritos"}
        ));
    }

    @GetMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Map<String, Object>> dashboardAdmin(Authentication authentication) {
        return ResponseEntity.ok(Map.of(
                "mensagem", "Dashboard do Administrador",
                "usuario", authentication.getName(),
                "recursos", new String[]{"Gerenciar Usuários", "Produtos", "Relatórios", "Configurações"}
        ));
    }
}