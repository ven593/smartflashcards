package com.example.smartflashcards.service;

import com.example.smartflashcards.model.Flashcard;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class FlashcardService {

    // Temporary in-memory storage
    private final Map<String, List<Flashcard>> studentFlashcards = new ConcurrentHashMap<>();

    // Rule-based subject detection
    private static final Map<String, String> keywordToSubject = Map.ofEntries(
            Map.entry("photosynthesis", "Biology"),
            Map.entry("cell", "Biology"),
            Map.entry("dna", "Biology"),
            Map.entry("atom", "Chemistry"),
            Map.entry("molecule", "Chemistry"),
            Map.entry("reaction", "Chemistry"),
            Map.entry("newton", "Physics"),
            Map.entry("gravity", "Physics"),
            Map.entry("force", "Physics"),
            Map.entry("algorithm", "Computer Science"),
            Map.entry("data", "Computer Science"),
            Map.entry("loop", "Computer Science"),
            Map.entry("economy", "Economics"),
            Map.entry("demand", "Economics"),
            Map.entry("supply", "Economics"),
            Map.entry("revolution", "History"),
            Map.entry("war", "History"),
            Map.entry("king", "History")
    );

    // Detect subject using keyword matching
    private String detectSubject(String text) {
        String lower = text.toLowerCase();
        for (Map.Entry<String, String> entry : keywordToSubject.entrySet()) {
            if (lower.contains(entry.getKey())) {
                return entry.getValue();
            }
        }
        return "General"; // Default fallback
    }

    // Add flashcard
    public Flashcard addFlashcard(String studentId, String question, String answer) {
        String subject = detectSubject(question + " " + answer);
        Flashcard flashcard = new Flashcard(studentId, question, answer, subject);
        studentFlashcards.computeIfAbsent(studentId, k -> new ArrayList<>()).add(flashcard);
        return flashcard;
    }

    // Get mixed flashcards by subject
    public List<Flashcard> getFlashcards(String studentId, int limit) {
        List<Flashcard> all = studentFlashcards.getOrDefault(studentId, new ArrayList<>());

        // Group by subject and shuffle
        Map<String, List<Flashcard>> bySubject = new HashMap<>();
        for (Flashcard f : all) {
            bySubject.computeIfAbsent(f.getSubject(), s -> new ArrayList<>()).add(f);
        }

        List<Flashcard> mixed = new ArrayList<>();
        while (mixed.size() < limit && !bySubject.isEmpty()) {
            for (Iterator<Map.Entry<String, List<Flashcard>>> it = bySubject.entrySet().iterator(); it.hasNext();) {
                Map.Entry<String, List<Flashcard>> entry = it.next();
                List<Flashcard> list = entry.getValue();
                if (!list.isEmpty()) {
                    mixed.add(list.remove(0));
                } else {
                    it.remove();
                }
                if (mixed.size() >= limit) break;
            }
        }

        Collections.shuffle(mixed);
        return mixed;
    }
}
