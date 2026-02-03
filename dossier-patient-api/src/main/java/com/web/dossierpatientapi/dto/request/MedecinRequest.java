package com.web.dossierpatientapi.dto.request;

import com.web.dossierpatientapi.model.Consultation;
import com.web.dossierpatientapi.model.RendezVous;
import com.web.dossierpatientapi.model.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MedecinRequest {
    @NotBlank(message = "Le nom est obligatoire")
    private String nom;

    @NotBlank(message = "Le prenom est obligatoire")
    private String prenom;

    @NotBlank(message = "Specialité est obligatoire")
    private String specialite;

    @Pattern(regexp = "^[0-9]{8}$", message = "Le numéro de téléphone doit contenir 8 chiffres")
    private String telephone;

    @Email(message = "Format d'email invalide")
    private String email;

    private String numeroOrdre;
}
