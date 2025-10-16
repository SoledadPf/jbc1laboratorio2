package edu.cibertec.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import edu.cibertec.entity.HolaMundoEntity;

@Configuration
@ComponentScan(basePackages = "edu.cibertec")
public class AppConfig {
    @Bean
    public HolaMundoEntity holaMundoFinal(){
        return new HolaMundoEntity("Final");
    }
}
