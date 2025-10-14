import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AnimeLibrary animeLibrary = new AnimeLibrary();
        Scanner scanner = new Scanner(System.in);
        animeLibrary.loadAnimeFromFile("anime_data.txt");
        animeLibrary.loadUserAnimeFromFile("anime_data_user.txt");

        while (true) {
            System.out.println("=== Anime Watchlist ===");
            System.out.println("1. Watchlist");
            System.out.println("2. Add anime");
            System.out.println("3. Remove anime");
            System.out.println("4. Search by genre");
            System.out.println("5. Recommend similar anime!");
            System.out.println("6. Exit");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    animeLibrary.viewUserAnime();
                    break;
                case "2":
                    animeLibrary.addAnime();
                    break;
                case "3":
                    animeLibrary.removeAnime();
                     break;
                case "4":
                     animeLibrary.searchByGenre();
                     break;
                case "5":
                     animeLibrary.recommendSimilar();
                     break;
                case "6":
                    animeLibrary.saveAnimeToFile("anime_data_user.txt");
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice\n");
                    return;
            }
        }
    }
}
