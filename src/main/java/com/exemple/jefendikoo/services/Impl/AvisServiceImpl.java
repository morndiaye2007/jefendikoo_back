package com.exemple.jefendikoo.services.Impl;

import com.exemple.jefendikoo.Repositories.AvisRepositories;
import com.exemple.jefendikoo.entities.QAvisEntity;
import com.exemple.jefendikoo.mapper.AvisMapper;
import com.exemple.jefendikoo.models.AvisDTO;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.BooleanBuilder;

import com.exemple.jefendikoo.services.AvisService;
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
public class AvisServiceImpl implements AvisService {

    private final AvisRepositories avisRepository;
    private final AvisMapper avisMapper;

    @Override
    public AvisDTO createAvis(AvisDTO avisDTO) {
        var entity = avisMapper.asEntity(avisDTO);
        var entitySave = avisRepository.save(entity);
        return avisMapper.asDto(entitySave);
    }

    @Override
    public AvisDTO updateAvis(AvisDTO avisDTO) {
        var entityUpdate = avisMapper.asEntity(avisDTO);
        var updatedEntity = avisRepository.save(entityUpdate);
        return avisMapper.asDto(updatedEntity);
    }

    @Override
    public void deleteAvis(Long id) {
        if (!avisRepository.existsById(id)) {
            throw new RuntimeException("Avis not found");
        }
        avisRepository.deleteById(id);
    }

    @Override
    public AvisDTO getAvis(Long id) {
        var entity = avisRepository.findById(id);
        if (entity.isEmpty()) {
            throw new RuntimeException("Avis not found with id: " + id);
        }
        return avisMapper.asDto(entity.get());
    }

    @Override
    public Page<AvisDTO> getAllAviss(Map<String, String> searchParams, Pageable pageable) {
        var booleanBuilder = new BooleanBuilder();
        buildSearch(searchParams, booleanBuilder);
        return avisRepository.findAll(booleanBuilder, pageable)
                .map(avisMapper::asDto);
    }

    @Override
    public Page<AvisDTO> getAllAvissAgent(Map<String, String> searchParams, Pageable pageable, Long idAgent) {
        var booleanBuilder = new BooleanBuilder();
        var qAvis = QAvisEntity.avisEntity;
        booleanBuilder.and(qAvis.id.eq(idAgent));
        buildSearch(searchParams, booleanBuilder);
        return avisRepository.findAll(booleanBuilder, pageable)
                .map(avisMapper::asDto);
    }
    
    @Override
    public Page<AvisDTO> getAvisByUtilisateur(Long utilisateurId, Pageable pageable) {
        var booleanBuilder = new BooleanBuilder();
        var qAvis = QAvisEntity.avisEntity;
        booleanBuilder.and(qAvis.cible.id.eq(utilisateurId));
        return avisRepository.findAll(booleanBuilder, pageable)
                .map(avisMapper::asDto);
    }

    private void buildSearch(Map<String, String> searchParams, BooleanBuilder booleanBuilder) {
        if (Objects.nonNull(searchParams)) {
            var qEntity = QAvisEntity.avisEntity;

            // Recherche par note
            if (searchParams.containsKey("note")) {
                booleanBuilder.and(qEntity.note.eq(searchParams.get("note")));
            }

            // Recherche par commentaire
            if (searchParams.containsKey("commentaire")) {
                booleanBuilder.and(qEntity.commentaire.containsIgnoreCase(searchParams.get("commentaire")));
            }
        }
    }
}