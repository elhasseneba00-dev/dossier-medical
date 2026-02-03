package com.web.dossierpatientapi.repository;

import com.web.dossierpatientapi.enums.StatutRendezVous;
import com.web.dossierpatientapi.model.RendezVous;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface RendezVousRepository extends JpaRepository<RendezVous, Long> {

    List<RendezVous> findByPatientId(Long patientId);
    Page<RendezVous> findByPatientId(Long patientId, Pageable pageable);
    List<RendezVous> findByPatientIdOrderByDateHeureDesc(Long patientId);
    List<RendezVous> findByMedecinId(Long medicinId);
    Page<RendezVous> findByMedecinId(Long medecinId, Pageable pageable);
    List<RendezVous> findByStatut(StatutRendezVous status);
    List<RendezVous> findByMedecinIdAndStatut(Long medecinId, StatutRendezVous status);
    List<RendezVous> findByDateHeureBetween(LocalDateTime startDateTime, LocalDateTime endDateTime);
    List<RendezVous> findByMedecinIdAndDateHeureBetween(Long medecinId, LocalDateTime startDateTime, LocalDateTime endDateTime);

    @Query("SELECT r FROM RendezVous r WHERE r.medecin.id = :medecinId " +
            "AND DATE(r.dateHeure) = CURRENT_DATE ORDER BY r.dateHeure")
    List<RendezVous> findTodayRendezVousByMedecin(@Param("medecinId") Long medecinId);

    // Trouver tous les rendez-vous du jour
    @Query("SELECT r FROM RendezVous r WHERE DATE(r.dateHeure) = CURRENT_DATE ORDER BY r.dateHeure")
    List<RendezVous> findTodayRendezVous();

    @Query("SELECT r FROM RendezVous r WHERE r.patient.id = :patientId " +
            "AND r.dateHeure > CURRENT_TIMESTAMP AND r.statut = 'PLANIFIE' " +
            "ORDER BY r.dateHeure")
    List<RendezVous> findUpcomingRendezVousByPatient(@Param("patientId") Long patientId);

    @Query("SELECT r FROM RendezVous r WHERE r.medecin.id = :medecinId " +
            "AND r.dateHeure > CURRENT_TIMESTAMP AND r.statut = 'PLANIFIE' " +
            "ORDER BY r.dateHeure")
    List<RendezVous> findUpcomingRendezVousByMedecin(@Param("medecinId") Long medecinId);

    @Query("SELECT COUNT(r) > 0 FROM RendezVous r WHERE r.medecin.id = :medecinId " +
            "AND r.statut <> 'ANNULE' " +
            "AND r.dateHeure < :endTime AND :startTime < (r.dateHeure)")
    boolean isSlotTaken(
            @Param("medecinId") Long medecinId,
            @Param("startTime") LocalDateTime startTime,
            @Param("endTime") LocalDateTime endTime
    );

    @Query("SELECT r.statut, COUNT(r) FROM RendezVous r GROUP BY r.statut")
    List<Object[]> countByStatut();

    long countByPatientId(Long patientId);
    long countByMedecinId(Long medecinId);
    List<RendezVous> findTop10ByStatutAndDateHeureAfterOrderByDateHeureAsc(StatutRendezVous statut, LocalDateTime dateTime);
}
