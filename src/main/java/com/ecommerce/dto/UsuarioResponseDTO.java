// ===== 7. UsuarioResponseDTO.java =====
package com.ecommerce.dto;

import com.ecommerce.model.Role;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class UsuarioResponseDTO {

    private Long id;
    private String nome;
    private String email;
    private Role role;
}
