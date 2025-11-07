package com.exemple.jefendikoo.Repositories;

import com.exemple.jefendikoo.entities.UtilisateurEntity;
import com.exemple.jefendikoo.entities.enums.RoleType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UtilisateurRepositorie extends JpaRepository<UtilisateurEntity, Long>, QuerydslPredicateExecutor<UtilisateurEntity> {

    @Query("SELECT COUNT(u) FROM UtilisateurEntity u WHERE u.role = :roleType")
    Long countByRole(@Param("roleType") RoleType roleType);

    Optional<UtilisateurEntity> findByTelephone(String telephone);
}