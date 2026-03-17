package com.proyectoGrupo10;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class NotificacionController {

    @GetMapping("/notificaciones")
    public String verNotificaciones() {
        return "notificaciones";
    }
}