package com.example.pedidos_api.controller;


import com.example.pedidos_api.dtos.PedidoRequestDTO;
import com.example.pedidos_api.dtos.PedidoResponseDTO;
import com.example.pedidos_api.model.Pedido;
import com.example.pedidos_api.repository.PedidoRepository;
import com.example.pedidos_api.service.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoRepository repository;

    @Autowired
    private PedidoService service;

    @PostMapping
    public ResponseEntity<Pedido> criar(@RequestBody PedidoRequestDTO request) {
        Pedido pedido = new Pedido();
        pedido.setNome(request.getNome());
        pedido.setValor(request.getValor());
        String status = service.definirStatus(request.getValor());
        pedido.setStatus(status);

        repository.save(pedido);

        return ResponseEntity.status(201).build();
    }

    @GetMapping
    public ResponseEntity<List<PedidoResponseDTO>> listar() {
        List<PedidoResponseDTO> response = repository.findAll()
                .stream()
                .map(pedido -> {
                    PedidoResponseDTO dto = new PedidoResponseDTO();
                    dto.setId(pedido.getId());
                    dto.setNome(pedido.getNome());
                    dto.setValor(pedido.getValor());
                    dto.setStatus(pedido.getStatus());
                    return dto;
                })
                .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/valor")
    public ResponseEntity<Void> atualizarValor(
            @PathVariable Long id,
            @RequestBody PedidoRequestDTO request) {

        Pedido pedido = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

        pedido.setValor(request.getValor());

        String novoStatus = service.definirStatus(request.getValor());
        pedido.setStatus(novoStatus);

        repository.save(pedido);

        return ResponseEntity.ok().build();
    }


}
