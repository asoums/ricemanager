package com.asdigits.businessapp.ricemanager.security;

import com.asdigits.businessapp.ricemanager.repo.UtilisateurRepo;
import com.asdigits.businessapp.ricemanager.service.LoginEvent;
import com.asdigits.businessapp.ricemanager.service.LogoutEvent;
import com.asdigits.businessapp.ricemanager.service.MonUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.csrf.CookieCsrfTokenRepository;
import org.springframework.web.filter.HiddenHttpMethodFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {

    private final MonUserDetailsService userDetailsService;
    public SecurityConfig(MonUserDetailsService userDetailsService) {
        this.userDetailsService = userDetailsService;
    }


    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http, LogoutEvent logoutEvent, LoginEvent loginEvent) throws Exception {
        http
                .csrf(csrf -> csrf
                        .csrfTokenRepository(CookieCsrfTokenRepository.withHttpOnlyFalse())
                )
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/envoi/**","/login","/logout","/css/**", "/js/**", "/images/**", "/register/**" ,"/auth/user","/creer-compte").permitAll()
                        .requestMatchers("/ventes/**","/compte/**","/relances/**" ).authenticated()
                        .requestMatchers("/produits/**","/tableau-de-bord").hasAnyRole("ADMIN","GESTIONNAIRE","SUPERADMIN")
                        .requestMatchers("/activites/**").hasAnyRole("GESTIONNAIRE","SUPERADMIN")
                        .requestMatchers("/utilisateurs/**").hasAnyRole("GESTIONNAIRE","SUPERADMIN")
                        .requestMatchers("/config/**").hasAnyRole("SUPERADMIN")
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .loginProcessingUrl("/auth/user")
                        .defaultSuccessUrl("/compte", true)
                       /* .successHandler((request, response, authentication) -> {
                            System.out.println("AUTHENTIFIÉ : " + authentication.getName());
                            response.sendRedirect("/");
                        })*/
                        .successHandler(loginEvent)
                        .failureHandler((request, response, exception) -> {
                            System.out.println("ÉCHEC : " + exception.getMessage());
                            response.sendRedirect(request.getContextPath() + "/login?success=false");
                        })
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessHandler(logoutEvent)
                        .invalidateHttpSession(true)
                        .deleteCookies("JSESSIONID")
                )
                .userDetailsService(userDetailsService);


        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService(UtilisateurRepo userRepository) {
        return username -> userRepository.findByUsernameAndActifIsTrue(username)
                // .map(user -> new MyUserDetails(user))
                .orElseThrow(() -> new UsernameNotFoundException("Utilisateur non trouvé"));
    }

    @Bean
    public HiddenHttpMethodFilter hiddenHttpMethodFilter() {
        return new HiddenHttpMethodFilter();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(12);
    }
}


