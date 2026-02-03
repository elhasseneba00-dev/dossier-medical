package com.web.dossierpatientapi.dto.response;

import com.web.dossierpatientapi.enums.Genre;
import com.web.dossierpatientapi.enums.GroupeSanguin;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PatientResponse {
    private Long id;
    private String nom;
    private String prenom;
    private String nomComplet;
    private LocalDate dateNaissance;
    private int age;
    private Genre genre;
    private String telephone;
    private String email;
    private String adresse;
    private String ville;
    private String codePostal;
    private GroupeSanguin groupeSanguin;
    private String allergies;
    private String antecedentsMedicaux;
    private String antecedentsFamiliaux;
    private String numeroSecuriteSociale;
    private String personneContact;
    private String telephoneContact;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
