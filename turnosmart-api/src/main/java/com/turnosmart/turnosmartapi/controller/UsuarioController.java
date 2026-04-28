package com.turnosmart.turnosmartapi.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private List<Map<String, Object>> usuarios = new ArrayList<>();
    private int contador = 1;

    @GetMapping
    public List<Map<String, Object>> listarUsuarios() {
        return usuarios;
    }

    @PostMapping
    public String crearUsuario(@RequestBody Map<String, String> datos) {
        Map<String, Object> usuario = new HashMap<>();
        usuario.put("id", contador++);
        usuario.put("nombre", datos.get("nombre"));
        usuario.put("correo", datos.get("correo"));
        usuario.put("password", datos.get("password"));

        usuarios.add(usuario);
        return "Usuario creado correctamente";
    }

    @PutMapping("/{id}")
    public String actualizarUsuario(@PathVariable int id, @RequestBody Map<String, String> datos) {
        for (Map<String, Object> u : usuarios) {
            if ((int) u.get("id") == id) {
                u.put("nombre", datos.get("nombre"));
                u.put("correo", datos.get("correo"));
                return "Usuario actualizado";
            }
        }
        return "Usuario no encontrado";
    }

    @DeleteMapping("/{id}")
    public String eliminarUsuario(@PathVariable int id) {
        usuarios.removeIf(u -> (int) u.get("id") == id);
        return "Usuario eliminado";
    }
}