package com.web.dossierpatientapi.mapper;

import com.web.dossierpatientapi.dto.request.MedecinRequest;
import com.web.dossierpatientapi.dto.response.MedecinResponse;
import com.web.dossierpatientapi.model.Medecin;
import org.springframework.stereotype.Component;

@Component
public class MedecinMapper {
    public Medecin toEntity(MedecinRequest request) {
        return Medecin.builder()
                .nom(request.getNom())
                .prenom(request.getPrenom())
                .specialite(request.getSpecialite())
                .email(request.getEmail())
                .telephone(request.getTelephone())
                .numeroOrdre(request.getNumeroOrdre())
                .build();
    }

    public MedecinResponse toResponse(Medecin medecin) {
        return MedecinResponse.builder()
                .id(medecin.getId())
                .nom(medecin.getNom())
                .prenom(medecin.getPrenom())
                .specialite(medecin.getSpecialite())
                .email(medecin.getEmail())
                .telephone(medecin.getTelephone())
                .numeroOrdre(medecin.getNumeroOrdre())
                .createdAt(medecin.getCreatedAt())
                .updatedAt(medecin.getUpdatedAt())
                .build();
    }

    public void updateEntity(Medecin medecin, MedecinRequest request) {
        medecin.setNom(request.getNom());
        medecin.setPrenom(request.getPrenom());
        medecin.setSpecialite(request.getSpecialite());
        medecin.setEmail(request.getEmail());
        medecin.setTelephone(request.getTelephone());
        medecin.setNumeroOrdre(request.getNumeroOrdre());
    }
}
