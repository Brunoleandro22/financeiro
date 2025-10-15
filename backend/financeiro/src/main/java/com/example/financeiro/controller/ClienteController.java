package com.example.financeiro.controller;

import com.example.financeiro.dto.ClienteDTO;
import com.example.financeiro.entity.Cliente;
import com.example.financeiro.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @PostMapping
    public ClienteDTO cadastrarCliente(@RequestBody ClienteDTO clienteDTO){
        Cliente cliente = clienteService.cadastrarCliente(clienteDTO);
        return new ClienteDTO(cliente.getId() , cliente.getNome(), cliente.getEmail(), cliente.getTelefone());
    }

    @GetMapping
    public List<ClienteDTO> listarCliente(){
        return clienteService.listarCliente();
    }

    @DeleteMapping("/{id}")
    public ClienteDTO excluirCliente(@PathVariable Long id){
        return clienteService.excluirCliente(id);

    }
}
