package com.exemple.jefendikoo.services.Impl;

import com.exemple.jefendikoo.Repositories.ObjetRepositorie;
import com.exemple.jefendikoo.entities.ObjetsEntity;
import com.exemple.jefendikoo.entities.QObjetsEntity;
import com.exemple.jefendikoo.entities.enums.StatutLocation;
import com.exemple.jefendikoo.mapper.ObjetMapper;
import com.exemple.jefendikoo.models.ObjetDTO;
import com.exemple.jefendikoo.services.FileStorageService;
import com.exemple.jefendikoo.services.ObjetService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.querydsl.core.BooleanBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;
import java.util.Objects;

@Service
@Transactional
@RequiredArgsConstructor
public class ObjetServiceImpl implements ObjetService {

    private final ObjetRepositorie objetRepository;
    private final ObjetMapper objetMapper;
    // private final FileStorageService fileStorageService;
    private final ObjectMapper objectMapper;

    @Override
    public ObjetDTO createObjet(ObjetDTO objetDTO) {
        var entity = objetMapper.asEntity(objetDTO);
        var entitySave = objetRepository.save(entity);
        return objetMapper.asDto(entitySave);
    }

    @Override
    public ObjetDTO updateObjet(ObjetDTO objetDTO) {
        var entityUpdate = objetMapper.asEntity(objetDTO);
        var updatedEntity = objetRepository.save(entityUpdate);
        return objetMapper.asDto(updatedEntity);
    }

    @Override
    public void deleteObjet(Long id) {
        if(!objetRepository.existsById(id)) {
            throw new RuntimeException("Objet not found");
        }
        objetRepository.deleteById(id);
    }

    @Override
    public ObjetDTO getObjet(Long id) {
        var entity = objetRepository.findById(id);
        if (entity.isEmpty()) {
            throw new RuntimeException("Objet not found with id: " + id);
        }
        return objetMapper.asDto(entity.get());
    }

    @Override
    public Page<ObjetDTO> getAllObjets(Map<String, String> searchParams, Pageable pageable) {
        var booleanBuilder = new BooleanBuilder();
        buildSearch(searchParams, booleanBuilder);
        return objetRepository.findAll(booleanBuilder, pageable)
                .map(objetMapper::asDto);
    }



    private void buildSearch(Map<String, String> searchParams, BooleanBuilder booleanBuilder) {
        if (Objects.nonNull(searchParams)) {
            var qEntity = QObjetsEntity.objetsEntity;

            // Recherche par nom
            if (searchParams.containsKey("nom")) {
                booleanBuilder.and(qEntity.nom.containsIgnoreCase(searchParams.get("nom")));
            }

            // Recherche par catégorie
            if (searchParams.containsKey("categorie")) {
                booleanBuilder.and(qEntity.categorie.containsIgnoreCase(searchParams.get("categorie")));
            }

            // Recherche par description
            if (searchParams.containsKey("description")) {
                booleanBuilder.and(qEntity.description.containsIgnoreCase(searchParams.get("description")));
            }

            // Recherche par prix minimum
            if (searchParams.containsKey("prixMin")) {
                try {
                    double prixMin = Double.parseDouble(searchParams.get("prixMin"));
                    booleanBuilder.and(qEntity.prixUnitaire.goe(prixMin));
                } catch (NumberFormatException e) {
                    // Ignorer le filtre si le format est incorrect
                }
            }

            // Recherche par prix maximum
            if (searchParams.containsKey("prixMax")) {
                try {
                    double prixMax = Double.parseDouble(searchParams.get("prixMax"));
                    booleanBuilder.and(qEntity.prixUnitaire.loe(prixMax));
                } catch (NumberFormatException e) {
                    // Ignorer le filtre si le format est incorrect
                }
            }

            // Recherche par statut
            if (searchParams.containsKey("statut")) {
                try {
                    booleanBuilder.and(qEntity.statutLocation.eq(StatutLocation.valueOf(searchParams.get("statut"))));
                } catch (Exception e) {
                    // Ignorer le filtre si le format est incorrect
                }
            }
        }
    }



    @Override
    public Page<ObjetDTO> getObjetsByStatut(StatutLocation statut, Pageable pageable) {
        var booleanBuilder = new BooleanBuilder();
        var qObjet = QObjetsEntity.objetsEntity;
        booleanBuilder.and(qObjet.statutLocation.eq(statut));
        return objetRepository.findAll(booleanBuilder, pageable)
                .map(objetMapper::asDto);
    }

    @Override
    public Page<ObjetDTO> getObjetsLouesParLocataire(Long locataireId, Pageable pageable) {
        // ✅ CORRECTION : Implémentation de la méthode
        return objetRepository.findObjetsLouesParLocataire(locataireId, pageable)
                .map(objetMapper::asDto);
    }

    @Override
    public Page<ObjetDTO> getObjetsVisiblesParPreteur(Long preteurId, Pageable pageable) {
        var booleanBuilder = new BooleanBuilder();
        var qObjet = QObjetsEntity.objetsEntity;

        // Un prêteur ne voit que ses propres objets

        return objetRepository.findAll(booleanBuilder, pageable)
                .map(objetMapper::asDto);
    }

    @Override
    public String saveImage(MultipartFile image) {
        return "";
    }

    @Override
    public Page<ObjetDTO> getObjetsDisponibles(Pageable pageable) {
        // Utiliser la méthode du repository pour récupérer les objets avec statut LIBRE
        return objetRepository.findByStatutLocationOrderByNomAsc(StatutLocation.LIBRE, pageable)
                .map(objetMapper::asDto);
    }

    @Override
    public ObjetDTO parseObjetDTO(String objetJson) {
        try {
            return objectMapper.readValue(objetJson, ObjetDTO.class);
        } catch (Exception e) {
            throw new RuntimeException("Impossible de parser l'objet JSON: " + e.getMessage());
        }
    }
}