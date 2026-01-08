package com.example.pedidos_api.service;


import org.springframework.stereotype.Service;

@Service
public class PedidoService {

    public String definirStatus(Double valor){
        if(valor >500){
            return "APROVADO";
        } else {
            return "PENDENTE";
        }

    }
}
