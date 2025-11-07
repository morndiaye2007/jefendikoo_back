package com.exemple.jefendikoo.Repositories;

import com.exemple.jefendikoo.entities.PaiementsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaiementRepositorie extends JpaRepository<PaiementsEntity, Long>, QuerydslPredicateExecutor<PaiementsEntity> {

    @Query("SELECT SUM(p.montant) FROM PaiementsEntity p WHERE p.location.objet.id = :objetId")
    Double sumPaiementsByObjetId(@Param("objetId") Long objetId);

    @Query("SELECT SUM(p.montant) FROM PaiementsEntity p WHERE p.location.locataire.id = :utilisateurId")
    Double sumPaiementsByLocataireId(@Param("utilisateurId") Long utilisateurId);

    @Query("SELECT SUM(p.montant) FROM PaiementsEntity p")
    Double sumAllPaiements();
}