package com.exemple.jefendikoo.services.Impl;

import com.exemple.jefendikoo.Repositories.UtilisateurRepositorie;
import com.exemple.jefendikoo.entities.UtilisateurEntity;
import com.exemple.jefendikoo.mapper.UtilisateurMapper;
import com.exemple.jefendikoo.models.UtilisateurDTO;
import com.exemple.jefendikoo.services.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UtilisateurRepositorie utilisateurRepository;
    private final UtilisateurMapper utilisateurMapper;

    @Override
    public UtilisateurDTO authenticate(String telephone, String motdepasse) {
        UtilisateurEntity user = utilisateurRepository.findByTelephone(telephone)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        if (!motdepasse.equals(user.getMotdepasse())) {
            throw new RuntimeException("Mot de passe incorrect");
        }
        return utilisateurMapper.asDto(user);
    }

    @Override
    public UtilisateurDTO register(UtilisateurDTO utilisateurDTO) {
        // unicité téléphone
        utilisateurRepository.findByTelephone(utilisateurDTO.getTelephone())
                .ifPresent(u -> { throw new RuntimeException("Téléphone déjà utilisé"); });

        UtilisateurEntity toSave = utilisateurMapper.asEntity(utilisateurDTO);
        UtilisateurEntity saved = utilisateurRepository.save(toSave);
        return utilisateurMapper.asDto(saved);
    }
}



