package com.rufat;

public class BoardGames extends Game{



    private int NumberOfPlayers;
    private double GameDuration;

    public BoardGames(String gameID, String title, int yearOfPublication, double price, int numberOfPlayers, double gameDuration) {
        super(gameID, title, yearOfPublication, price);
        NumberOfPlayers = numberOfPlayers;
        GameDuration = gameDuration;


    }

    public BoardGames() {
        super();
    }

    public int getNumberOfPlayers() {
        return NumberOfPlayers;
    }

    public void setNumberOfPlayers(int numberOfPlayers) {
        NumberOfPlayers = numberOfPlayers;
    }

    public double getGameDuration() {
        return GameDuration;
    }

    public void setGameDuration(double gameDuration) {
        GameDuration = gameDuration;
    }
}
