package com.web.dossierpatientapi.mapper;

import com.web.dossierpatientapi.dto.request.PatientRequest;
import com.web.dossierpatientapi.dto.response.PatientResponse;
import com.web.dossierpatientapi.model.Patient;
import org.springframework.stereotype.Component;

@Component
public class PatientMapper {

    public Patient toEntity(PatientRequest request){
        return Patient.builder()
                .nom(request.getNom())
                .prenom(request.getPrenom())
                .dateNaissance(request.getDateNaissance())
                .adresse(request.getAdresse())
                .ville(request.getVille())
                .codePostal(request.getCodePostal())
                .telephone(request.getTelephone())
                .email(request.getEmail())
                .genre(request.getGenre())
                .groupeSanguin((request.getGroupeSanguin()))
                .allergies(request.getAllergies())
                .antecedentsMedicaux(request.getAntecedentsMedicaux())
                .antecedentsFamiliaux(request.getAntecedentsFamiliaux())
                .numeroSecuriteSociale(request.getNumeroSecuriteSociale())
                .personneContact(request.getPersonneContact())
                .telephoneContact(request.getTelephoneContact())
                .build();
    }

    public PatientResponse toResponse(Patient entity){
        return PatientResponse.builder()
                .id(entity.getId())
                .nom(entity.getNom())
                .prenom(entity.getPrenom())
                .dateNaissance(entity.getDateNaissance())
                .adresse(entity.getAdresse())
                .ville(entity.getVille())
                .codePostal(entity.getCodePostal())
                .telephone(entity.getTelephone())
                .email(entity.getEmail())
                .genre(entity.getGenre())
                .groupeSanguin(entity.getGroupeSanguin())
                .allergies(entity.getAllergies())
                .antecedentsMedicaux(entity.getAntecedentsMedicaux())
                .antecedentsFamiliaux(entity.getAntecedentsFamiliaux())
                .numeroSecuriteSociale(entity.getNumeroSecuriteSociale())
                .personneContact(entity.getPersonneContact())
                .telephoneContact(entity.getTelephoneContact())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

    public void updateEntity(Patient patient, PatientRequest request){
        patient.setNom(request.getNom());
        patient.setPrenom(request.getPrenom());
        patient.setDateNaissance(request.getDateNaissance());
        patient.setAdresse(request.getAdresse());
        patient.setVille(request.getVille());
        patient.setCodePostal(request.getCodePostal());
        patient.setTelephone(request.getTelephone());
        patient.setEmail(request.getEmail());
        patient.setGenre(request.getGenre());
        patient.setGroupeSanguin(request.getGroupeSanguin());
        patient.setAllergies(request.getAllergies());
        patient.setAntecedentsMedicaux(request.getAntecedentsMedicaux());
        patient.setAntecedentsFamiliaux(request.getAntecedentsFamiliaux());
        patient.setNumeroSecuriteSociale(request.getNumeroSecuriteSociale());
        patient.setPersonneContact(request.getPersonneContact());
        patient.setTelephoneContact(request.getTelephoneContact());
    }
}
