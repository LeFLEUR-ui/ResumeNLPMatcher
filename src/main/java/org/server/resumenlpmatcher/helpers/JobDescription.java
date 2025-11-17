package org.server.resumenlpmatcher.helpers;

public class JobDescription {
    private String title;
    private String description;

    public JobDescription(String title, String description) {
        this.title = title;
        this.description = description;
    }

    public String getTitle() { return title; }
    public String getDescription() { return description; }
}
