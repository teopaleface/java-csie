package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;

public class MovieApp {
    private static final String URL = "jdbc:h2:mem:moviesdb;DB_CLOSE_DELAY=-1";
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    public static void main(String[] args) {
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD)) {
            MovieRepository repository = new MovieRepository(connection);

            repository.createTable();

            repository.insert(new Movie("Inception", "Christopher Nolan", 2010, 8.8));
            repository.insert(new Movie("The Matrix", "Wachowski Sisters", 1999, 8.7));
            repository.insert(new Movie("Interstellar", "Christopher Nolan", 2014, 8.6));

            printMovies("After insert", repository.findAll());

            Movie movie = repository.findById(2);
            System.out.println("Found by id 2: " + movie);

            repository.updateRating(3, 9.0);
            printMovies("After update", repository.findAll());

            repository.deleteById(1);
            printMovies("After delete", repository.findAll());
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    private static void printMovies(String message, List<Movie> movies) {
        System.out.println(message);

        for (Movie movie : movies) {
            System.out.println(movie);
        }
    }
}
