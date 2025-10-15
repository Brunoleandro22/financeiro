package com.example.financeiro.repository;

import com.example.financeiro.entity.Cliente;
import com.example.financeiro.entity.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    boolean existsByNome(String nome);

}
