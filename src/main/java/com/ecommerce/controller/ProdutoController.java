// ===== 5. ProdutoController.java - MANTÉM IGUAL =====
package com.ecommerce.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/produtos")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ProdutoController {

    @GetMapping
    public ResponseEntity<List<Map<String, Object>>> listarProdutos() {
        List<Map<String, Object>> produtos = List.of(
                Map.of("id", 1, "nome", "Notebook Dell", "preco", new BigDecimal("2500.00")),
                Map.of("id", 2, "nome", "Mouse Gamer", "preco", new BigDecimal("150.00")),
                Map.of("id", 3, "nome", "Teclado Mecânico", "preco", new BigDecimal("300.00"))
        );

        return ResponseEntity.ok(produtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> buscarProduto(@PathVariable Long id) {
        Map<String, Object> produto = Map.of(
                "id", id,
                "nome", "Produto " + id,
                "preco", new BigDecimal("100.00"),
                "descricao", "Descrição do produto " + id
        );

        return ResponseEntity.ok(produto);
    }

    @GetMapping("/gerenciar")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Map<String, Object>> gerenciarProdutos() {
        return ResponseEntity.ok(Map.of(
                "mensagem", "Área de gerenciamento de produtos",
                "acoes", new String[]{"Criar", "Editar", "Excluir", "Relatórios"}
        ));
    }
}