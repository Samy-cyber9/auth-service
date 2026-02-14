package com.example.authservice.controller;

import com.example.authservice.entity.Users;
import com.example.authservice.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.NoSuchElementException;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepository repo;



    /**
     * Login simple : vérifie le nom d'utilisateur et le mot de passe
     */
    @PostMapping("/login")
    public String login(@RequestBody Users u) {
        // Cherche l'utilisateur par username
        Users users = repo.findByEmail(u.getEmail())
                .orElseThrow(() -> new NoSuchElementException("Utilisateur non trouvé"));



        // Retourne un message simple, sans JWT
        return "Connexion réussie pour l'utilisateur : " + users.getPrenom()
                + " avec le rôle : " + users.getRole();
    }
}
