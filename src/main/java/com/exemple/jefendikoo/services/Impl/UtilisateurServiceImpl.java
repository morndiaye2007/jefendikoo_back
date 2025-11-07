package com.exemple.jefendikoo.services.Impl;

import com.exemple.jefendikoo.Repositories.UtilisateurRepositorie;
import com.exemple.jefendikoo.entities.QUtilisateurEntity;
import com.exemple.jefendikoo.entities.enums.RoleType;
import com.exemple.jefendikoo.mapper.UtilisateurMapper;
import com.exemple.jefendikoo.models.UtilisateurDTO;
import com.exemple.jefendikoo.services.UtilisateurService;
import com.querydsl.core.BooleanBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;
import java.util.Objects;

@Service
@Transactional
@RequiredArgsConstructor
public class UtilisateurServiceImpl implements UtilisateurService {

    private final UtilisateurRepositorie utilisateurRepository;
    private final UtilisateurMapper utilisateurMapper;

    @Override

    public UtilisateurDTO createUtilisateur(UtilisateurDTO utilisateurDTO) throws InterruptedException {
        // Définir le rôle par défaut si non spécifié
        if (utilisateurDTO.getRole() == null) {
            utilisateurDTO.setRole(RoleType.LOCATAIRE);
        }

        var entity = utilisateurMapper.asEntity(utilisateurDTO);
        var entitySave = utilisateurRepository.save(entity);
        return utilisateurMapper.asDto(entitySave);
    }

    @Override
    public UtilisateurDTO updateUtilisateur(UtilisateurDTO utilisateurDTO) {
        var entityUpdate = utilisateurMapper.asEntity(utilisateurDTO);
        var updatedEntity = utilisateurRepository.save(entityUpdate);
        return utilisateurMapper.asDto(updatedEntity);
    }

    @Override
    public void deleteUtilisateur(Long id) {
        if (!utilisateurRepository.existsById(id)) {
            throw new RuntimeException("Utilisateur not found");
        }
        utilisateurRepository.deleteById(id);
    }

    @Override
    public UtilisateurDTO getUtilisateur(Long id) {
        var entity = utilisateurRepository.findById(id);
        if (entity.isEmpty()) {
            throw new RuntimeException("Utilisateur not found with id: " + id);
        }
        return utilisateurMapper.asDto(entity.get());
    }

    @Override
    public Page<UtilisateurDTO> getAllUtilisateurs(Map<String, String> searchParams, Pageable pageable) {
        var booleanBuilder = new BooleanBuilder();
        buildSearch(searchParams, booleanBuilder);
        return utilisateurRepository.findAll(booleanBuilder, pageable)
                .map(utilisateurMapper::asDto);
    }
    
    @Override
    public Page<UtilisateurDTO> getUtilisateursByRole(RoleType role, Pageable pageable) {
        var booleanBuilder = new BooleanBuilder();
        var qUtilisateur = QUtilisateurEntity.utilisateurEntity;
        booleanBuilder.and(qUtilisateur.role.eq(role));
        return utilisateurRepository.findAll(booleanBuilder, pageable)
                .map(utilisateurMapper::asDto);
    }

    private void buildSearch(Map<String, String> searchParams, BooleanBuilder booleanBuilder) {
        if (Objects.nonNull(searchParams)) {
            var qEntity = QUtilisateurEntity.utilisateurEntity;

            // Recherche par nom
            if (searchParams.containsKey("nom")) {
                booleanBuilder.and(qEntity.nomComplet.containsIgnoreCase(searchParams.get("nom")));
            }

            // Recherche par email
            if (searchParams.containsKey("email")) {
                booleanBuilder.and(qEntity.email.containsIgnoreCase(searchParams.get("email")));
            }

            // Recherche par téléphone
            if (searchParams.containsKey("telephone")) {
                booleanBuilder.and(qEntity.telephone.containsIgnoreCase(searchParams.get("telephone")));
            }

            // Recherche par rôle
            if (searchParams.containsKey("role")) {
                try {
                    booleanBuilder.and(qEntity.role.eq(RoleType.valueOf(searchParams.get("role").toUpperCase())));
                } catch (Exception e) {
                    // Ignorer le filtre si le format est incorrect
                }
            }
        }
    }
}