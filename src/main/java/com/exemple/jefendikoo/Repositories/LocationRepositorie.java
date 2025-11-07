package com.exemple.jefendikoo.Repositories;

import com.exemple.jefendikoo.entities.AvisEntity;
import com.exemple.jefendikoo.entities.LocationsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface LocationRepositorie extends JpaRepository<LocationsEntity, Long>, QuerydslPredicateExecutor<LocationsEntity> {

    @Query("SELECT COUNT(l) FROM LocationsEntity l WHERE l.locataire.id = :utilisateurId")
    Long countByLocataireId(@Param("utilisateurId") Long utilisateurId);

    @Query("SELECT COUNT(l) FROM LocationsEntity l WHERE l.objet.id = :objetId")
    Long countByObjetId(@Param("objetId") Long objetId);
}