package com.demo.model;

public class Movie {
    private final int id, duration;
    private final String title, genre, language, description, posterUrl;
    private final boolean active;
    public Movie(int id, String title, String genre, String language, int duration, String description, String posterUrl, boolean active) {
        this.id=id; this.title=title; this.genre=genre; this.language=language; this.duration=duration;
        this.description=description; this.posterUrl=posterUrl; this.active=active;
    }
    public int getId(){return id;} public String getTitle(){return title;} public String getGenre(){return genre;}
    public String getLanguage(){return language;} public int getDuration(){return duration;}
    public String getDescription(){return description;} public String getPosterUrl(){return posterUrl;}
    public boolean isActive(){return active;}
}
