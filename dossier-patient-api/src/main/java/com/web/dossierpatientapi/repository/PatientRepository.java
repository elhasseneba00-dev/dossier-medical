package com.web.dossierpatientapi.repository;

import com.web.dossierpatientapi.enums.Genre;
import com.web.dossierpatientapi.model.Patient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface PatientRepository extends JpaRepository<Patient,Long> {

    Optional<Patient> findByNumeroSecuriteSociale(String numeroSecuriteSociale);
    boolean existsByNumeroSecuriteSociale(String numeroSecuriteSociale);
    Optional<Patient> findByEmail(String email);
    Optional<Patient> findByTelephone(String telephone);

    List<Patient> findByGenre(Genre genre);
    List<Patient> findByGroupeSanguin(String groupeSanguin);
    List<Patient> findByVilleIgnoreCase(String villeIgnoreCase);

    @Query("SELECT p FROM Patient p WHERE LOWER(p.nom) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "OR LOWER(p.prenom) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Patient> searchByNomOrPrenom( @Param("keyword") String keyword);

    @Query("SELECT p FROM Patient p WHERE LOWER(p.nom) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "OR LOWER(p.prenom) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "OR LOWER(p.email) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "OR LOWER(p.telephone) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<Patient> searchPatients(@Param("keyword") String keyword, Pageable pageable);

    @Query("SELECT p FROM Patient p WHERE p.allergies IS NOT NULL AND p.allergies <> ''")
    List<Patient> findPatientsWithAllergies();

    Page<Patient> findByVilleIgnoreCase( String ville ,Pageable pageable);

    @Query("SELECT p.genre, COUNT(p) FROM Patient p GROUP BY p.genre")
    List<Object[]> countByGenre();

    @Query("SELECT p.groupeSanguin, COUNT(p) FROM Patient p WHERE p.groupeSanguin IS NOT NULL GROUP BY p.groupeSanguin")
    List<Object[]> countByGroupeSanguin();

    List<Patient> findByDateNaisssanceBetween(LocalDate startDate, LocalDate endDate);

    List<Patient> findTop10ByOrderByCreatedAtDesc();
}
