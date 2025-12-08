package com.example.wings1.security;
import com.example.wings1.service.LoginService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;

@Configuration
@EnableMethodSecurity
public class SecurityConfiguration {

    private final LoginService loginService;
    private final AuthenticationFilter authenticationFilter;

    public SecurityConfiguration(LoginService loginService,
                                 AuthenticationFilter authenticationFilter) {
        this.loginService = loginService;
        this.authenticationFilter = authenticationFilter;
    }

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider p = new DaoAuthenticationProvider();
        p.setUserDetailsService(loginService);
        p.setPasswordEncoder(passwordEncoder());
        return p;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // disable globally or selectively for H2
            .headers(headers -> headers.frameOptions(frame -> frame.sameOrigin())) // allow frames for H2 console
            .sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authenticationProvider(authenticationProvider())
            .addFilterBefore(authenticationFilter, UsernamePasswordAuthenticationFilter.class)
            .authorizeHttpRequests(auth -> auth
            	    .requestMatchers("/login", "/signup").permitAll()
            	    .requestMatchers("/h2-console/**").permitAll()              // H2 console
            	    .requestMatchers("/v3/api-docs/**", "/swagger-ui/**", "/swagger-ui.html").permitAll()  // Swagger
            	   /*
            	    .requestMatchers("/bidding/add").hasRole("BIDDER")
            	    .requestMatchers("/bidding/update/**").hasRole("APPROVER")
            	    .requestMatchers("/bidding/list").hasAnyRole("BIDDER","APPROVER")
            	    .requestMatchers("/bidding/delete/**").authenticated()
            	    */
            	    .anyRequest().authenticated()
            	);

        return http.build();
    }

}
