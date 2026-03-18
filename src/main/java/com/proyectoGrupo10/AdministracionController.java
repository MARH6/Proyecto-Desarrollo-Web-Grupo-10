package com.proyectoGrupo10;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AdministracionController {

    @GetMapping("/administracion")
    public String mostrarAdmin() {
        return "administracion_usuarios";
    }

    @GetMapping("/soporte")
    public String verSoporte() {
        return "soporte"; 
    }
    
    // NUEVO: Ruta para ver la página de productos
    @GetMapping("/productos")
    public String verProductos() {
        return "productos";
    }
    
     // NUEVO: Ruta para ver la página de nuevo productos
    @GetMapping("/productos/agregar")
    public String verProductosAgregar() {
        return "productos_agregar";
    }
    
     // NUEVO: Ruta para ver la página de nuevo productos
    @GetMapping("/productos/editar")
    public String verProductosEditar() {
        return "productos_editar";
    }

     // NUEVO: Ruta para ver la página de nuevo productos
    @GetMapping("/idiomas")
    public String verIdiomas() {
        return "idiomas";
    }
    // EL MÉTODO DE ELIMINAR DEBE IR AQUÍ (ADENTRO DE LA CLASE)
    @PostMapping("/productos/eliminar/{sku}")
    public String eliminarProducto(@PathVariable String sku) {
        System.out.println("LOG: Solicitud recibida para eliminar el producto con SKU: " + sku);
        return "redirect:/productos";
    }
} 