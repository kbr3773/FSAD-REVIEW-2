package com.fullstack.backend.controller;

import com.fullstack.backend.model.Resource;
import com.fullstack.backend.repository.ResourceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/resources")
@CrossOrigin
public class ResourceController {

    @Autowired
    private ResourceRepository repo;

    @PostMapping
    public Resource add(Resource r) {
        return repo.save(r);
    }

    @GetMapping
    public List<Resource> all() {
        return repo.findAll();
    }

    @GetMapping("/type/{type}")
    public List<Resource> byType(@PathVariable String type) {
        return repo.findByType(type);
    }
}