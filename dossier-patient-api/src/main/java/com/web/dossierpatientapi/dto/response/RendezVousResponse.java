package com.web.dossierpatientapi.dto.response;

import com.web.dossierpatientapi.enums.StatutRendezVous;
import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RendezVousResponse {

    private Long id;
    private LocalDateTime dateHeure;
    private String motif;
    private StatutRendezVous statut;
    private String notes;
    private Integer dureeMinutes;
    private Long patientId;
    private String patientNomComplet;
    private Long medecinId;
    private String medecinNomComplet;
    private String medecinSpecialite;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
