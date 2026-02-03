package com.web.dossierpatientapi.mapper;

import com.web.dossierpatientapi.dto.request.ConsultationRequest;
import com.web.dossierpatientapi.dto.response.ConsultationResponse;
import com.web.dossierpatientapi.model.Consultation;
import org.springframework.stereotype.Component;

@Component
public class ConsultationMapper {
    public Consultation toEntity(ConsultationRequest request){
        return Consultation.builder()
                .dateConsultation(request.getDateConsultation())
                .motif(request.getMotif())
                .symptomes(request.getSymptomes())
                .diagnostic(request.getDiagnostic())
                .prescription(request.getPrescription())
                .examensComplementaires(request.getExamensComplementaires())
                .notes(request.getNotes())
                .poids(request.getPoids())
                .taille(request.getTaille())
                .tensionArterielle(request.getTensionArterielle())
                .temperature(request.getTemperature())
                .build();
    }

    public ConsultationResponse toResponse(Consultation consultation){
        return ConsultationResponse.builder()
                .id(consultation.getId())
                .dateConsultation(consultation.getDateConsultation())
                .motif(consultation.getMotif())
                .symptomes(consultation.getSymptomes())
                .diagnostic(consultation.getDiagnostic())
                .prescription(consultation.getPrescription())
                .examensComplementaires(consultation.getExamensComplementaires())
                .notes(consultation.getNotes())
                .poids(consultation.getPoids())
                .taille(consultation.getTaille())
                .tensionArterielle(consultation.getTensionArterielle())
                .temperature(consultation.getTemperature())
                .patientId(consultation.getPatient().getId())
                .medecinId(consultation.getMedecin().getId())
                .rendezVousId(consultation.getRendezVous() != null ? consultation.getRendezVous().getId() : null)
                .createdAt(consultation.getCreatedAt())
                .updatedAt(consultation.getUpdatedAt())
                .build();
    }

    public void updateEntity(Consultation consultation, ConsultationRequest request){
        consultation.setDateConsultation(request.getDateConsultation());
        consultation.setMotif(request.getMotif());
        consultation.setSymptomes(request.getSymptomes());
        consultation.setDiagnostic(request.getDiagnostic());
        consultation.setPrescription(request.getPrescription());
        consultation.setExamensComplementaires(request.getExamensComplementaires());
        consultation.setNotes(request.getNotes());
        consultation.setPoids(request.getPoids());
        consultation.setTaille(request.getTaille());
        consultation.setTensionArterielle(request.getTensionArterielle());
        consultation.setTemperature(request.getTemperature());
    }
}
