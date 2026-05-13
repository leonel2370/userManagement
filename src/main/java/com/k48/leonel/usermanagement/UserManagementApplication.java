package com.k48.leonel.usermanagement;

import lombok.AllArgsConstructor;
import org.hibernate.boot.internal.Abstract;
import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@AllArgsConstructor
@SpringBootApplication
public class UserManagementApplication {

    @Bean
    public ModelMapper modelMapper(){
        return new ModelMapper();
    }

    public static void main(String[] args) {
        SpringApplication.run(UserManagementApplication.class, args);
    }

}
