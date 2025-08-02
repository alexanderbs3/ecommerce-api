// ===== 15. AuthService.java - MELHORADO =====
package com.ecommerce.service;

import com.ecommerce.dto.LoginRequestDTO;
import com.ecommerce.dto.LoginResponseDTO;
import com.ecommerce.model.Usuario;
import com.ecommerce.repository.UsuarioRepository;
import com.ecommerce.security.JwtService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public LoginResponseDTO login(LoginRequestDTO dto) {
        try {
            // 1. Autentica o usuário usando o AuthenticationManager
            var authToken = new UsernamePasswordAuthenticationToken(dto.getEmail(), dto.getSenha());
            authenticationManager.authenticate(authToken);
            log.info("Usuário autenticado com sucesso: {}", dto.getEmail());

            // 2. Busca o usuário no banco de dados
            Usuario usuario = usuarioRepository.findByEmail(dto.getEmail())
                    .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

            // 3. Gera o JWT
            String token = jwtService.generateToken(usuario);
            log.info("Token JWT gerado para o usuário: {}", dto.getEmail());

            // 4. Retorna o DTO com o token
            return new LoginResponseDTO(token);
        } catch (BadCredentialsException e) {
            log.warn("Credenciais inválidas para o email: {}", dto.getEmail());
            throw new RuntimeException("E-mail ou senha inválidos");
        } catch (AuthenticationException e) {
            log.warn("Falha na autenticação para o email: {}", dto.getEmail());
            throw new RuntimeException("Erro na autenticação: " + e.getMessage());
        }
    }
}