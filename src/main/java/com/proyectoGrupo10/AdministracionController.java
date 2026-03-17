package com.proyectoGrupo10;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdministracionController {

    @GetMapping("/administracion")
    public String mostrarAdmin() {
        return "administracion_usuarios"; 
    }
}
