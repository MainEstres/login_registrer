package com.nicolas.controllers;

import java.util.List;

import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import com.nicolas.models.LoginUsuario;
import com.nicolas.models.Usuario;
import com.nicolas.services.ServicioUsuario;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class ControladorUsuario {

    @Autowired
    private final ServicioUsuario servicioUsuario;

    public ControladorUsuario(ServicioUsuario servicioUsuario) {
        this.servicioUsuario = servicioUsuario;
    }

    @ModelAttribute("nuevoUsuario")
    public Usuario nuevoUsuario() {
        return new Usuario();
    }

    @ModelAttribute("loginUsuario")
    public LoginUsuario loginUsuario() {
        return new LoginUsuario();
    }

    @GetMapping("/")
    public String registroLogin() {
        return "index";
    }

    @GetMapping("/inicio")
    public String inicio() {
    
        return "inicio";
    }
    

    @PostMapping("/procesa/registro")
    public String agregarUsuario(@Valid @ModelAttribute("nuevoUsuario") Usuario nuevoUsuario,
            BindingResult validaciones) {

        if (!nuevoUsuario.getContrasenia().equals(nuevoUsuario.getConfirmarContrasenia())) {
            validaciones.rejectValue("confirmarContrasenia", "contraseniaNoCoincide", "Las contraseñas no coinciden");
        }

        if (validaciones.hasErrors()) {
            System.out.println(validaciones.toString());
            return "index";
        }

        nuevoUsuario = this.servicioUsuario.agregarUno(nuevoUsuario);

        return "redirect:/inicio";
    }

    @PostMapping("/procesar/login")
    public String precesarLogin(@Valid @ModelAttribute("loginUsuario") LoginUsuario loginUsuario,
            BindingResult validaciones, HttpSession sesion) {
        Usuario validandoLogin = this.servicioUsuario.obtenerPorCorreo(loginUsuario.getCorreo());

        if (validandoLogin == null) {
            validaciones.rejectValue("correo", "credencialesIncorrectas", "Correo inválido.");
        } else {
            if (!BCrypt.checkpw(loginUsuario.getContrasenia(), validandoLogin.getContrasenia())) {
                validaciones.rejectValue("contrasenia", "credencialesIncorrectas", "Credenciales incorrectas.");
            }
        }

        if (validaciones.hasErrors()) {
            return "index";
        }

        sesion.setAttribute("nombre_usuario", validandoLogin.getNombre() + validandoLogin.getApellido());
        return "redirect:/inicio";
    }

}
