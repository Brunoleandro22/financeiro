package com.example.financeiro.dto;

import com.example.financeiro.ENUM.NivelAcesso;

public class UsuarioDTO {

    private Long id;
    private String nome;
    private String email;
    private NivelAcesso nivelAcesso;
    private String senha;

    public UsuarioDTO() {
    }

    public UsuarioDTO(Long id, String nome, String email, NivelAcesso nivelAcesso , String senha) {
        this.id = id;
        this.nome = nome;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public NivelAcesso getNivelAcesso() {
        return nivelAcesso;
    }
    public void setNivelAcesso(NivelAcesso nivelAcesso) {
        this.nivelAcesso = nivelAcesso;
    }
    public String getSenha() {
        return senha;
    }
    public void setSenha(String senha) {
        this.senha = senha;
    }
}
