package com.miapp.pedidos.controller;

import com.miapp.pedidos.dto.CreatePedidoRequest;
import com.miapp.pedidos.entity.Pedido;
import com.miapp.pedidos.repository.PedidoRepository;
import com.miapp.pedidos.service.PedidoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {
    private final PedidoService service;
    private final PedidoRepository repo;
    public PedidoController(PedidoService service, PedidoRepository repo) { this.service = service; this.repo = repo; }

    @PostMapping
    public ResponseEntity<Pedido> create(@Valid @RequestBody CreatePedidoRequest req) {
        Pedido created = service.createPedido(req);
        return ResponseEntity.created(URI.create("/api/pedidos/" + created.getId())).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pedido> get(@PathVariable Long id) {
        return repo.findById(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
