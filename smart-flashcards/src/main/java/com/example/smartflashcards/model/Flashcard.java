package com.example.smartflashcards.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Flashcard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String studentId;
    private String subject;
    private String question;
    private String answer;

    // ✅ Default constructor (required by JPA)
    public Flashcard() {
    }

    // ✅ Parameterized constructor with all four fields
    public Flashcard(String studentId, String subject, String question, String answer) {
        this.studentId = studentId;
        this.subject = subject;
        this.question = question;
        this.answer = answer;
    }

    // ✅ Getters and Setters
    public Long getId() {
        return id;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getSubject() {
        return subject;
    }

    public String getQuestion() {
        return question;
    }

    public String getAnswer() {
        return answer;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }
}
