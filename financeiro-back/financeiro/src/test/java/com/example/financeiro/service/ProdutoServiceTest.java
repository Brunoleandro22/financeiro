package com.example.financeiro.service;

import com.example.financeiro.dto.ProdutoDTO;
import com.example.financeiro.entity.Produto;
import com.example.financeiro.repository.ProdutoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ProdutoServiceTest {

    @Mock
    private ProdutoRepository produtoRepository;

    @InjectMocks
    private ProdutoService produtoService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this); // Inicializa os mocks
    }

    // Teste: cadastro de produto com sucesso
    @Test
    void testeCadastrarProdutoComSucesso() {
        ProdutoDTO dto = new ProdutoDTO(null, "Produto A", 100.0, 10);
        Produto produtoSalvo = new Produto(1L, "Produto A", BigDecimal.valueOf(100.0), 10);

        when(produtoRepository.existsByNome(dto.getNome())).thenReturn(false);
        when(produtoRepository.save(any(Produto.class))).thenReturn(produtoSalvo);

        Produto result = produtoService.cadastrarProduto(dto);

        assertNotNull(result);
        assertEquals("Produto A", result.getNome());
        assertEquals(10, result.getQuantidade());
        assertEquals(BigDecimal.valueOf(100.0), result.getPreco());
        assertEquals(1L, result.getId());

        verify(produtoRepository).save(any(Produto.class));
    }

    // Teste: cadastro de produto duplicado
    @Test
    void testeCadastrarProdutoDuplicado() {
        ProdutoDTO dto = new ProdutoDTO(null, "Produto A", 100.0, 10);
        when(produtoRepository.existsByNome(dto.getNome())).thenReturn(true);

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> produtoService.cadastrarProduto(dto));

        assertEquals("Produto já cadastrado!", ex.getMessage());
        verify(produtoRepository, never()).save(any(Produto.class));
    }

    // Teste: listar produtos
    @Test
    void testeListarProdutos() {
        Produto p1 = new Produto(1L, "Produto A", BigDecimal.valueOf(100.0), 10);
        Produto p2 = new Produto(2L, "Produto B", BigDecimal.valueOf(50.0), 5);

        when(produtoRepository.findAll()).thenReturn(Arrays.asList(p1, p2));

        List<ProdutoDTO> lista = produtoService.listarProdutos();

        assertEquals(2, lista.size());
        assertEquals("Produto A", lista.get(0).getNome());
        assertEquals("Produto B", lista.get(1).getNome());
    }

    // Teste: excluir produto com sucesso
    @Test
    void testeExcluirProdutoComSucesso() {
        Produto produto = new Produto(1L, "Produto A", BigDecimal.valueOf(100.0), 10);
        when(produtoRepository.findById(1L)).thenReturn(Optional.of(produto));

        ProdutoDTO excluido = produtoService.excluirProduto(1L);

        assertEquals("Produto A", excluido.getNome());
        assertEquals(BigDecimal.valueOf(100.0), excluido.getPreco());
        verify(produtoRepository).delete(produto);
    }

    // Teste: excluir produto inexistente
    @Test
    void testeExcluirProdutoInexistente() {
        when(produtoRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> produtoService.excluirProduto(99L));

        assertEquals("Produto não existe", ex.getMessage());
    }
}
