package com.example.financeiro.controller;

import com.example.financeiro.dto.UsuarioDTO;
import com.example.financeiro.dto.UsuarioResponseDTO;
import com.example.financeiro.entity.Usuario;
import com.example.financeiro.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    public ResponseEntity<UsuarioResponseDTO> cadastrarUsuario(@RequestBody UsuarioDTO usuarioDTO){
        Usuario usuarioSalvo = usuarioService.salvarUsuario(usuarioDTO);
        UsuarioResponseDTO responseDTO = new UsuarioResponseDTO();
        responseDTO.setNome(usuarioSalvo.getNome());
        responseDTO.setEmail(usuarioSalvo.getEmail());
        responseDTO.setNivelAcesso(usuarioSalvo.getNivelAcesso());
        return ResponseEntity.ok(responseDTO);
    }
}
