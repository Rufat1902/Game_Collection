package com.rufat;

import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
       Collection gameCollestion = new Collection();
       Scanner sc = new Scanner(System.in);

       while (true){
           System.out.println("The Menu\n" +
                   "1 → add game\n" +
                   "2 → search by id\n" +
                   "3 → remove\n" +
                   "4 → update\n" +
                   "5 → search by price\n" +
                   "6 → stats\n" +
                   "7 → random Video Games\n" +
                   "0 → exit\n");
           int choice = sc.nextInt();
           switch (choice){
               case 1: {
                   System.out.println("1 - VideoGame, 2 - BoardGame");
                   int type = sc.nextInt();

                   System.out.println("Enter ID:");
                   String id = sc.next();

                   System.out.println("Enter title:");
                   String title = sc.next();

                   System.out.println("Enter year:");
                   int year = sc.nextInt();

                   System.out.println("Enter price:");
                   double price = sc.nextDouble();

                   if (type == 1) {

                       System.out.println("Enter platform:");
                       String platform = sc.next();

                       System.out.println("Enter playtime:");
                       double playtime = sc.nextDouble();

                       System.out.println("Enter genre (Action, RACE, BATTLEGROUND):");
                       Genre genre = Genre.valueOf(sc.next());

                       VideoGames vg = new VideoGames(id, title, year, price, platform, playtime, genre);

                       gameCollestion.addGame(vg);

                   } else {

                       System.out.println("Enter number of players:");
                       int players = sc.nextInt();

                       System.out.println("Enter duration:");
                       int duration = sc.nextInt();

                       BoardGames bg = new BoardGames(id, title, year, price, players, duration);

                       gameCollestion.addGame(bg);
                   }

                   break;
               }
               case 2:
               {
                   System.out.println("Enter ID:");
                   String id = sc.next();
                   gameCollestion.searchById(id);
                   break;
               }
               case 3:
               {
                   System.out.println("Enter ID:");
                   String id = sc.next();
                   gameCollestion.removeById(id);
                   break;
               }
               case 4:
               {
                   System.out.println("1 - VideoGame, 2 - BoardGame");
                   int type = sc.nextInt();
                   System.out.println("Enter ID:");
                   String id = sc.next();
                   System.out.println("Enter new title");
                   String title = sc.next();
                   System.out.println("Enter new price");
                   double price = sc.nextDouble();
                   System.out.println("Enter new year");
                   int year = sc.nextInt();



                   if (type == 1) {
                       System.out.println("Enter new platform");
                       String platform = sc.next();
                       System.out.println("Enter new playtime");
                       double playtime = sc.nextDouble();
                       System.out.println("Enter genre (Action, RACE, BATTLEGROUND):");
                       Genre genre = Genre.valueOf(sc.next());
                       VideoGames vg = new VideoGames(id, title, year, price, platform, playtime, genre);
                       gameCollestion.updateGame(id, vg);
                   }

                   else {
                       System.out.println("Enter new players");
                       int players = sc.nextInt();
                       System.out.println("Enter new duration");
                       int duration = sc.nextInt();
                       BoardGames bg = new BoardGames(id, title, year, price, players, duration);
                       gameCollestion.updateGame(id, bg);
                   }
                   break;
               }
               case 5:
                   System.out.println("Enter price");
                   double price = sc.nextDouble();
                   gameCollestion.searchByPrice(price);
                   break;
               case 6:

                   gameCollestion.stats();
                   break;
               case 7:
                   gameCollestion.randomGames();
                   gameCollestion.printAllGames();
                   break;
               case 0:
                   System.out.println("Exiting...");
                   return;

           }
       }


    }
}
