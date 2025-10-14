import java.util.ArrayList;
import java.util.Scanner;
import java.util.*;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class AnimeLibrary {
    private final ArrayList<Anime> animeList = new ArrayList<>();
    private final ArrayList<Anime> preLoadedAnimeList = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);

    public void addAnime() {
        System.out.println("Enter Anime Name: ");
        String name = scanner.nextLine();

        System.out.println("Enter Anime Genre: ");
        String genre = scanner.nextLine();

        System.out.println("What's this anime's status?");
        System.out.println("1. Completed");
        System.out.println("2. Watchlist");
        System.out.println("3. Watching!");
        int choice = scanner.nextInt();
        scanner.nextLine();

        String status;
        switch (choice) {
            case 1:
                status = "Completed";
                break;
            case 2:
                status = "Watchlist";
                break;
            case 3:
                status = "Watching!";
                break;
            default:
                status = "Unknown";
                System.out.println("Please enter a valid choice.");
        }
        String input;
        String notes = "";
        Double rating = null;
        if (status.contains("Completed")) {
            System.out.println("Rate it (1-10⭐️)");
            input = scanner.nextLine();
            if (!input.isEmpty()) {
                try {
                    rating = Double.parseDouble(input);
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid rating");
                    input = scanner.nextLine();
                }
            }
            System.out.println("Notes: (Optional)");
            notes = scanner.nextLine();
        }
        Anime anime = new Anime(name, genre, rating, status, notes);
        animeList.add(anime);
        saveAnimeToFile("anime_data_user.txt");
        System.out.println("✅ Anime added successfully!\n");
    }

    public void viewUserAnime() {
        if (animeList.isEmpty()) {
            System.out.println("Anime list is empty");
            return;
        }
        System.out.println("Anime Watchlist");
        for ( int i = 0; i < animeList.size(); i++) {
            System.out.println(i + 1 + ". " + animeList.get(i));
        }
        System.out.println();
    }

    public void removeAnime() {
        viewUserAnime();
        if (animeList.isEmpty()) {
            System.out.println("Anime list is empty");
            return;
        }
        System.out.println("Which anime would you like to remove?");
        try {
            int animeNumber = Integer.parseInt(scanner.nextLine());
            animeList.remove(animeNumber-1);
            System.out.println("Anime removed.\n");
        } catch (Exception e) {
            System.out.println("Invalid task number!\n");
        }
    }

    public void searchByGenre() {
        System.out.println("Enter Genre: ");
        String genreInput = scanner.nextLine();

        boolean found = false;
        for (Anime anime : animeList) {
            if (anime.getGenre().equals(genreInput)) {
                System.out.println(anime);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No anime found for " + genreInput + "\n");
        }
    }

    public void recommendSimilar() {
        if (preLoadedAnimeList.isEmpty()) {
            System.out.println("⚠️ Anime database is empty\n");
            return;
        }
        if (animeList.isEmpty()) {
            System.out.println("Anime list is empty. Add in some first!\n");
            return;
        }
        System.out.println("Enter anime name you enjoyed watching: ");
        String nameInput = scanner.nextLine();

        Anime target= null;
        for (Anime anime : animeList) {
            if (anime.getName().equalsIgnoreCase(nameInput)) {
                target = anime;
                break;
            }
        }
        if (target == null) {
            System.out.println("Couldn't find anything to match. Sorry! 😓\n");
        }
        String targetGenre = target.getGenre();
        System.out.println("🎯 Recommendations based on your interest in " + target.getName() + " (" + targetGenre + "):");

        boolean found = false;
        for (Anime anime : preLoadedAnimeList) {
            if (anime.getGenre().equalsIgnoreCase(targetGenre)) {
                boolean alreadyInUserList = animeList.stream().anyMatch(u -> u.getName().equalsIgnoreCase(anime.getName()));
                if (!alreadyInUserList) {
                    System.out.println("- " + anime.getName() +
                            (anime.getRating() != null ? " (⭐ " + anime.getRating() + ")" : ""));
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("No recommendations found for this genre.\n");
        } else {
            System.out.println();
        }
    }

    public void loadAnimeFromFile(String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",", 5);
                if (parts.length >= 4) {
                    String name = parts[0].trim();
                    String genre = parts[1].trim();

                    Double rating = null;
                    try {
                        rating = Double.parseDouble(parts[2].trim());
                    } catch (NumberFormatException e) {
                    }

                    String status = parts[3].trim();
                    String notes = parts.length == 5 ? parts[4].trim() : "";

                    preLoadedAnimeList.add(new Anime(name, genre, rating, status, notes));
                }
            }
            System.out.println("Anime data loaded from file!\n");
        } catch (IOException e) {
            System.out.println("Could not load file: " + e.getMessage());
        }
    }
    public void loadUserAnimeFromFile(String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",", 5);
                if (parts.length >= 4) {
                    String name = parts[0].trim();
                    String genre = parts[1].trim();

                    Double rating = null;
                    try {
                        rating = Double.parseDouble(parts[2].trim());
                    } catch (NumberFormatException e) {}

                    String status = parts[3].trim();
                    String notes = parts.length == 5 ? parts[4].trim() : "";

                    animeList.add(new Anime(name, genre, rating, status, notes));
                }
            }
            System.out.println("✅ User anime loaded successfully!\n");
        } catch (IOException e) {
            System.out.println("⚠️ Could not load user file: " + e.getMessage());
        }
    }

    public void saveAnimeToFile(String filename) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (Anime anime : animeList) {
                String line = anime.getName() + "," +
                        anime.getGenre() + "," +
                        (anime.getRating() == null ? "" : anime.getRating()) + "," +
                        anime.getStatus() + "," +
                        (anime.getNotes() == null ? "" : anime.getNotes());
                writer.write(line);
                writer.newLine();
            }
            System.out.println("Anime list saved successfully!\n");
        } catch (IOException e) {
            System.out.println("Error saving to file: " + e.getMessage());
        }
    }
}



