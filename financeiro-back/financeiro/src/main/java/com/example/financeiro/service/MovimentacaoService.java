package com.example.financeiro.service;

import com.example.financeiro.ENUM.TipoMovimentacao;
import com.example.financeiro.dto.MovimentacaoDTO;
import com.example.financeiro.entity.Cliente;
import com.example.financeiro.entity.Movimentacao;
import com.example.financeiro.entity.Produto;
import com.example.financeiro.repository.ClienteRepository;
import com.example.financeiro.repository.MovimentacaoRepository;
import com.example.financeiro.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MovimentacaoService {

    @Autowired
    private MovimentacaoRepository movimentacaoRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    // ==========================
    // ENTRADA (compra / fornecedor)
    // ==========================
    public Movimentacao registrarEntrada(MovimentacaoDTO dto) {
        Movimentacao movimentacao = new Movimentacao();
        movimentacao.setTipo(TipoMovimentacao.ENTRADA);
        movimentacao.setDataHora(LocalDateTime.now());
        movimentacao.setObservacao(dto.getObservacao());

        // Define fornecedor como texto
        movimentacao.setFornecedor(dto.getFornecedorNome());

        // Atualiza estoque
        Produto produto = produtoRepository.findById(dto.getProdutoId())
                .orElseThrow(() -> new RuntimeException("Produto não existe"));
        produto.setQuantidade(produto.getQuantidade() + dto.getQuantidade());
        produtoRepository.save(produto);

        movimentacao.setProduto(produto);
        movimentacao.setQuantidade(dto.getQuantidade());
        movimentacao.setValor(produto.getPreco().multiply(BigDecimal.valueOf(dto.getQuantidade()))); // custo da compra

        return movimentacaoRepository.save(movimentacao);
    }

    // ==========================
    // SAÍDA (venda / cliente)
    // ==========================
    public Movimentacao registrarSaida(MovimentacaoDTO dto) {
        Movimentacao movimentacao = new Movimentacao();
        movimentacao.setTipo(TipoMovimentacao.SAIDA);
        movimentacao.setDataHora(LocalDateTime.now());
        movimentacao.setObservacao(dto.getObservacao());

        // Vincula cliente
        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente não existe"));
        movimentacao.setCliente(cliente);

        // Atualiza estoque
        Produto produto = produtoRepository.findById(dto.getProdutoId())
                .orElseThrow(() -> new RuntimeException("Produto não existe"));

        if (produto.getQuantidade() < dto.getQuantidade()) {
            throw new RuntimeException("Estoque insuficiente");
        }

        produto.setQuantidade(produto.getQuantidade() - dto.getQuantidade());
        produtoRepository.save(produto);

        movimentacao.setProduto(produto);
        movimentacao.setQuantidade(dto.getQuantidade());
        movimentacao.setValor(dto.getValor().multiply(BigDecimal.valueOf(dto.getQuantidade()))); // valor da venda

        return movimentacaoRepository.save(movimentacao);
    }

    // ==========================
    // LISTAGEM COMPLETA
    // ==========================
    public List<MovimentacaoDTO> listarMovimentacoes() {
        return movimentacaoRepository.findAll().stream()
                .map(m -> new MovimentacaoDTO(
                        m.getId(),
                        m.getTipo(),
                        m.getValor(),
                        m.getDataHora(),
                        m.getCliente() != null ? m.getCliente().getId() : null,
                        m.getCliente() != null ? m.getCliente().getNome() : null, // ✅ Nome do cliente
                        m.getFornecedor(),
                        m.getProduto() != null ? m.getProduto().getId() : null,
                        m.getProduto() != null ? m.getProduto().getNome() : null,
                        m.getQuantidade()
                ))
                .collect(Collectors.toList());
    }

    // ==========================
    // SALDO
    // ==========================
    public BigDecimal calcularSaldo() {
        return movimentacaoRepository.findAll().stream()
                .map(m -> {
                    if (m.getTipo() == TipoMovimentacao.SAIDA) {
                        // Venda → dinheiro entra
                        return m.getValor();
                    } else {
                        // Entrada → compra → dinheiro sai
                        return m.getValor().negate();
                    }
                })
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
