package com.example.gestao.config;

import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Configuration;

import java.util.TimeZone;

@Configuration
public class SpringTimezoneConfig {

    @PostConstruct
    public void TimezoneConfig(){
        TimeZone setTimezone = TimeZone.getTimeZone("America/Sao_Paulo");
        TimeZone.setDefault(setTimezone);
    };

}
