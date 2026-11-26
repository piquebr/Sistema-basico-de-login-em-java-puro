package com.login.logintest.Service;

import com.login.logintest.Model.Usuario;
import com.login.logintest.Repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
@Service
public class UsuarioService {
    @Autowired
    UsuarioRepository usuarioRepository;
    public Usuario usuario;



    public Optional<Usuario> buscarUsuarioPoriD(int id) {

        return usuarioRepository.findById(id);
    }

    public void deletarUsuarioPorID(int id) {
        usuarioRepository.deleteById(id);
    }

    public String validacaoLogin(Usuario usuario) {
        if (usuarioRepository.existsBynome(usuario.nome )&& usuarioRepository.existsBysenha(usuario.senha)) {

           return "Logado com sucesso";
        }
        return "Usuario ou Senha estão incorretos";
    }
}





