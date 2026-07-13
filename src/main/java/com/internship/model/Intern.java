package com.internship.model;

import java.time.LocalDate;

public class Intern {
    private int internId;
    private String name;
    private String email;
    private LocalDate startDate;
    private int trackId;
    private Integer mentorId;

    public Intern(int internId, String name, String email, LocalDate startDate, int trackId, Integer mentorId) {
        this.internId = internId;
        this.name = name;
        this.email = email;
        this.startDate = startDate;
        this.trackId = trackId;
        this.mentorId = mentorId;
    }

    public int getInternId() { return internId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public LocalDate getStartDate() { return startDate; }
    public int getTrackId() { return trackId; }
    public Integer getMentorId() { return mentorId; }

    @Override
    public String toString() {
        return "Intern{id=" + internId + ", name='" + name + "', email='" + email +
                "', startDate=" + startDate + ", trackId=" + trackId +
                ", mentorId=" + (mentorId == null ? "NULL" : mentorId) + "}";
    }
}
