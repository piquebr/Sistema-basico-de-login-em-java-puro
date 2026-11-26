package com.login.logintest.Controller;

import com.login.logintest.Model.Usuario;
import com.login.logintest.Repository.UsuarioRepository;
import com.login.logintest.Service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/Usuario")
public class UsuarioController {
    @Autowired
    UsuarioRepository usuarioRepository;
    @Autowired
    UsuarioService usuarioService;

    @PostMapping
    public Usuario criandoUsuario(@RequestBody Usuario usuario) {
        return usuarioRepository.save(usuario);

    }

    @PostMapping("/logar")
    public String logandoUsuario(@RequestBody Usuario usuario){
       return usuarioService.validacaoLogin(usuario);
    }

    @GetMapping("/Todos")
    public List<Usuario> retornandoUsuario() {
        return usuarioRepository.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Usuario> buscandoUsuarioporID(@PathVariable int id) {
       return usuarioService.buscarUsuarioPoriD(id);

    }

    @DeleteMapping("/{id}")
    public void deletandoUsuarioporID(@PathVariable int id) {
        usuarioService.deletarUsuarioPorID(id);
    }



}
