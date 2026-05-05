package com.rufat;

import com.github.javafaker.Faker;
import com.rufat.VideoGames;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Collection {

    private List<Game> games = new ArrayList<>();
    private Faker faker = new Faker();
    private Random random = new Random();

    public void addGame(Game game) {

        for (Game g : games) {
            if (g.getGameID().equals(game.getGameID())) {
                System.out.println("This ID already exists");
                return;
            }
        }

        games.add(game);
        System.out.println("Game has been added");
    }

    public void searchById(String id) {

        for (Game g : games) {
            if (g.getGameID().equals(id)) {
                System.out.println("The game has been found: " + g.getTitle());
                return;
            }
        }

        System.out.println("The game is not found");
    }

    public void removeById(String id) {

        for (Game g : games) {

            if (g.getGameID().equals(id)) {
                games.remove(g);
                System.out.println("The game has been deleted");
                return;
            }

        }

        System.out.println("The game is not found");

    }

    public void updateGame(String id, Game newData) {

        for (Game g : games) {

            if (g.getGameID().equals(id)) {
                g.setTitle(newData.getTitle());
                g.setPrice(newData.getPrice());
                g.setYearOfPublication(newData.getYearOfPublication());
                System.out.println("The game has been updated");
                return;


            }

        }

        System.out.println("The game is not found");
    }

    public void searchByPrice(double price) {
        for (Game g : games) {

            if (g.getPrice() < price) {
                System.out.println("The game has been found: " + g.getTitle());
                return;
            }
        }
        System.out.println("The game is not found");
    }

    public void stats() {

        long videoGamesCount = games.stream()
                .filter(g -> g instanceof VideoGames)
                .count();

        long boardGamesCount = games.stream()
                .filter(g -> g instanceof BoardGames)
                .count();

        Game mostExpensive = games.stream()
                .max((g1, g2) -> Double.compare(g1.getPrice(), g2.getPrice()))
                .orElse(null);

        double averagePrice = games.stream()
                .mapToDouble(Game::getPrice)
                .average()
                .orElse(0);

        System.out.println("Video Games: " + videoGamesCount);
        System.out.println("Board Games: " + boardGamesCount);
        System.out.println("Most expensive: " + (mostExpensive != null ? mostExpensive : "none"));
        System.out.println("Average price: " + averagePrice);
    }
    
    public void randomGames(){
        for (int i = 0; i < 10; i++) {
            String VidId = "VID" + i;
            String randomTitle = faker.book().title();
            int randomYear = 2000 + random.nextInt(15);
            int randomPrice = 50 + random.nextInt(10);
            String randomPlatform = faker.options().option("STEAM", "BROWSER", "PC");
            double randomPlaytime = 10 + random.nextInt(2);
            Genre randomGenre = Genre.values()[random.nextInt(Genre.values().length)];
            games.add(new VideoGames(VidId, randomTitle, randomYear, randomPrice, randomPlatform, randomPlaytime, randomGenre));


        }

        System.out.println("10 games has been added");
    }

    public void printAllGames() {
//        games.forEach(System.out::println);
        for (Game game:games){
            System.out.println(game);
        }
    }
}
