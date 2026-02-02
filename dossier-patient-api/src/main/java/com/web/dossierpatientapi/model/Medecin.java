package com.web.dossierpatientapi.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "t_medecins")
public class Medecin extends BaseEntity{

    @NotBlank(message = "Nom is mandatory")
    @Column(nullable = false)
    private String nom;

    @NotBlank(message = "Prenom is mandatory")
    @Column(nullable = false)
    private String prenom;

    @NotBlank(message = "Specialité is mandatory")
    @Column(nullable = false)
    private String specialite;

    @Pattern(regexp = "^[0-9]{8}$", message = "Telephone must be a valid 8-digit number")
    @Column(length = 8)
    private String telephone;

    @Email(message = "Email should be valid")
    @Column(unique = true)
    private String email;

    @Column(name = "numero_ordre", unique = true)
    private String numeroOrdre;

    @OneToOne(fetch= FetchType.LAZY)
    @JoinColumn(name="user_id")
    private User userId;


    @OneToMany(mappedBy = "medecin", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Consultation> consultations = new ArrayList<>();

    @OneToMany(mappedBy = "medecin", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<RendezVous> rendezVous = new ArrayList<>();

    public String getNomComplet() {
        return "Dr. " + prenom + " " + nom;
    }

}
