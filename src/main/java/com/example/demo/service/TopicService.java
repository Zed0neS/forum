
package com.example.demo.service;

import com.example.demo.model.Topic;
import com.example.demo.model.TopicStatus;
import com.example.demo.repository.TopicRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.Optional;

@Service
public class TopicService {
    @Autowired private TopicRepository repo;

    public Page<Topic> listAll(int page, int size, String sort){
        Pageable p = PageRequest.of(page, size, Sort.by(sort));
        return repo.findAll(p);
    }

    public Optional<Topic> get(Long id){ return repo.findById(id); }

    public Topic create(Topic t){
        t.setDataCriacao(OffsetDateTime.now());
        if(t.getNomeAutor()==null) t.setNomeAutor("aluno");
        if(t.getStatus()==null) t.setStatus(TopicStatus.NAO_RESPONDIDO);
        return repo.save(t);
    }

    public Topic update(Long id, Topic updated){
        return repo.findById(id).map(t->{
            t.setMensagem(updated.getMensagem());
            t.setTitulo(updated.getTitulo());
            return repo.save(t);
        }).orElseThrow();
    }

    public void delete(Long id){ repo.deleteById(id); }
}
