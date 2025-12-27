package com.example.simpleapi;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.simpleapi.model.Task;

@RestController
public class HelloController {

    // Endpoint simple de prueba
    @GetMapping("/")
    public String home() {
        return "API corriendo correctamente";
    }

    // Endpoint básico texto
    @GetMapping("/hola")
    public String hola() {
        return "Hola, mi primera API REST funciona";
    }

    // Endpoint JSON simple
    @GetMapping("/info")
    public Map<String, Object> info() {
        Map<String, Object> datos = new HashMap<>();
        datos.put("mensaje", "Hola, mi primera API REST funciona");
        datos.put("autor", "Eric");
        datos.put("version", 1);
        return datos;
    }

    // Endpoint que devuelve una lista de tareas (modelo real)
    @GetMapping("/tareas")
    public List<Task> tareas() {

        List<Task> lista = new ArrayList<>();

        lista.add(new Task(1, "Aprender Java", "pendiente"));
        lista.add(new Task(2, "Aprender Spring Boot", "en progreso"));
        lista.add(new Task(3, "Crear una API REST", "completado"));

        return lista;
    }

    // Endpoint con parámetro en la URL
    @GetMapping("/tareas/{id}")
    public Task tareaPorId(@PathVariable int id) {
        return new Task(id, "Tarea número " + id, "pendiente");
    }
}
