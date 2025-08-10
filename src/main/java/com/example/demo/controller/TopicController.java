
package com.example.demo.controller;

import com.example.demo.dto.TopicCreateDTO;
import com.example.demo.dto.TopicUpdateDTO;
import com.example.demo.model.Topic;
import com.example.demo.model.TopicStatus;
import com.example.demo.service.TopicService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/topicos")
public class TopicController {
    @Autowired private TopicService service;

    @GetMapping
    public Page<Topic> list(@RequestParam(defaultValue = "0") int page,
                            @RequestParam(defaultValue = "10") int size,
                            @RequestParam(defaultValue = "id") String sort){
        return service.listAll(page,size,sort);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id){
        return service.get(id).map(t->ResponseEntity.ok(t)).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody TopicCreateDTO dto, Authentication auth){
        Topic t = new Topic();
        t.setTitulo(dto.getTitulo());
        t.setMensagem(dto.getMensagem());
        t.setNomeCurso(dto.getNomeCurso());
        t.setNomeAutor(auth!=null?auth.getName():"anonymous");
        t.setStatus(TopicStatus.NAO_RESPONDIDO);
        Topic saved = service.create(t);
        return ResponseEntity.created(URI.create("/topicos/"+saved.getId())).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody TopicUpdateDTO dto, Authentication auth){
        Topic u = new Topic();
        u.setMensagem(dto.getMensagem());
        u.setTitulo(dto.getTitulo());
        try{
            Topic updated = service.update(id, u);
            return ResponseEntity.ok(updated);
        }catch(Exception e){
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id, Authentication auth){
        if(auth == null){
            return ResponseEntity.status(403).build();
        }
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
