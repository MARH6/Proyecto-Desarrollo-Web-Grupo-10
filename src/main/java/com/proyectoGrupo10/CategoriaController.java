package com.proyectoGrupo10; 

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CategoriaController {

    @GetMapping("/categorias")
    public String inicio() {
        return "categorias"; 
    }
}