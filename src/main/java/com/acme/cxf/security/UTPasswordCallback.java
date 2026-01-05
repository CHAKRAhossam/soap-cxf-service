package com.acme.cxf.security;

import org.apache.wss4j.common.ext.WSPasswordCallback;

import javax.security.auth.callback.Callback;
import javax.security.auth.callback.CallbackHandler;
import javax.security.auth.callback.UnsupportedCallbackException;
import java.io.IOException;
import java.util.Map;

/**
 * Callback de validation WS-Security (UsernameToken)
 * Vérifie les credentials des utilisateurs pour l'authentification SOAP
 */
public class UTPasswordCallback implements CallbackHandler {
    
    private final Map<String, String> users;

    /**
     * Constructeur avec map des utilisateurs autorisés
     * @param users Map username -> password
     */
    public UTPasswordCallback(Map<String, String> users) {
        this.users = users;
    }

    @Override
    public void handle(Callback[] callbacks) throws IOException, UnsupportedCallbackException {
        for (Callback callback : callbacks) {
            if (callback instanceof WSPasswordCallback pc) {
                String username = pc.getIdentifier();
                String password = users.get(username);
                
                if (password != null) {
                    pc.setPassword(password);
                    System.out.println("[Security] Utilisateur authentifié: " + username);
                } else {
                    System.out.println("[Security] Utilisateur inconnu: " + username);
                }
            }
        }
    }
}
