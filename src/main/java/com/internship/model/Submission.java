package com.internship.model;

import java.time.LocalDateTime;

public class Submission {
    private int submissionId;
    private int internId;
    private int projectId;
    private LocalDateTime submittedAt;
    private Integer score;

    public Submission(int submissionId, int internId, int projectId, LocalDateTime submittedAt, Integer score) {
        this.submissionId = submissionId;
        this.internId = internId;
        this.projectId = projectId;
        this.submittedAt = submittedAt;
        this.score = score;
    }

    public int getSubmissionId() { return submissionId; }
    public int getInternId() { return internId; }
    public int getProjectId() { return projectId; }
    public LocalDateTime getSubmittedAt() { return submittedAt; }
    public Integer getScore() { return score; }

    @Override
    public String toString() {
        return "Submission{submissionId=" + submissionId + ", internId=" + internId +
                ", projectId=" + projectId + ", submittedAt=" + submittedAt +
                ", score=" + (score == null ? "NULL" : score) + "}";
    }
}
