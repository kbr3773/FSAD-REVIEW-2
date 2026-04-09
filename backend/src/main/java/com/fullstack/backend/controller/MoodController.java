package com.fullstack.backend.controller;

import com.fullstack.backend.model.Mood;
import com.fullstack.backend.repository.MoodRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/moods")
@CrossOrigin
public class MoodController {

    @Autowired
    private MoodRepository repo;

    @PostMapping
    public Mood save(@RequestBody Mood m) {
        return repo.save(m);
    }

    @GetMapping("/{userId}")
    public List<Mood> get(@PathVariable Long userId) {
        return repo.findByUserId(userId);
    }
}