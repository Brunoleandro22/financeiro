package com.example.financeiro.service;

import com.example.financeiro.dto.ClienteDTO;
import com.example.financeiro.entity.Cliente;
import com.example.financeiro.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClienteService {
    @Autowired
    private ClienteRepository clienteRepository;

    public Cliente cadastrarCliente(ClienteDTO clienteDTO) {
        Cliente cliente = new Cliente();

        cliente.setNome(clienteDTO.getNome());
        cliente.setEmail(clienteDTO.getEmail());
        cliente.setTelefone(clienteDTO.getTelefone());

        if (clienteRepository.existsByEmail(cliente.getEmail())) {
            throw new RuntimeException("E-mail já cadastrado!");
        }
        return clienteRepository.save(cliente);
    }

    public List<ClienteDTO> listarCliente() {
        //Pega todos os clientes do banco
        List<Cliente> clientes = clienteRepository.findAll();

        //Converte cada cliente para ClienteDTO usando stream
        List<ClienteDTO> clienteDTO = clientes.stream()
                .map(c -> new ClienteDTO(c.getId(), c.getNome(), c.getEmail(), c.getTelefone()))
                .collect(Collectors.toList());

        //Retorna a Lista de DTOs
        return clienteDTO;
    }

    public ClienteDTO excluirCliente(Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não existe"));

        clienteRepository.deleteById(id);
        return new ClienteDTO(cliente.getId(), cliente.getNome(), cliente.getEmail(), cliente.getTelefone());
    }
}
