package com.web.dossierpatientapi.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ConsultationRequest {
    @NotNull(message = "Date de consultation is mandatory")
    private LocalDateTime dateConsultation;

    @NotBlank(message = "Motif is mandatory")
    private String motif;

    private String symptomes;
    private String diagnostic;
    private String prescription;
    private String examensComplementaires;
    private String notes;
    private Double poids;
    private Double taille;
    private String tensionArterielle;
    private Double temperature;

    @NotNull(message = "L'Id du patient est obligatoire")
    private Long patientId;

    @NotNull(message = "L'Id du medecin est obligatoire")
    private Long medecinId;
    private Long rendezVousId;
}
