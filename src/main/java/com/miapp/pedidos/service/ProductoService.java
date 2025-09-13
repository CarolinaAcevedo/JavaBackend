package com.miapp.pedidos.service;

import com.miapp.pedidos.entity.Producto;
import com.miapp.pedidos.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {
    private final ProductoRepository repo;
    public ProductoService(ProductoRepository repo) { this.repo = repo; }

    public Producto create(Producto p) { return repo.save(p); }
    public List<Producto> listAll() { return repo.findAll(); }
    public Optional<Producto> getById(Long id) { return repo.findById(id); }
}
