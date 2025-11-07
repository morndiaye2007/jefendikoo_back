package com.exemple.jefendikoo.Repositories;

import com.exemple.jefendikoo.entities.ObjetsEntity;
import com.exemple.jefendikoo.entities.enums.StatutLocation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ObjetRepositorie extends JpaRepository<ObjetsEntity, Long>, QuerydslPredicateExecutor<ObjetsEntity> {

    /**
     * Recherche les objets par statut, triés par nom
     */
    Page<ObjetsEntity> findByStatutLocationOrderByNomAsc(StatutLocation statut, Pageable pageable);

    /**
     * Compte le nombre d'objets appartenant à un propriétaire
     */
    Long countByProprietaireId(Long proprietaireId);

    /**
     * Recherche les objets loués par un locataire spécifique
     * La requête joint la table locations pour trouver les objets en location active
     */
    @Query("SELECT DISTINCT o FROM ObjetsEntity o " +
            "JOIN o.locations l " +
            "WHERE l.locataire.id = :locataireId " +
            "AND l.statutLocation = com.exemple.jefendikoo.entities.enums.StatutLocation.OCCUPE")
    Page<ObjetsEntity> findObjetsLouesParLocataire(@Param("locataireId") Long locataireId, Pageable pageable);

    /**
     * Alternative : Si vous voulez tous les objets loués (historique complet)
     */
    @Query("SELECT DISTINCT o FROM ObjetsEntity o " +
            "JOIN o.locations l " +
            "WHERE l.locataire.id = :locataireId")
    Page<ObjetsEntity> findAllObjetsLouesParLocataire(@Param("locataireId") Long locataireId, Pageable pageable);
}