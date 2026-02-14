package com.example.authservice.controller;

import com.example.authservice.entity.Role;
import com.example.authservice.entity.Users;
import com.example.authservice.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserService service;

    /**
     * Crée un nouvel utilisateur
     */
    @PostMapping("/create")
    public ResponseEntity<Users> create(@RequestBody Users u) {
        Users createdUsers = service.createUser(u);
        createdUsers.setPassword(null); // Ne pas renvoyer le mot de passe
        return ResponseEntity.ok(createdUsers);
    }

    /**
     * Change le rôle d'un utilisateur
     */
    @PutMapping("/role/{id}")
    public ResponseEntity<Users> changeRole(@PathVariable Long id,
                                            @RequestParam Role role) {
        Users updatedUsers = service.changeRole(id, role);
        updatedUsers.setPassword(null); // Ne pas renvoyer le mot de passe
        return ResponseEntity.ok(updatedUsers);
    }

    /**
     * Désactive un utilisateur
     */
    @PutMapping("/disable/{id}")
    public ResponseEntity<String> disable(@PathVariable Long id) {
        service.disableUser(id);
        return ResponseEntity.ok("Utilisateur désactivé avec succès");
    }
}
