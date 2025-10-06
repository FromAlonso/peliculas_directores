package com.alonso.peliculas_y_directores.controladores;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;

@RestController
public class ControladorPeliculas {

    private static HashMap<String, String> listaPeliculas = new HashMap<String, String>();

    public ControladorPeliculas() {
        listaPeliculas.put("Winnie the Pooh", "Don Hall");	
        listaPeliculas.put("El zorro y el sabueso", "Ted Berman");
        listaPeliculas.put("Tarzán", "Kevin Lima");		
        listaPeliculas.put("Mulán", "Barry Cook");
        listaPeliculas.put("Oliver", "Kevin Lima");	
        listaPeliculas.put("Big Hero 6", "Don Hall");	
    }

    @GetMapping("/")
    public String Inicio() {
        return "Peliculas y Directores";
    }

    @GetMapping("/peliculas")
    public String obtenerTodasLasPeliculas(){
        StringBuilder resultado = new StringBuilder();
        resultado.append("Lista de todas las películas:\n");
        
        for (String pelicula : listaPeliculas.keySet()) {
            resultado.append("- ").append(pelicula).append("\n");
        }
        return resultado.toString();
    }

    @GetMapping("/peliculas/{nombre}")
    public String obtenerPeliculaPorNombre(@PathVariable String nombre){
        if (listaPeliculas.containsKey(nombre)) {
            String director = listaPeliculas.get(nombre);
            return "Película: " + nombre + ", Director: " + director;
        } else {
            return "La película no se encuentra en nuestra lista.";
        }
    }

    @GetMapping("/peliculas/director/{nombre}")
    public String obtenerPeliculasPorDirector(@PathVariable String nombre){
        List<String> peliculasDelDirector = new ArrayList<>();
        
        for (HashMap.Entry<String, String> entry : listaPeliculas.entrySet()){
            if (entry.getValue().equals(nombre)){
                peliculasDelDirector.add(entry.getKey());
            }
        }
        
        if (!peliculasDelDirector.isEmpty()){
            StringBuilder resultado = new StringBuilder();
            resultado.append("Películas del director ").append(nombre).append(":\n");
            
            for (String pelicula : peliculasDelDirector){
                resultado.append("- ").append(pelicula).append("\n");
            }
            return resultado.toString();
        } else {
            return "No contamos con películas con ese director en nuestra lista.";
        }
    }
}
