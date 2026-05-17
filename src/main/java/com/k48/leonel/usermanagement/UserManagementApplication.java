package com.k48.leonel.usermanagement;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import lombok.AllArgsConstructor;
import org.hibernate.boot.internal.Abstract;
import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@AllArgsConstructor
@SpringBootApplication
@OpenAPIDefinition(
        info = @Info(
                title = " spring Boot Rest Api Documentation",
                description = "Spring Boot Rest Api Documentation",
                version = "V1.0",
                contact = @Contact(
                        name = "leonel nono",
                        email = "ncleonel@3gmail.com",
                        url ="https://leonel2370.github.io/"
                ),
                license = @License(
                        name= "apache 2.0",
                        url ="https://www.javaguides.net/licence"
                )
        ),
       externalDocs = @ExternalDocumentation(
               description =" Spring Boot User Management Documentation" ,
               url = "https://leonel2370.github.io/UserManagement"


        )


)
public class UserManagementApplication {

    @Bean
    public ModelMapper modelMapper(){
        return new ModelMapper();
    }

    public static void main(String[] args) {
        SpringApplication.run(UserManagementApplication.class, args);
    }

}
