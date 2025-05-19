package com.example.consulting.controller;


import com.example.consulting.model.PatientModel;
import com.example.consulting.services.PatientService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/patient")
@Tag(name = "Patients", description = "API pour gérer les patients") // Groupe d’API
public class PatientController {

    @Autowired
    private PatientService patientService;

    @Operation(
        summary = "Enregistrer un patient",
        description = "Cette API permet d'ajouter un nouveau patient dans la base de données."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Patient enregistré avec succès"),
        @ApiResponse(responseCode = "400", description = "Requête invalide"),
        @ApiResponse(responseCode = "500", description = "Erreur interne du serveur")
    })

    @PostMapping("/save")
    public ResponseEntity<PatientModel> savePatient(@RequestBody PatientModel patientModel) {
        return ResponseEntity.status(HttpStatus.CREATED).body(this.patientService.savePatient(patientModel));
    }

    @Operation(
        summary = "Récupérer la liste des patients",
        description = "Cette API permet de récupérer tous les patients enregistrés dans la base de données."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Liste des patients récupérée avec succès"),
        @ApiResponse(responseCode = "500", description = "Erreur interne du serveur")
    })
    @GetMapping
    public ResponseEntity<List<PatientModel>> getPatient() {
        return ResponseEntity.status(HttpStatus.OK).body(this.patientService.getPatient());
    }

    @Operation(
        summary = "Met à jour un patient",
        description = "Permet de mettre à jour les informations d'un patient en spécifiant son ID."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Patient mis à jour avec succès"),
        @ApiResponse(responseCode = "400", description = "Requête invalide"),
        @ApiResponse(responseCode = "404", description = "Patient non trouvé")
    })
    @PutMapping("/update/{id}")
    public ResponseEntity<PatientModel> updatePatient(@PathVariable("id") int id, @RequestBody PatientModel patientModel) {
        PatientModel u = this.patientService.updatePatient(id, patientModel);
        return ResponseEntity.status(HttpStatus.OK).body(u);
    }

    @Operation(
        summary = "Supprime un patient",
        description = "Permet de supprimer un patient en spécifiant son ID."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Patient supprimé avec succès"),
        @ApiResponse(responseCode = "404", description = "Patient non trouvé")
    })
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Boolean> savaPatient(@PathVariable("id") int id) {
        Boolean u = this.patientService.deletePatient(id);
        if (u) {
            return ResponseEntity.status(HttpStatus.OK).body(u);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
    }
}
