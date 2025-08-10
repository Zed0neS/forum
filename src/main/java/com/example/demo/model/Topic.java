
package com.example.demo.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor
public class Topic {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    @Column(length = 2000)
    private String mensagem;
    private String nomeCurso;
    private OffsetDateTime dataCriacao;
    private String nomeAutor;
    @Enumerated(EnumType.STRING)
    private TopicStatus status;
}
