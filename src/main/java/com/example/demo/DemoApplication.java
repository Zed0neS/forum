
package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;


import com.example.demo.model.Topic;
import com.example.demo.model.User;
import com.example.demo.model.TopicStatus;
import com.example.demo.repository.TopicRepository;
import com.example.demo.repository.UserRepository;

import java.time.OffsetDateTime;
import java.util.Set;

@SpringBootApplication
public class DemoApplication {
    public static void main(String[] args){ SpringApplication.run(DemoApplication.class, args); }

    @Bean
    CommandLineRunner init(UserRepository userRepo, TopicRepository topicRepo, PasswordEncoder passwordEncoder){
        return args -> {
            if(userRepo.count() == 0){
                userRepo.save(new User(null, "user@example.com", passwordEncoder.encode("senha"), "ROLE_USER"));
                userRepo.save(new User(null, "admin@example.com", passwordEncoder.encode("admin"), "ROLE_ADMIN"));
            }
            if(topicRepo.count() == 0){
                topicRepo.save(new Topic(null, "titulo", "mensagem", "java", OffsetDateTime.parse("2019-05-05T18:00:00Z"), "aluno", TopicStatus.NAO_RESPONDIDO));
            }
        };
    }
}
