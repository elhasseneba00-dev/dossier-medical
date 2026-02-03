package com.web.dossierpatientapi.repository;

import com.web.dossierpatientapi.model.Medecin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MedecinRepository extends JpaRepository<Medecin,Long> {
    List<Medecin> findBySpecialite(String specialite);
    List<Medecin> findBySpecialiteIgnoreCase(String specialite);
    Optional<Medecin> findByNumeroOrdre(String numeroOrdre);
    Optional<Medecin> findByEmail(String email);
    boolean existsByEmail(String email);
    boolean existsByNumeroOrdre(String numeroOrdre);

    @Query("SELECT m FROM Medecin m WHERE LOWER(m.nom) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "OR LOWER(m.prenom) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Medecin> searchByNomOrPrenom(@Param("keyword") String keywork);

    Optional<Medecin> findByUserId(Long userId);

    @Query("SELECT DISTINCT m.specialite FROM Medecin m ORDER BY m.specialite")
    List<String> findAllSpecialites();

    @Query("SELECT m.specialite, COUNT(m) FROM Medecin m GROUP BY m.specialite")
    List<Object[]> countBySpecialite();
}
