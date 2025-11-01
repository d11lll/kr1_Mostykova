package com.example.model;

public class Series {
    private int id;
    private String title;
    private String genre;
    private int seasons;
    private int episodes;
    private int year;
    private double rating;

    public Series() {}

    public Series(int id, String title, String genre, int seasons, int episodes, int year, double rating) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.seasons = seasons;
        this.episodes = episodes;
        this.year = year;
        this.rating = rating;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }
    public int getSeasons() { return seasons; }
    public void setSeasons(int seasons) { this.seasons = seasons; }
    public int getEpisodes() { return episodes; }
    public void setEpisodes(int episodes) { this.episodes = episodes; }
    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }
    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }
}