package com.exemple.jefendikoo.services;

import com.exemple.jefendikoo.models.UtilisateurDTO;

public interface AuthService {
    UtilisateurDTO authenticate(String telephone, String motdepasse);
    UtilisateurDTO register(UtilisateurDTO utilisateurDTO);
}



