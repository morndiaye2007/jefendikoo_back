package com.exemple.jefendikoo.Repositories;

import com.exemple.jefendikoo.entities.AvisEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface AvisRepositories extends JpaRepository<AvisEntity, Long>, QuerydslPredicateExecutor<AvisEntity> {


    @Query("SELECT AVG(CAST(a.note AS DOUBLE)) FROM AvisEntity a WHERE a.cible.id = :utilisateurId")
    Double averageNoteByObjetId(@Param("utilisateurId") Long utilisateurId);

    @Query("SELECT COUNT(a) FROM AvisEntity a WHERE a.cible.id = :utilisateurId")
    Long countByCibleId(@Param("utilisateurId") Long utilisateurId);
}