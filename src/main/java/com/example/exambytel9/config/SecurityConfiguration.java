package com.example.exambytel9.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

@Configuration
public class SecurityConfiguration {

    //Initianlisierung für den Redirector

    private final AuthenticationSuccessHandler AuthenticationRedirect;

    public SecurityConfiguration(AuthenticationSuccessHandler AuthenticationRedirect)
    {
        this.AuthenticationRedirect = AuthenticationRedirect;
    }


    @Bean
    public SecurityFilterChain configure(HttpSecurity chainBuilder) throws Exception {
        chainBuilder.authorizeHttpRequests(
                                                            // requestMatches --> dafür muss man sich nicht anmelden
                        configurer -> configurer
                                .requestMatchers("/", "/login", "/css/*").permitAll()
                                .requestMatchers("/Korrektor").hasRole("CORRECTOR") //je nach Rolle hast du access für die jeweiligen Pages
                                .requestMatchers("/Organisator").hasRole("ORGANISATOR")
                                .requestMatchers("/Student").hasRole("STUDENT")
                                .anyRequest().authenticated() // --> alle anderen muss man sich anmelden
                )
                .oauth2Login(config ->
                        config.userInfoEndpoint(
                        info -> info.userService(new AppUserService()))
                                .successHandler(AuthenticationRedirect) //Wenn ein erlaubter Login erfolgt, dann wird die AuthRedirect angewendet
                );

        return chainBuilder.build();
    }


//    CLIENT_ID=Ov23linWMAqriHzcxRAf
//    CLIENT_SECRET=eb80c0aff4c506f3054512ab8500f1a3917501a2

    //User mit passwort wurde erstellt


}
