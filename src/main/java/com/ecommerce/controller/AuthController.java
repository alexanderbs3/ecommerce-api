// ===== 3. AuthController.java - REMOVIDO (Não precisa mais de login) =====
// Você pode deletar o AuthController completamente ou manter só para informações

package com.ecommerce.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", maxAge = 3600)
public class AuthController {

    // ✅ Endpoint para verificar se está autenticado
    @GetMapping("/info")
    public ResponseEntity<Map<String, Object>> info(Authentication authentication) {
        return ResponseEntity.ok(Map.of(
                "autenticado", true,
                "usuario", authentication.getName(),
                "authorities", authentication.getAuthorities()
        ));
    }
}