package com.example.university_system.dto;

import java.util.List;

public class CourseResponseDto {
    private Long id;
    private String title;
    private Integer credits;
    private List<LessonDto> lessons;

    public static class LessonDto {
        private String topic;
        private Integer duration;

        public LessonDto() {}

        public LessonDto(String topic, Integer duration) {
            this.topic = topic;
            this.duration = duration;
        }

        // Getters and Setters
        public String getTopic() {
            return topic;
        }

        public void setTopic(String topic) {
            this.topic = topic;
        }

        public Integer getDuration() {
            return duration;
        }

        public void setDuration(Integer duration) {
            this.duration = duration;
        }
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getCredits() {
        return credits;
    }

    public void setCredits(Integer credits) {
        this.credits = credits;
    }

    public List<LessonDto> getLessons() {
        return lessons;
    }

    public void setLessons(List<LessonDto> lessons) {
        this.lessons = lessons;
    }
}