package com.example.financeiro.controller;

import com.example.financeiro.dto.ProdutoDTO;
import com.example.financeiro.entity.Produto;
import com.example.financeiro.service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produto")
public class ProdutoController {

    private ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @PostMapping
    public ProdutoDTO cadastrarProduto(@RequestBody ProdutoDTO produtoDTO){
        Produto produto = produtoService.cadastrarProduto(produtoDTO);
        return new ProdutoDTO(produto.getId(), produto.getNome(),produto.getPreco(), produto.getQuantidade());
    }
    @GetMapping
    public List<ProdutoDTO> listarProduto(){
        return produtoService.listarProdutos();

    }
    @DeleteMapping("/{id}")
    public  ProdutoDTO excluirProduto(@PathVariable Long id){
        return produtoService.excluirProduto(id);
    }
}
