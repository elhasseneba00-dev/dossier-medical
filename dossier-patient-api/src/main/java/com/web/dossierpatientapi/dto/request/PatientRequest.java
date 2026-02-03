package com.web.dossierpatientapi.dto.request;

import com.web.dossierpatientapi.enums.Genre;
import com.web.dossierpatientapi.enums.GroupeSanguin;
import com.web.dossierpatientapi.model.Consultation;
import com.web.dossierpatientapi.model.RendezVous;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PatientRequest {
    @NotBlank(message = "Le nom est obligatoire")
    private String nom;

    @NotBlank(message = "Le prenom est obligatoire")
    private String prenom;

    @NotNull(message = "La date de naissance est obligatoire")
    @Past(message = "La date de naissance doit être dans le passé")
    private LocalDate dateNaissance;

    private String adresse;
    private String ville;
    private String codePostal;

    @Pattern(regexp = "^[0-9]{8}$", message = "Le numéro de téléphone doit être un nombre valide de 8 chiffres")
    private String telephone;

    @Enumerated(EnumType.STRING)
    private Genre genre;

    @Email(message = "L'email doit être valide")
    private String email;
    private GroupeSanguin groupeSanguin;
    private String allergies;
    private String antecedentsMedicaux;
    private String antecedentsFamiliaux;
    private String numeroSecuriteSociale;
    private String personneContact;
    private String telephoneContact;
}
