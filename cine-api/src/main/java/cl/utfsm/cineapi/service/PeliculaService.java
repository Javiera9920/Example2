package cl.utfsm.cineapi.service;

import cl.utfsm.cineapi.model.Pelicula;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PeliculaService {
    private List<Pelicula> peliculas = new ArrayList<>();

    public List<Pelicula> obtenerTodas() {
        return peliculas;
    }

    public void guardar(Pelicula pelicula) {
        peliculas.add(pelicula);
    }

    public List<Pelicula> obtenerPorLimite(String limite) {
        return peliculas.stream().filter(p -> {
            switch (limite.toLowerCase()) {
                case "menor_edad": return p.getEdadMinima() <= 15; // [cite: 36]
                case "adolescentes": return p.getEdadMinima() > 15 && p.getEdadMinima() < 18; // [cite: 37]
                case "mayor": return p.getEdadMinima() >= 18; // [cite: 38]
                default: return false;
            }
        }).collect(Collectors.toList());
    }
}