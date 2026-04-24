package cl.utfsm.cineapi.controller;

import cl.utfsm.cineapi.model.Pelicula;
import cl.utfsm.cineapi.service.PeliculaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
public class PeliculaController {

    @Autowired
    private PeliculaService service;

    @GetMapping("/verPeliculas") // [cite: 24]
    public List<Pelicula> verPeliculas() {
        return service.obtenerTodas();
    }

    @PostMapping("/crearPelicula") // [cite: 31]
    public ResponseEntity<String> crearPelicula(@RequestBody Pelicula pelicula) {
        if (pelicula.getNombre() == null || pelicula.getNombre().isEmpty()) {
            return new ResponseEntity<>("Error: Nombre inválido", HttpStatus.BAD_REQUEST); // [cite: 42]
        }
        service.guardar(pelicula);
        return new ResponseEntity<>("Película creada", HttpStatus.CREATED);
    }

    @GetMapping("/peliculas/{limite}") // [cite: 34]
    public ResponseEntity<List<Pelicula>> filtrarPorEdad(@PathVariable String limite) {
        List<Pelicula> filtradas = service.obtenerPorLimite(limite);
        if (filtradas.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT); // [cite: 42]
        }
        return new ResponseEntity<>(filtradas, HttpStatus.OK);
    }
}