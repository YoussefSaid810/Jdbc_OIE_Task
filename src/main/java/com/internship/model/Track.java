package com.internship.model;

public class Track {
    private int trackId;
    private String trackName;

    public Track(int trackId, String trackName) {
        this.trackId = trackId;
        this.trackName = trackName;
    }

    public int getTrackId() { return trackId; }
    public String getTrackName() { return trackName; }

    @Override
    public String toString() {
        return "Track{trackId=" + trackId + ", trackName='" + trackName + "'}";
    }
}
