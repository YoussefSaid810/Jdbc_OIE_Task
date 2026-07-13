package com.internship.model;

public class InternProject {
    private int internId;
    private int projectId;

    public InternProject(int internId, int projectId) {
        this.internId = internId;
        this.projectId = projectId;
    }

    public int getInternId() { return internId; }
    public int getProjectId() { return projectId; }

    @Override
    public String toString() {
        return "InternProject{internId=" + internId + ", projectId=" + projectId + "}";
    }
}
