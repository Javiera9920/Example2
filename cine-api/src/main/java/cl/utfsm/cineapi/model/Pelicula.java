package cl.utfsm.cineapi.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Pelicula {
    private String nombre;
    private String nombreAbreviado;
    private int edadMinima;
    private String genero;
}
