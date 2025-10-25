package com.example.smartflashcards.controller;

import com.example.smartflashcards.model.Flashcard;
import com.example.smartflashcards.service.FlashcardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
public class FlashcardController {

    @Autowired
    private FlashcardService flashcardService;

    @PostMapping("/flashcard")
    public Map<String, String> addFlashcard(@RequestBody Map<String, String> body) {
        String studentId = body.get("student_id");
        String question = body.get("question");
        String answer = body.get("answer");

        Flashcard saved = flashcardService.addFlashcard(studentId, question, answer);
        return Map.of(
                "message", "Flashcard added successfully",
                "subject", saved.getSubject()
        );
    }

    @GetMapping("/get-subject")
    public List<Map<String, String>> getFlashcards(
            @RequestParam String student_id,
            @RequestParam(defaultValue = "5") int limit) {

        List<Flashcard> flashcards = flashcardService.getFlashcards(student_id, limit);

        List<Map<String, String>> result = new ArrayList<>();
        for (Flashcard f : flashcards) {
            result.add(Map.of(
                    "question", f.getQuestion(),
                    "answer", f.getAnswer(),
                    "subject", f.getSubject()
            ));
        }
        return result;
    }
}
