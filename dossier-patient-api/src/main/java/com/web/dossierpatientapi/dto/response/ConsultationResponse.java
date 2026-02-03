package com.web.dossierpatientapi.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ConsultationResponse {

    private Long id;
    private LocalDateTime dateConsultation;
    private String motif;
    private String symptomes;
    private String diagnostic;
    private String prescription;
    private String examensComplementaires;
    private String notes;
    private Double poids;
    private Double taille;
    private Double imc;
    private String tensionArterielle;
    private Double temperature;
    private Long patientId;
    private String patientNomComplet;
    private Long medecinId;
    private String medecinNomComplet;
    private Long rendezVousId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
