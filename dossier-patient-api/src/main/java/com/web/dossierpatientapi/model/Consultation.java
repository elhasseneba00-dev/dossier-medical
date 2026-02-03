package com.web.dossierpatientapi.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "t_consultations")
public class Consultation extends BaseEntity {

    @NotNull(message = "Date de consultation is mandatory")
    @Column(name = "date_consultation", nullable = false)
    private LocalDateTime dateConsultation;

    @NotBlank(message = "Motif is mandatory")
    @Column(nullable = false, columnDefinition = "TEXT")
    private String motif;

    @Column(columnDefinition = "TEXT")
    private String symptomes;

    @Column(columnDefinition = "TEXT")
    private String diagnostic;

    @Column(columnDefinition = "TEXT")
    private String prescription;

    @Column(name = "exemens_complementaires", columnDefinition = "TEXT")
    private String examensComplementaires;

    @Column(columnDefinition = "TEXT")
    private String notes;

    private Double poids;
    private Double taille;

    @Column(name = "tension_arterielle", length = 10)
    private String tensionArterielle;
    private Double temperature;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "medecin_id", nullable = false)
    private Medecin medecin;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "rendez_vous_id")
    private RendezVous rendezVous;

    public Double getImc() {
        if (poids != null && taille != null && taille > 0) {
            double tailleEnMettres = taille / 100.0;
            return Math.round((poids / (tailleEnMettres * tailleEnMettres)) * 100.0) / 100.0;
        }
        return null;
    }


}
