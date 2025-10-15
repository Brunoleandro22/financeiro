package com.example.financeiro.service;

import com.example.financeiro.dto.ProdutoDTO;
import com.example.financeiro.entity.Produto;
import com.example.financeiro.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    public Produto cadastrarProduto(ProdutoDTO produtoDTO){
        Produto produto = new Produto();

        produto.setNome(produtoDTO.getNome());
        produto.setPreco(produtoDTO.getPreco());
        produto.setQuantidade(produtoDTO.getQuantidade());

        if(produtoRepository.existsByNome(produtoDTO.getNome())){
            throw new RuntimeException("Produto já cadastrado!");
        }
        return produtoRepository.save(produto);
    }

    public List<ProdutoDTO> listarProdutos(){
        List<Produto> listaProduto = produtoRepository.findAll();

        List<ProdutoDTO> produtoDTO = listaProduto.stream()
                .map(produto -> new ProdutoDTO(produto.getId(), produto.getNome(), produto.getPreco(), produto.getQuantidade()))
                .collect(Collectors.toList());

        return produtoDTO;
    }
    public ProdutoDTO excluirProduto( Long id){
       Produto produto = produtoRepository.findById(id)
               .orElseThrow(()-> new RuntimeException("Produto não existe"));

       produtoRepository.delete(produto);
       return new ProdutoDTO(produto.getId(), produto.getNome(), produto.getPreco(), produto.getQuantidade());
    }

}
