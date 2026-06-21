package com.example.jdata_05_resourceserver.config;

import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@EnableWebSecurity
public class ResourceServerConfig {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.mvcMatcher("/articles/**") // для всех путей /articles и все, что после /articles
                .authorizeRequests() // все эти запросы мы хотим авторизовывать
                .mvcMatchers("/articles/**") // и для всех этих же запросов (тот же паттерн)
                .access("hasAuthority('SCOPE_articles.read')") // хотим предоставлять доступ с использованием выражения на языке Spring Expression Language
                                                                // хотим проверять authority (наличие)
                                                                // префикс вместо роли - SCOPE
                                                                // со скоупом articles.read (т.е. тот скоуп, который будет у нашего клиента)
                .and()
                .oauth2ResourceServer()
                .jwt();
        return http.build();
    }
}
