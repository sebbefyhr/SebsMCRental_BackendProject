package com.fyr.fyrmotorcyclerentals.security;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import javax.sql.DataSource;

import java.util.*;

import static org.springframework.security.web.util.matcher.AntPathRequestMatcher.antMatcher;

@Configuration
public class SecurityConfiguration implements WebMvcConfigurer {

    @Bean
    public UserDetailsManager userDetailsManager(DataSource dataSource){

        /*var uds = new InMemoryUserDetailsManager();
        var userAdmin = User.withUsername("sebfyr")
                .password("tass")
                .authorities("ADMIN")
                .build();
        uds.createUser(userAdmin);

        var userCustomer = User.withUsername("tomwig")
                .password("tassarna")
                .authorities("USER")
                .build();
        uds.createUser(userCustomer);
        return uds;
         */

        return new JdbcUserDetailsManager(dataSource);
}

    /*
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
     */

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{

        http.authorizeHttpRequests(configurer ->
                configurer
                        .requestMatchers(antMatcher("/h2-console/**"))
                        .permitAll()
                        .requestMatchers(antMatcher("/graphiql"))
                        .permitAll()
                        .requestMatchers(antMatcher(HttpMethod.GET, "/api/v1/available_bikes")).hasRole("USER")
                        .requestMatchers(antMatcher(HttpMethod.POST,"/api/v1/rent_bike")).hasRole("USER")
                        .requestMatchers(antMatcher(HttpMethod.PUT,"/api/v1/booking/**")).hasRole("USER")
                        .requestMatchers(antMatcher(HttpMethod.GET,"/api/v1/bikes/**")).hasRole("USER")
                        .requestMatchers(antMatcher(HttpMethod.GET, "/api/v1/customers")).hasRole("ADMIN")
                        .requestMatchers(antMatcher(HttpMethod.POST, "/api/v1/customers")).hasRole("ADMIN")
                        .requestMatchers(antMatcher(HttpMethod.PUT, "/api/v1/customers/**")).hasRole("ADMIN")
                        .requestMatchers(antMatcher(HttpMethod.DELETE, "/api/v1/customers/**")).hasRole("ADMIN")
                        .requestMatchers(antMatcher(HttpMethod.DELETE, "/api/v1/bookings/**")).hasRole("ADMIN")
                        .requestMatchers(antMatcher(HttpMethod.POST, "/api/v1/bike")).hasRole("ADMIN")
                        .requestMatchers(antMatcher(HttpMethod.PUT, "/api/v1/bike/**")).hasRole("ADMIN")
                        .requestMatchers(antMatcher(HttpMethod.GET, "/api/v1/allBikes")).hasRole("ADMIN")
                        .requestMatchers(antMatcher(HttpMethod.OPTIONS, "/**")).permitAll()
                        .requestMatchers(antMatcher(HttpMethod.POST, "/login")).hasAnyRole("ADMIN","USER")

        );

        http.httpBasic(Customizer.withDefaults());
        http.csrf(csrf -> csrf.disable());
        http.headers(httpSecurityHeadersConfigurer -> httpSecurityHeadersConfigurer
                .frameOptions(HeadersConfigurer.FrameOptionsConfig::sameOrigin));

        http.cors(c -> {
            CorsConfigurationSource cs = request ->{
                CorsConfiguration cc = new CorsConfiguration();
                cc.setAllowedOrigins(List.of("http://127.0.0.1:5500", "http://localhost:8585"));
                cc.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
                cc.setAllowedHeaders(List.of("*"));
                cc.setAllowCredentials(true);
                return cc;
            };
            c.configurationSource(cs);
        });

        return http.build();
    }

    /*public void addCorsMapping(CorsRegistry registry){
        registry.addMapping("/**")
                .allowedOrigins("http://127.0.0.1:5500", "http://localhost:8585")
                .allowedMethods("GET", "POST", "PUT", "DELETE")
                .allowedHeaders("*")
                .allowCredentials(true);
    }*/

}
