package com.web.dossierpatientapi.repository;

import com.web.dossierpatientapi.model.Consultation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ConsultationRepository extends JpaRepository<Consultation, Long> {
    List<Consultation> findByPatientId(Long patientId);
    Page<Consultation> findByPatientId(Long patientId, Pageable pageable);
    List<Consultation> findByPatientIdOrderByDateConsultationDesc(Long patientId);
    List<Consultation> findByMedecinId(Long medicinId);
    Page<Consultation> findByMedecinId(Long medecinId, Pageable pageable);
    List<Consultation> findByDateConsultationBetween(LocalDate startDate, LocalDate endDate);
    List<Consultation> findByMedecinIdAndDateConsultationBetween(Long medecinId, LocalDate startDate, LocalDate endDate);
    List<Consultation> findByPatientIdAndDateConsultationBetween(Long patientId, LocalDate startDate, LocalDate endDate);

    @Query("SELECT c FROM Consultation c WHERE LOWER(c.diagnostic) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Consultation> searchByDiagnostic( @Param("keyword") String keyword);

    @Query("SELECT c FROM Consultation c WHERE LOWER(c.motif) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Consultation> searchByMotif( @Param("keyword") String keyword);

    @Query("SELECT c.medecin.id, c.medecin.nom, c.medecin.prenom, COUNT(c)" +
           " FROM Consultation c GROUP BY c.medecin.id, c.medecin.nom, c.medecin.prenom")
    List<Object[]> countByMedecin();

    @Query("SELECT YEAR(c.dateConsultation), MONTH(c.dateConsultation), COUNT(c)" +
    "FROM Consultation c" +
    " GROUP BY YEAR(c.dateConsultation), MONTH(c.dateConsultation)" +
    " ORDER BY YEAR(c.dateConsultation) DESC, MONTH(c.dateConsultation) DESC")
    List<Object> countByMonth();

    List<Consultation> findTop10ByOrderByDateConsultationDesc();

    @Query("SELECT c FROM Consultation c WHERE c.dateConsultation = CURRENT_DATE")
    List<Consultation> findTodayConsultations();

    long countByPatientId(Long patientId);
    long countByMedecinId(Long medecinId);
}
