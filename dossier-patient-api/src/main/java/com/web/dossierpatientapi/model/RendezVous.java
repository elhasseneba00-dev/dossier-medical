package com.web.dossierpatientapi.model;

import com.web.dossierpatientapi.enums.StatusRendezVous;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Table(name = "t_rendez_vous")
@Builder
public class RendezVous extends BaseEntity {

    @NotNull(message = "La date et l'heure du rendez-vous sont obligatoires")
    @Column(name = "date_heure", nullable = false)
    private LocalDateTime dateHeure;

    @Column(columnDefinition = "TEXT")
    private String motif;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private StatusRendezVous status = StatusRendezVous.PLANIFIE;

    @Column(columnDefinition = "TEXT")
    private String notes;

    @Column(name = "duree_minutes")
    @Builder.Default
    private Integer dureeMinutes = 30;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "medecin_id", nullable = false)
    private Medecin medecin;

    @OneToOne(mappedBy = "rendezVous", cascade = CascadeType.ALL)
    private Consultation consultation;

}
