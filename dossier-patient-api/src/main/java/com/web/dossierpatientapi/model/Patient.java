package com.web.dossierpatientapi.model;

import com.web.dossierpatientapi.enums.Genre;
import com.web.dossierpatientapi.enums.GroupeSanguin;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Table(name = "t_patients")
@Builder
public class Patient extends BaseEntity {

    @NotBlank(message = "Le nom est obligatoire")
    @Column(nullable = false)
    private String nom;

    @NotBlank(message = "Le prenom est obligatoire")
    @Column(nullable = false)
    private String prenom;

    @NotNull(message = "La date de naissance est obligatoire")
    @Past(message = "La date de naissance doit être dans le passé")
    @Column(name = "date_naissance", nullable = false)
    private LocalDate dateNaissance;

    @Column(columnDefinition = "TEXT")
    private String adresse;

    private String ville;

    @Column(name = "code_postal", length = 10)
    private String codePostal;

    @Pattern(regexp = "^[0-9]{8}$", message = "Le numéro de téléphone doit être un nombre valide de 8 chiffres")
    private String telephone;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Genre genre;

    @Email(message = "L'email doit être valide")
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(name = "groupe_sanguin")
    private GroupeSanguin groupeSanguin;

    @Column(columnDefinition = "TEXT")
    private String allergies;

    @Column(name = "antecedents_medicaux", columnDefinition = "TEXT")
    private String antecedentsMedicaux;

    @Column(name = "antecedents_familliaux", columnDefinition = "TEXT")
    private String antecedentsFamiliaux;

    @Column(name = "numero_securite_social", unique = true, length = 15)
    private String numeroSecuriteSociale;

    @Column(name = "personne_contact")
    private String personneContact;

    @Column(name = "telephone_contact", length = 8)
    private String telephoneContact;

    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Consultation> consultations = new ArrayList<>();

    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<RendezVous> rendezVous = new ArrayList<>();

    public String getNomComplet() {
        return prenom + " " + nom;
    }

    public int getAge() {
        if (dateNaissance == null) return 0;
        return  Period.between(dateNaissance, LocalDate.now()).getYears();
    }


}
