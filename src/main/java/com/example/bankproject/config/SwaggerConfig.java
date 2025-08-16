package com.example.bankproject.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

//@Configuration is a Spring annotation that marks a Java class as a configuration class.
// Spring scans the class marked with @Configuration.
@Configuration
public class SwaggerConfig {
//    “This class contains bean definitions (methods with @Bean) that you should process and manage.”
//     It processes all methods annotated with @Bean.
    @Bean
    public OpenAPI customOpenAPI() {
//        In this have a new OpenAPI object build.
//        That have to represent the OpenAPI specification represent.
                                    return new OpenAPI()
// in this have to give a API metadata such as title, description, version, contact.
                .info(new Info()
// They show the header of the swagger API
                        .title("Bank Project API Documentation")
//  They show the desciption of API in swagger
                        .description("This is the API documentation for the Bank Management System")
//  IN this have to maintain a multiple version of API
                        .version("1.0.0")
//  This is a nested object.
//  They show the details of API owner or developer
                        .contact(new Contact()
//  Contact name
                                .name("Keshav kumar kumawat")
//  Contact email
                                .email("kumawatkeshavkumar@gmail.com")
//  COntact URL
                                .url("http://localhost:8080")));
 }
}
