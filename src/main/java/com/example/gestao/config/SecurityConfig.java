package com.example.gestao.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration // Você diz para o spring bot que voce que ira criar as regras
public class SecurityConfig {
    @Bean // Diz para o spring que ele ira criar e guardar esse objeto e esse objeto sera nossas regras
    public SecurityFilterChain filterChain(HttpSecurity http) // “SecurityFilterChain” = a lista de filtros (regras) que o Spring Security usa // “HttpSecurity” = objeto que permite configurar segurança da API

            throws Exception {

        http // Como se fosse o controle remoto que voce ativa / desativa coisas
                .csrf(csrf -> csrf.disable()) // Aqui estamos desativando o CSRF para que nao seja necessario um token especial para as requisições HTTP
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll() // Libera todas as postas, nenhuma rota exige login, nenhuma rota exige token, nenhuma rota exige permissão. Tudo livre.
                )
                .httpBasic(httpBasic -> httpBasic.disable()) // Desliga o popup de autenticação Basic Auth. Se não fizer isso, o browser fica pedindo usuário e senha
                .formLogin(form -> form.disable()); // Desliga o formulário de login padrão do Spring Security

        return http.build(); // Monta e devolve a lista de filtros
    }
}
