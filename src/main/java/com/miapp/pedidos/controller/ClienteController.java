package com.miapp.pedidos.controller;

import com.miapp.pedidos.dto.CreateClienteRequest;
import com.miapp.pedidos.entity.Cliente;
import com.miapp.pedidos.repository.ClienteRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {
    private final ClienteRepository repo;
    public ClienteController(ClienteRepository repo) { this.repo = repo; }

    @PostMapping
    public ResponseEntity<Cliente> create(@Valid @RequestBody CreateClienteRequest req) {
        Cliente c = new Cliente();
        c.setNombre(req.getNombre());
        c.setEmail(req.getEmail());
        c.setTelefono(req.getTelefono());
        c.setDireccion(req.getDireccion());
        Cliente created = repo.save(c);
        return ResponseEntity.created(URI.create("/api/clientes/" + created.getId())).body(created);
    }

    @GetMapping
    public ResponseEntity<List<Cliente>> list() {
        return ResponseEntity.ok(repo.findAll());
    }
}
