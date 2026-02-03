package com.web.dossierpatientapi.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MedecinResponse {

    private Long id;
    private String nom;
    private String prenom;
    private String nomComplet;
    private String specialite;
    private String telephone;
    private String email;
    private String numeroOrdre;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
