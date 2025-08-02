// ===== 6. DataLoader.java - CRIAR USUÁRIO PADRÃO =====
package com.ecommerce.config;

import com.ecommerce.model.Role;
import com.ecommerce.model.Usuario;
import com.ecommerce.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Cria usuário CLIENTE padrão
        if (!usuarioRepository.existsByEmail("cliente@test.com")) {
            Usuario cliente = Usuario.builder()
                    .nome("Cliente Teste")
                    .email("cliente@test.com")
                    .senha(passwordEncoder.encode("123456"))
                    .role(Role.CLIENTE)
                    .build();

            usuarioRepository.save(cliente);
            System.out.println("✅ Usuário CLIENTE criado: cliente@test.com / 123456");
        }

        // Cria usuário ADMIN padrão
        if (!usuarioRepository.existsByEmail("admin@test.com")) {
            Usuario admin = Usuario.builder()
                    .nome("Admin Teste")
                    .email("admin@test.com")
                    .senha(passwordEncoder.encode("admin"))
                    .role(Role.ADMIN)
                    .build();

            usuarioRepository.save(admin);
            System.out.println("✅ Usuário ADMIN criado: admin@test.com / admin");
        }
    }
}