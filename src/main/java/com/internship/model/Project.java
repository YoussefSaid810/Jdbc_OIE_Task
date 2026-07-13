package com.internship.model;

public class Project {
    private int projectId;
    private String projectName;
    private String status;

    public Project(int projectId, String projectName, String status) {
        this.projectId = projectId;
        this.projectName = projectName;
        this.status = status;
    }

    public int getProjectId() { return projectId; }
    public String getProjectName() { return projectName; }
    public String getStatus() { return status; }

    @Override
    public String toString() {
        return "Project{projectId=" + projectId + ", projectName='" + projectName + "', status='" + status + "'}";
    }
}
