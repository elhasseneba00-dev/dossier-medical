package com.web.dossierpatientapi.mapper;

import com.web.dossierpatientapi.dto.response.RendezVousResponse;
import com.web.dossierpatientapi.enums.StatutRendezVous;
import com.web.dossierpatientapi.model.RendezVous;
import org.springframework.stereotype.Component;

@Component
public class RendezVousMapper {
    public RendezVous toEntity(RendezVous request){
        return RendezVous.builder()
                .dateHeure(request.getDateHeure())
                .statut(request.getStatut() != null ? request.getStatut() : StatutRendezVous.PLANIFIE)
                .motif(request.getMotif())
                .notes(request.getNotes())
                .dureeMinutes(request.getDureeMinutes() != null ? request.getDureeMinutes() : 30)
                .build();
    }

    public RendezVousResponse toResponse(RendezVous rendezVous){
        return RendezVousResponse.builder()
                .id(rendezVous.getId())
                .dateHeure(rendezVous.getDateHeure())
                .statut(rendezVous.getStatut())
                .motif(rendezVous.getMotif())
                .notes(rendezVous.getNotes())
                .dureeMinutes(rendezVous.getDureeMinutes())
                .patientId(rendezVous.getPatient().getId())
                .patientNomComplet(rendezVous.getPatient().getNomComplet())
                .medecinId(rendezVous.getMedecin().getId())
                .medecinNomComplet(rendezVous.getMedecin().getNomComplet())
                .medecinSpecialite(rendezVous.getMedecin().getSpecialite())
                .createdAt(rendezVous.getCreatedAt())
                .updatedAt(rendezVous.getUpdatedAt())
                .build();
    }

    public void updateEntity(RendezVous rendezVous, RendezVous request){
        rendezVous.setDateHeure(request.getDateHeure());
        if (request.getStatut() != null){
            rendezVous.setStatut(request.getStatut());
        }
        rendezVous.setMotif(request.getMotif());
        rendezVous.setNotes(request.getNotes());
        if (request.getDureeMinutes() != null){
            rendezVous.setDureeMinutes(request.getDureeMinutes());
        }
    }
}
