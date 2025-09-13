package com.miapp.pedidos.service;

import com.miapp.pedidos.dto.CreatePedidoRequest;
import com.miapp.pedidos.entity.*;
import com.miapp.pedidos.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Optional;

@Service
public class PedidoService {
    private final PedidoRepository pedidoRepo;
    private final ClienteRepository clienteRepo;
    private final ProductoRepository productoRepo;

    public PedidoService(PedidoRepository pedidoRepo, ClienteRepository clienteRepo, ProductoRepository productoRepo) {
        this.pedidoRepo = pedidoRepo;
        this.clienteRepo = clienteRepo;
        this.productoRepo = productoRepo;
    }

    @Transactional
    public Pedido createPedido(CreatePedidoRequest req) {
        Optional<Cliente> cOpt = clienteRepo.findById(req.getClienteId());
        if (cOpt.isEmpty()) throw new IllegalArgumentException("Cliente no encontrado: " + req.getClienteId());

        Pedido pedido = new Pedido();
        pedido.setCliente(cOpt.get());

        BigDecimal total = BigDecimal.ZERO;

        for (CreatePedidoRequest.Item it : req.getItems()) {
            Producto prod = productoRepo.findById(it.getProductoId())
                    .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado: " + it.getProductoId()));
            if (prod.getStock() < it.getCantidad()) {
                throw new IllegalArgumentException("Stock insuficiente para producto: " + prod.getId());
            }
            // descontar stock
            prod.setStock(prod.getStock() - it.getCantidad());
            productoRepo.save(prod);

            PedidoDetalle det = new PedidoDetalle();
            det.setPedido(pedido);
            det.setProducto(prod);
            det.setCantidad(it.getCantidad());
            det.setPrecioUnitario(prod.getPrecio());
            det.setSubtotal(prod.getPrecio().multiply(BigDecimal.valueOf(it.getCantidad())));
            pedido.getDetalles().add(det);
            total = total.add(det.getSubtotal());
        }

        pedido.setTotal(total);
        Pedido saved = pedidoRepo.save(pedido);
        // aquí podrías publicar evento a Service Bus si quieres
        return saved;
    }
}
