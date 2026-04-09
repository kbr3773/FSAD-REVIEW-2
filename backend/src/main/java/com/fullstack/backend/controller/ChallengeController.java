package com.fullstack.backend.controller;

import com.fullstack.backend.model.Challenge;
import com.fullstack.backend.repository.ChallengeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/challenges")
@CrossOrigin(origins = "http://localhost:3000")
public class ChallengeController {

    @Autowired
    private ChallengeRepository repo;

    // ➕ Add Challenge (Admin)
    @PostMapping
    public Challenge addChallenge(@RequestBody Challenge challenge) {
        return repo.save(challenge);
    }

    // 📋 Get All Challenges (Student)
    @GetMapping
    public List<Challenge> getAllChallenges() {
        return repo.findAll();
    }

    // 🔍 Get Challenge by ID
    @GetMapping("/{id}")
    public Challenge getChallengeById(@PathVariable Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Challenge not found"));
    }

    // ✏️ Update Challenge
    @PutMapping("/{id}")
    public Challenge updateChallenge(@PathVariable Long id, @RequestBody Challenge newChallenge) {
        return repo.findById(id).map(challenge -> {
            challenge.setTitle(newChallenge.getTitle());
            challenge.setDescription(newChallenge.getDescription());
            challenge.setDuration(newChallenge.getDuration());
            return repo.save(challenge);
        }).orElseThrow(() -> new RuntimeException("Challenge not found"));
    }

    // ❌ Delete Challenge
    @DeleteMapping("/{id}")
    public String deleteChallenge(@PathVariable Long id) {
        repo.deleteById(id);
        return "Challenge deleted successfully";
    }
}