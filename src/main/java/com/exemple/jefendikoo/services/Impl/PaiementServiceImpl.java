package com.exemple.jefendikoo.services.Impl;







import com.exemple.jefendikoo.Repositories.PaiementRepositorie;
import com.exemple.jefendikoo.entities.QPaiementsEntity;
import com.exemple.jefendikoo.mapper.Paiementmapper;
import com.exemple.jefendikoo.models.PaiementDTO;
import com.exemple.jefendikoo.services.PaiementService;
import com.querydsl.core.BooleanBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;
import java.util.Objects;

@Service
@Transactional
@RequiredArgsConstructor


public class PaiementServiceImpl implements PaiementService {




        private final PaiementRepositorie paiementRepository;
        private final Paiementmapper paiementmapper;

        @Override
        public PaiementDTO createPaiement(PaiementDTO paiementDTO) {
            var entity = paiementmapper.asEntity(paiementDTO);
            var entitySave = paiementRepository.save(entity);
            return paiementmapper.asDto(entitySave);    }

        @Override
        public PaiementDTO updatePaiement(PaiementDTO paiementDTO) {
            var entityUpdate = paiementmapper.asEntity(paiementDTO);
            var updatedEntity = paiementRepository.save(entityUpdate);
            return paiementmapper.asDto(updatedEntity);    }

        @Override
        public void deletePaiement(Long id) {
            if(!paiementRepository.existsById(id)) {
                throw new RuntimeException("Paiement not found");
            }
            paiementRepository.deleteById(id);
        }

        @Override
        public PaiementDTO getPaiement(Long id) {
            var entity = paiementRepository.findById(id);
            return paiementmapper.asDto(entity.get());    }

        @Override
        public Page<PaiementDTO> getAllPaiements(Map<String, String> searchParams, Pageable pageable) {
            var booleanBuilder = new BooleanBuilder();
            buildSearch(searchParams, booleanBuilder);
            return paiementRepository.findAll(booleanBuilder, pageable)
                    .map(paiementmapper::asDto);
        }

        @Override
        public Page<PaiementDTO> getAllPaiementsAgent(Map<String, String> searchParams, Pageable pageable, Long idPaiement) {
            var booleanBuilder = new BooleanBuilder();
            var qPaiement = QPaiementsEntity.paiementsEntity;
            booleanBuilder.and(qPaiement.id.eq(idPaiement));
            buildSearch(searchParams, booleanBuilder);
            return paiementRepository.findAll(booleanBuilder, pageable)
                    .map(paiementmapper::asDto);
        }

        private void buildSearch(Map<String, String> searchParams, BooleanBuilder booleanBuilder) {
            if (Objects.nonNull(searchParams)) {
                var qEntity = QPaiementsEntity.paiementsEntity;
                if (searchParams.containsKey("moyenPaiement"))
                    booleanBuilder.and(qEntity.moyenPaiement.stringValue().equalsIgnoreCase(searchParams.get("moyenPaiement")));

                if (searchParams.containsKey("statutPaiement"))
                    booleanBuilder.and(qEntity.montant.stringValue().equalsIgnoreCase(searchParams.get("statutPaiement")));


                if (searchParams == null || searchParams.isEmpty()) return;
                if (searchParams.containsKey("datePaiement")){
                    Date date = null;
                    try {
                        date = new SimpleDateFormat("yyyy-MM-dd").parse(searchParams.get("datePaiement"));
                        booleanBuilder.and(qEntity.datePaiement.loe(date)); // less or equal

                    } catch (ParseException e) {
                        throw new RuntimeException("Format de date_fin invalide (attendu: yyyy-MM-dd)",e);
                    }
                }


            }
        }

    }


