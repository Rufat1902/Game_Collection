package com.rufat;

public class VideoGames extends Game {

    private String platform;
    private double playtimeDuration;
    private Genre genre;

    public VideoGames(String gameID, String title, int yearOfPublication,
                      double price, String platform, double playtimeDuration, Genre genre) {
        super(gameID, title, yearOfPublication, price);
        this.platform = platform;
        this.playtimeDuration = playtimeDuration;
        this.genre = genre;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public double getPlaytimeDuration() {
        return playtimeDuration;
    }

    public void setPlaytimeDuration(double playtimeDuration) {
        this.playtimeDuration = playtimeDuration;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    @Override
    public String toString() {
        return "VideoGames{" +
                "GameID='" + GameID + '\'' +
                ", Title='" + Title + '\'' +
                ", YearOfPublication=" + YearOfPublication + '\'' +
                ", Price=" + Price + '\'' +
                "platform='" + platform + '\'' +
                ", playtimeDuration=" + playtimeDuration + '\'' +
                ", genre=" + genre +
                '}';
    }
}
