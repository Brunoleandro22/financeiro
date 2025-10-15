package com.example.financeiro.dto;

import com.example.financeiro.ENUM.TipoMovimentacao;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class MovimentacaoDTO {

    private Long id;
    private TipoMovimentacao tipo;
    private BigDecimal valor;
    private LocalDateTime dataHora;

    private Long clienteId;        // Para SAÍDA
    private String clienteNome;

    private String fornecedorNome;

    private Long produtoId;
    private String produtoNome;

    private Integer quantidade;
    private String observacao;

    // Construtor completo
    public MovimentacaoDTO(Long id, TipoMovimentacao tipo, BigDecimal valor, LocalDateTime dataHora,
                           Long clienteId, String clienteNome, String fornecedorNome,
                           Long produtoId, String produtoNome, Integer quantidade) {
        this.id = id;
        this.tipo = tipo;
        this.valor = valor;
        this.dataHora = dataHora;
        this.clienteId = clienteId;
        this.clienteNome = clienteNome;
        this.fornecedorNome = fornecedorNome;
        this.produtoId = produtoId;
        this.produtoNome = produtoNome;
        this.quantidade = quantidade;
    }

    public MovimentacaoDTO() {} // Construtor vazio necessário para @RequestBody

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TipoMovimentacao getTipo() {
        return tipo;
    }

    public void setTipo(TipoMovimentacao tipo) {
        this.tipo = tipo;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public String getClienteNome() {
        return clienteNome;
    }

    public void setClienteNome(String clienteNome) {
        this.clienteNome = clienteNome;
    }

    public String getFornecedorNome() {
        return fornecedorNome;
    }

    public void setFornecedorNome(String fornecedorNome) {
        this.fornecedorNome = fornecedorNome;
    }

    public Long getProdutoId() {
        return produtoId;
    }

    public void setProdutoId(Long produtoId) {
        this.produtoId = produtoId;
    }

    public String getProdutoNome() {
        return produtoNome;
    }

    public void setProdutoNome(String produtoNome) {
        this.produtoNome = produtoNome;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }
}
