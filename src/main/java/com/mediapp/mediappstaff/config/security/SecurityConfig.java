package com.mediapp.mediappstaff.config.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.csrf.CsrfTokenRequestAttributeHandler;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
public class SecurityConfig
{
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception
    {
        CsrfTokenRequestAttributeHandler requestHandler = new CsrfTokenRequestAttributeHandler();
        //Override the handler to not use XorCsrfTokenRequestAttributeHandler, and use the legacy behaviour:
        requestHandler.setCsrfRequestAttributeName(null); // Use default "_csrf" //fixes CSRF token error causing 403 on authenticated POSTs (non login POSTs)
        http
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(
                    "/staff/auth/login",
                    "/logout",
                    "/js/**",
                    "/css/**",
                    "/assets/**",
                    "/attributions",
                        "/support").permitAll()
                .anyRequest().authenticated())
                .formLogin(form -> form
                    .loginPage("/staff/auth/login")
                    .loginProcessingUrl("/staff/auth/login")
                    .defaultSuccessUrl("/", true)
                    .failureUrl("/staff/auth/login?error")
                    .permitAll())
                .logout(logout -> logout
                    .logoutUrl("/logout")
                    .invalidateHttpSession(true)
                    .deleteCookies("JSESSIONID")
                    .logoutSuccessUrl("/staff/auth/login?logout"))
                .csrf(withDefaults());

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder()
    {
        return new BCryptPasswordEncoder();
    }

}
