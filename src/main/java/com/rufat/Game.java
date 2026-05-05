package com.rufat;

public abstract class Game {
    protected String GameID;
    protected String Title;
    protected int YearOfPublication;
    protected double Price;

    public Game(String gameID, String title, int yearOfPublication, double price) {
        GameID = gameID;
        Title = title;
        YearOfPublication = yearOfPublication;
        Price = price;
    }

    public Game() {

    }

    public String getGameID() {
        return GameID;
    }

    public void setGameID(String gameID) {
        GameID = gameID;
    }

    public String getTitle() {
        return Title;
    }

    public void setTitle(String title) {
        Title = title;
    }

    public int getYearOfPublication() {
        return YearOfPublication;
    }

    public void setYearOfPublication(int yearOfPublication) {
        YearOfPublication = yearOfPublication;
    }

    public double getPrice() {
        return Price;
    }

    public void setPrice(double price) {
        Price = price;
    }
}
