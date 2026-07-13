package com.internship.model;

public class Mentor {
    private int mentorId;
    private String name;
    private String email;

    public Mentor(int mentorId, String name, String email) {
        this.mentorId = mentorId;
        this.name = name;
        this.email = email;
    }

    public int getMentorId() { return mentorId; }
    public String getName() { return name; }
    public String getEmail() { return email; }

    @Override
    public String toString() {
        return "Mentor{mentorId=" + mentorId + ", name='" + name + "', email='" + email + "'}";
    }
}
