// Java
package com.example.financeiro.service;

import com.example.financeiro.ENUM.TipoMovimentacao;
import com.example.financeiro.dto.MovimentacaoDTO;
import com.example.financeiro.entity.Cliente;
import com.example.financeiro.entity.Movimentacao;
import com.example.financeiro.entity.Produto;
import com.example.financeiro.repository.ClienteRepository;
import com.example.financeiro.repository.MovimentacaoRepository;
import com.example.financeiro.repository.ProdutoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class MovimentacaoServiceTest {

    @Mock
    MovimentacaoRepository movimentacaoRepository;

    @Mock
    ClienteRepository clienteRepository;

    @Mock
    ProdutoRepository produtoRepository;

    @InjectMocks
    MovimentacaoService movimentacaoService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void deveLancarExcecaoQuandoQuantidadeEntradaInvalida() {
        MovimentacaoDTO dto = new MovimentacaoDTO(null, TipoMovimentacao.ENTRADA, null, null,
                null, null, "Fornecedor X", 1L, "Produto A", -5);

        Exception exception = assertThrows(RuntimeException.class, () -> {
            movimentacaoService.registrarEntrada(dto);
        });
        assertEquals("Quantidade deve ser maior que zero", exception.getMessage());
    }

    @Test
    void deveLancarExcecaoQuandoProdutoEntradaNaoExiste() {
        MovimentacaoDTO dto = new MovimentacaoDTO(null, TipoMovimentacao.ENTRADA, null, null,
                null, null, "Fornecedor X", 999L, "Produto Inexistente", 5);

        Mockito.when(produtoRepository.findById(999L)).thenReturn(Optional.empty());

        Exception exception = assertThrows(RuntimeException.class, () -> {
            movimentacaoService.registrarEntrada(dto);
        });
        assertEquals("Produto não existe", exception.getMessage());
    }

    @Test
    void deveLancarExcecaoQuandoQuantidadeSaidaInvalida() {
        MovimentacaoDTO dto = new MovimentacaoDTO(null, TipoMovimentacao.SAIDA, null, null,
                1L, "Cliente Y", null, 1L, "Produto A", 0);

        Exception exception = assertThrows(RuntimeException.class, () -> {
            movimentacaoService.registrarSaida(dto);
        });
        assertEquals("Quantidade deve ser maior que zero", exception.getMessage());
    }

    @Test
    void deveLancarExcecaoQuandoClienteSaidaNaoExiste() {
        MovimentacaoDTO dto = new MovimentacaoDTO(null, TipoMovimentacao.SAIDA, null, null,
                999L, "Cliente Inexistente", null, 1L, "Produto A", 5);

        Mockito.when(clienteRepository.findById(999L)).thenReturn(Optional.empty());

        Exception exception = assertThrows(RuntimeException.class, () -> {
            movimentacaoService.registrarSaida(dto);
        });
        assertEquals("Cliente não existe", exception.getMessage());
    }

    @Test
    void deveLancarExcecaoQuandoProdutoSaidaNaoExiste() {
        MovimentacaoDTO dto = new MovimentacaoDTO(null, TipoMovimentacao.SAIDA, null, null,
                1L, "Cliente Y", null, 999L, "Produto Inexistente", 5);

        Mockito.when(clienteRepository.findById(1L)).thenReturn(Optional.of(new Cliente()));
        Mockito.when(produtoRepository.findById(999L)).thenReturn(Optional.empty());

        Exception exception = assertThrows(RuntimeException.class, () -> {
            movimentacaoService.registrarSaida(dto);
        });
        assertEquals("Produto não existe", exception.getMessage());
    }

    @Test
    void deveLancarExcecaoQuandoEstoqueInsuficienteNaSaida() {
        MovimentacaoDTO dto = new MovimentacaoDTO(null, TipoMovimentacao.SAIDA, null, null,
                1L, "Cliente Y", null, 1L, "Produto A", 50);

        Cliente cliente = new Cliente();
        cliente.setId(1L);

        Produto produto = new Produto();
        produto.setId(1L);
        produto.setQuantidade(10);

        Mockito.when(clienteRepository.findById(1L)).thenReturn(Optional.of(cliente));
        Mockito.when(produtoRepository.findById(1L)).thenReturn(Optional.of(produto));

        Exception exception = assertThrows(RuntimeException.class, () -> {
            movimentacaoService.registrarSaida(dto);
        });
        assertEquals("Estoque insuficiente", exception.getMessage());
    }

    @Test
    void deveCalcularSaldoCorretamente() {
        Movimentacao entrada = new Movimentacao();
        entrada.setTipo(TipoMovimentacao.ENTRADA);
        entrada.setValor(BigDecimal.valueOf(500.0));

        Movimentacao saida = new Movimentacao();
        saida.setTipo(TipoMovimentacao.SAIDA);
        saida.setValor(BigDecimal.valueOf(200.0));

        Mockito.when(movimentacaoRepository.findAll())
                .thenReturn(java.util.Arrays.asList(entrada, saida));

        BigDecimal saldo = movimentacaoService.calcularSaldo();

        assertEquals(BigDecimal.valueOf(300.0), saldo);
    }
}