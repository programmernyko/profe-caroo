package co.edu.sena.inventario.controller;

import co.edu.sena.inventario.model.Municipio;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/municipios")

public class MunicipioController {
    
    private final List<Municipio> municipios = List.of(
        new Municipio(1L, "Medellín", "Antioquia"),
        new Municipio(2L, "Cali", "Valle del Cauca"),
        new Municipio(3L, "Bogotá", "Cundinamarca"),
        new Municipio(4L, "Barranquilla", "Atlántico"),
        new Municipio(5L, "Cartagena", "Bolívar")
    );

    @GetMapping
    public List<Municipio> listarMunicipios() {
        return municipios;
    }

    @GetMapping("/{id}")
    public Municipio buscarMunicipio(@PathVariable Long id) {
        for (Municipio municipio : municipios) {
            if (municipio.getId().equals(id)) {
                return municipio;
            }
        }
        return null;
    }
}
