package com.nicolas.repositories;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.nicolas.models.Usuario;

public interface RepositorioUsuario extends CrudRepository<Usuario, Long>{
    
    List<Usuario> findAll();

    Usuario save(Usuario nuevoUsuario);

    Usuario findByCorreo(String correo);

}
