package sait.mms.manager;

import sait.mms.problemdomain.Movie;
import java.util.*;
import java.io.*;
import java.nio.file.*;

public class MovieManager {
    private ArrayList<Movie> movies;
    private Scanner scanner;
    private final String filePath = "res/movies.txt";

    public MovieManager(Scanner scanner) {
        this.scanner = scanner;
        movies = new ArrayList<>();
        loadMovieList();
    }

    public void loadMovieList() {
        movies.clear();
        Path path = Paths.get(filePath);
        if (!Files.exists(path)) {
            try {
                File parent = path.toFile().getParentFile();
                if (parent != null && !parent.exists()) parent.mkdirs();
                Files.createFile(path);
            } catch (IOException e) {}
        }

        try {
            List<String> lines = Files.readAllLines(path);
            for (String line : lines) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    int dur = Integer.parseInt(parts[0].trim());
                    String t = parts[1].trim();
                    int y = Integer.parseInt(parts[2].trim());
                    movies.add(new Movie(dur, t, y));
                }
            }
        } catch (IOException e) {}
    }

    public void displayMenu() {
        while (true) {
            System.out.println("\nMovie Management System");
            System.out.println("1 Add New Movie and Save");
            System.out.println("2 Generate List of Movies Released in a Year");
            System.out.println("3 Generate List of Random Movies");
            System.out.println("4 Exit");
            System.out.print("Enter an option: ");

            int option;
            try {
                option = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid option!");
                continue;
            }

            switch (option) {
                case 1: addMovie(); break;
                case 2: generateMovieListInYear(); break;
                case 3: generateRandomMovieList(); break;
                case 4: saveMovieListToFile(); return;
                default: System.out.println("Invalid option!");
            }
        }
    }

    public void addMovie() {
        try {
            System.out.print("Enter duration: ");
            int dur = Integer.parseInt(scanner.nextLine());
            System.out.print("Enter movie title: ");
            String t = scanner.nextLine();
            System.out.print("Enter year: ");
            int y = Integer.parseInt(scanner.nextLine());

            if (dur <= 0 || y <= 0 || t.isEmpty()) {
                System.out.println("Invalid input.");
                return;
            }

            movies.add(new Movie(dur, t, y));
            saveMovieListToFile();
            System.out.println("Added movie to the data file.");
        } catch (Exception e) {
            System.out.println("Invalid input.");
        }
    }

    public void generateMovieListInYear() {
        System.out.print("Enter year: ");
        int y = Integer.parseInt(scanner.nextLine());
        int total = 0;

        System.out.println("\nDuration\tYear\tTitle");
        for (Movie m : movies) {
            if (m.getYear() == y) {
                System.out.println(m.getDuration() + "\t\t" + m.getYear() + "\t" + m.getTitle());
                total += m.getDuration();
            }
        }
        System.out.println("Total duration: " + total + " minutes");
    }

    public void generateRandomMovieList() {
        System.out.print("Enter number of movies: ");
        int n = Integer.parseInt(scanner.nextLine());

        if (movies.isEmpty() || n <= 0) return;

        List<Movie> copy = new ArrayList<>(movies);
        Collections.shuffle(copy);

        int total = 0;
        System.out.println("\nDuration\tYear\tTitle");
        for (int i = 0; i < Math.min(n, copy.size()); i++) {
            Movie m = copy.get(i);
            System.out.println(m.getDuration() + "\t\t" + m.getYear() + "\t" + m.getTitle());
            total += m.getDuration();
        }
        System.out.println("Total duration: " + total + " minutes");
    }

    public void saveMovieListToFile() {
        Path path = Paths.get(filePath);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path.toFile()))) {
            for (Movie m : movies) {
                writer.write(m.toString());
                writer.newLine();
            }
        } catch (IOException e) {}
    }
}