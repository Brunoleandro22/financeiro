package com.example.financeiro.service;

import com.example.financeiro.dto.ClienteDTO;
import com.example.financeiro.entity.Cliente;
import com.example.financeiro.repository.ClienteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ClienteServiceTest {

    @Mock
    private ClienteRepository clienteRepository;

    @InjectMocks
    private ClienteService clienteService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this); // Inicializa os mocks
    }

    @Test
    void deveCadastrarClienteComSucesso() {
        ClienteDTO dto = new ClienteDTO(null, "João", "joao@email.com", "123456");
        Cliente cliente = new Cliente(1L, "João", "joao@email.com", "123456");

        when(clienteRepository.existsByEmail(dto.getEmail())).thenReturn(false);
        when(clienteRepository.save(any(Cliente.class))).thenReturn(cliente);

        Cliente salvo = clienteService.cadastrarCliente(dto);

        assertNotNull(salvo);
        assertEquals("João", salvo.getNome());
        verify(clienteRepository).save(any(Cliente.class));
    }

    @Test
    void deveLancarExcecaoQuandoEmailDuplicado() {
        ClienteDTO dto = new ClienteDTO(null, "Maria", "maria@email.com", "999");

        when(clienteRepository.existsByEmail(dto.getEmail())).thenReturn(true);

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> clienteService.cadastrarCliente(dto));

        assertEquals("E-mail já cadastrado!", ex.getMessage());
        verify(clienteRepository, never()).save(any(Cliente.class));
    }

    @Test
    void deveListarClientes() {
        Cliente cliente1 = new Cliente(1L, "Ana", "ana@email.com", "111");
        Cliente cliente2 = new Cliente(2L, "Carlos", "carlos@email.com", "222");

        when(clienteRepository.findAll()).thenReturn(Arrays.asList(cliente1, cliente2));

        List<ClienteDTO> lista = clienteService.listarCliente();

        assertEquals(2, lista.size());
        assertEquals("Ana", lista.get(0).getNome());
    }

    @Test
    void deveExcluirClienteComSucesso() {
        Cliente cliente = new Cliente(1L, "Pedro", "pedro@email.com", "333");

        when(clienteRepository.findById(1L)).thenReturn(Optional.of(cliente));

        ClienteDTO excluido = clienteService.excluirCliente(1L);

        assertEquals("Pedro", excluido.getNome());
        verify(clienteRepository).deleteById(1L);
    }

    @Test
    void deveLancarExcecaoQuandoClienteNaoExiste() {
        when(clienteRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> clienteService.excluirCliente(99L));

        assertEquals("Cliente não existe", ex.getMessage());
        verify(clienteRepository, never()).deleteById(99L);
    }
}
