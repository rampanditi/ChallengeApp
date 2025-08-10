// ChallengeController.java
package com.embarkx.ChallengeApp;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/challenges") // Base URL for all challenge-related endpoints
@CrossOrigin(origins = "http://localhost:3000/")
public class ChallengeController {
    private final ChallengeService challengeService;

    public ChallengeController(ChallengeService challengeService) {
        this.challengeService = challengeService;
    }

    @GetMapping
    public ResponseEntity<List<Challenge>> getChallenges() {
        List<Challenge> challenges = challengeService.getAllChallenges();
        if (!challenges.isEmpty()) {
            return ResponseEntity.ok(challenges);
        } else {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
    }

    @PostMapping
    public ResponseEntity<String> addChallenge(@RequestBody Challenge challenge) {
        boolean isChallengeAdded = challengeService.addChallenge(challenge);
        if (isChallengeAdded) {
            return ResponseEntity.ok("Challenge added successfully");
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Challenge not added successfully");
        }
    }

    @GetMapping("/{month}")
    public ResponseEntity<Challenge> getAChallenge(@PathVariable String month) {
        Challenge challenge = challengeService.getAChallenge(month);
        return challenge != null ? ResponseEntity.ok(challenge) : ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateChallenge(@PathVariable Long id, @RequestBody Challenge updatedChallenge) {
        boolean isChallengeUpdated = challengeService.updateChallenge(id, updatedChallenge);
        return isChallengeUpdated ? ResponseEntity.ok("Challenge updated successfully")
                : ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Challenge not updated successfully");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteChallenge(@PathVariable Long id) {
        boolean isChallengeDeleted = challengeService.deleteChallenge(id);
        return isChallengeDeleted ? ResponseEntity.ok("Challenge deleted successfully")
                : ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Challenge not deleted");
    }
}
