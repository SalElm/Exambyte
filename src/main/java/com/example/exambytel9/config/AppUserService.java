package com.example.exambytel9.config;

import org.springframework.security.access.annotation.Secured;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserService;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;



//Hier wird alsu quasi eine Rolle definiert -> hier ADMIN

@Service
public class AppUserService implements OAuth2UserService {

    private final DefaultOAuth2UserService defaultOAuth2UserService = new DefaultOAuth2UserService();

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {

        System.out.println("User Service called ");

        OAuth2User originalUser = defaultOAuth2UserService.loadUser(userRequest); // der aktuelle user auf der website

        // GitHub-Benutzername abrufen
        String login = originalUser.getAttribute("login");

        // Liste der erlaubten Benutzer
        Set<String> allowedUsers = Set.of("GazmendK", "trisi18", "vietkuma", "i-dontlikecoding", "SalElm");

        // Überprüfen, ob der Benutzer erlaubt ist
        if (!allowedUsers.contains(login)) {
            throw new OAuth2AuthenticationException("Access denied for user: " + login);
        }

        // Rollen basierend auf dem Benutzer festlegen
        Set<GrantedAuthority> authorities = new HashSet<>(originalUser.getAuthorities());

        if ("GazmendK".equals(login)) {
            authorities.add(new SimpleGrantedAuthority("ROLE_ORGANISATOR"));
        } else if ("trisi18".equals(login)) {
            authorities.add(new SimpleGrantedAuthority("ROLE_ORGANISATOR"));
        } else if ("vietkuma".equals(login)) {
            authorities.add(new SimpleGrantedAuthority("ROLE_CORRECTOR"));
        } else if ("i-dontlikecoding".equals(login)) {
            authorities.add(new SimpleGrantedAuthority("ROLE_STUDENT"));
        } else if ("SalElm".equals(login)) {
            authorities.add(new SimpleGrantedAuthority("ROLE_CORRECTOR"));
        }
                                    //seine rollen, seine attribute, und der key/id
        return new DefaultOAuth2User(authorities, originalUser.getAttributes(), "id");

    }





}
