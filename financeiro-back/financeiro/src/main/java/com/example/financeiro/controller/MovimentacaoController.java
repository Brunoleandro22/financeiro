// financeiro/src/main/java/com/example/financeiro/controller/MovimentacaoController.java
package com.example.financeiro.controller;

import com.example.financeiro.dto.MovimentacaoDTO;
import com.example.financeiro.entity.Movimentacao;
import com.example.financeiro.repository.MovimentacaoRepository;
import com.example.financeiro.service.MovimentacaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/movimentacao")
public class MovimentacaoController {

    @Autowired
    private MovimentacaoRepository movimentacaoRepository;

    @Autowired
    private MovimentacaoService movimentacaoService;

    @PostMapping("/entrada")
    public Movimentacao registraEntrada(@RequestBody MovimentacaoDTO dto) {
        return movimentacaoService.registrarEntrada(dto);
    }

    @PostMapping("/saida")
    public Movimentacao registraSaida(@RequestBody MovimentacaoDTO dto) {
        return movimentacaoService.registrarSaida(dto);
    }

    @GetMapping("listar")
    public List<MovimentacaoDTO> listarMovimentacoes() {
        return movimentacaoService.listarMovimentacoes();
    }

    @GetMapping("/saldo")
    public BigDecimal calcularSaldo() {
        return movimentacaoService.calcularSaldo();
    }
}
