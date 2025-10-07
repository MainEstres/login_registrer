package com.nicolas.services;

import java.util.List;

import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.nicolas.models.Usuario;
import com.nicolas.repositories.RepositorioUsuario;

@Service
public class ServicioUsuario {
    
    @Autowired
    private final RepositorioUsuario repositorioUsuario;

    public ServicioUsuario(RepositorioUsuario repositorioUsuario){
        this.repositorioUsuario = repositorioUsuario;
    }

    public List<Usuario> obtenerTodos(){
        return this.repositorioUsuario.findAll();
    }

    public Usuario agregarUno(Usuario nuevoUsuario){
        String contraseniaEncriptada = BCrypt.hashpw(nuevoUsuario.getContrasenia(), BCrypt.gensalt());

        nuevoUsuario.setContrasenia(contraseniaEncriptada);
        return this.repositorioUsuario.save(nuevoUsuario);
    }

    public Usuario obtenerPorCorreo(String correo){
        return this.repositorioUsuario.findByCorreo(correo);
    }
}
