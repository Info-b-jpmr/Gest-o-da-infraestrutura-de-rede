package br.com.senai.infob.backend.gestao_rede.configs;

import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;

@Configuration 
@OpenAPIDefinition( 
    info = @Info(
        title = "Gestão de infraestrutura de rede",
        version = "1.0",
        description = "API para gestão de infraestrutura de rede"
    )
)
public class Swagger {

}
