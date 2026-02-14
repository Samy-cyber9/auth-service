package com.example.authservice.service;

import com.example.authservice.entity.Role;
import com.example.authservice.entity.StatutCompte;
import com.example.authservice.entity.Users;
import com.example.authservice.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.NoSuchElementException;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;



    /**
     * Crée un nouvel utilisateur et encode son mot de passe
     * Initialise la date de création et le statut du compte
     */
    public Users createUser(Users users) {
        //user.setPassword(encoder.encode(user.getPassword()));
        users.setDateCreation(LocalDate.now());
        if (users.getStatutCompte() == null) {
            users.setStatutCompte(StatutCompte.ACTIF);
        }
        users.setEnabled(true);
        return repo.save(users);
    }

    /**
     * Change le rôle d'un utilisateur existant
     */
    public Users changeRole(Long id, Role role) {
        Users users = repo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Utilisateur non trouvé avec id: " + id));
        users.setRole(role);
        return repo.save(users);
    }

    /**
     * Désactive un utilisateur (enabled = false)
     * et met à jour le statut du compte
     */
    public Users disableUser(Long id) {
        Users users = repo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Utilisateur non trouvé avec id: " + id));
        users.setEnabled(false);
        users.setStatutCompte(StatutCompte.INACTIF);
        return repo.save(users);
    }

    /**
     * Met à jour la date de sortie de l'utilisateur
     * et change son statut en RETRAITE si applicable
     */
    public Users setDateSortie(Long id, LocalDate dateSortie) {
        Users users = repo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Utilisateur non trouvé avec id: " + id));
        users.setDateSortie(dateSortie);
        users.setStatutCompte(StatutCompte.RETRAITE);
        users.setEnabled(false);
        return repo.save(users);
    }

    /**
     * Met à jour les informations personnelles d'un utilisateur
     */
    public Users updateUserInfo(Long id, String nom, String prenom, String email, LocalDate dateRecrute) {
        Users users = repo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Utilisateur non trouvé avec id: " + id));
        if (nom != null) users.setNom(nom);
        if (prenom != null) users.setPrenom(prenom);
        if (email != null) users.setEmail(email);
        if (dateRecrute != null) users.setDateRecrute(dateRecrute);
        return repo.save(users);
    }
}
