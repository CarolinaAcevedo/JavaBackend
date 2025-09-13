package com.miapp.pedidos.controller;

import com.miapp.pedidos.dto.CreateProductoRequest;
import com.miapp.pedidos.entity.Producto;
import com.miapp.pedidos.service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {
    private final ProductoService service;
    public ProductoController(ProductoService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<Producto> create(@Valid @RequestBody CreateProductoRequest req) {
        Producto p = new Producto();
        p.setNombre(req.getNombre());
        p.setDescripcion(req.getDescripcion());
        p.setPrecio(req.getPrecio());
        p.setStock(req.getStock());
        Producto created = service.create(p);
        return ResponseEntity.created(URI.create("/api/productos/" + created.getId())).body(created);
    }

    @GetMapping
    public ResponseEntity<List<Producto>> list() {
        return ResponseEntity.ok(service.listAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Producto> get(@PathVariable Long id) {
        return service.getById(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
