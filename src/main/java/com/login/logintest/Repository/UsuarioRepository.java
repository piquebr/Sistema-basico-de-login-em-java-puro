package com.login.logintest.Repository;

import com.login.logintest.Model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    boolean existsBynome(String nome);
    boolean existsBysenha(String senha);

}
