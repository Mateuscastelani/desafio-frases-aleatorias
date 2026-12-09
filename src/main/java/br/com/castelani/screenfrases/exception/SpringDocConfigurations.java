package br.com.castelani.screenfrases.exception;

import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringDocConfigurations {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("ScreenFrases API")
                        .description("API REST para gerenciamento e sorteio de frases clássicas de filmes e séries, com CRUD completo e exclusão lógica.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Mateus Castellani")
                                .url("https://github.com/mateuscastelani")));
    }
}
