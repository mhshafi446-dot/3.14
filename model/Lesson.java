package com.pi.model;

import jakarta.persistence.*;

@Entity
public class Lesson {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String youtubeUrl;
    private String notes;

    private Long subjectId;

    public Lesson() {}

    public Lesson(String title, String youtubeUrl, String notes, Long subjectId) {
        this.title = title;
        this.youtubeUrl = youtubeUrl;
        this.notes = notes;
        this.subjectId = subjectId;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getYoutubeUrl() { return youtubeUrl; }
    public String getNotes() { return notes; }
    public Long getSubjectId() { return subjectId; }

    public void setId(Long id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setYoutubeUrl(String youtubeUrl) { this.youtubeUrl = youtubeUrl; }
    public void setNotes(String notes) { this.notes = notes; }
    public void setSubjectId(Long subjectId) { this.subjectId = subjectId; }
}
