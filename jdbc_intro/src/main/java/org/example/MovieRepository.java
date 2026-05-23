package org.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class MovieRepository {
    private final Connection connection;

    public MovieRepository(Connection connection) {
        this.connection = connection;
    }

    public void createTable() throws SQLException {
        String sql = """
                CREATE TABLE movies (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    title VARCHAR(100) NOT NULL,
                    director VARCHAR(100) NOT NULL,
                    release_year INT NOT NULL,
                    rating DOUBLE NOT NULL
                )
                """;

        try (Statement statement = connection.createStatement()) {
            statement.execute(sql);
        }
    }

    public void insert(Movie movie) throws SQLException {
        String sql = "INSERT INTO movies (title, director, release_year, rating) VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, movie.getTitle());
            ps.setString(2, movie.getDirector());
            ps.setInt(3, movie.getReleaseYear());
            ps.setDouble(4, movie.getRating());
            ps.executeUpdate();
        }
    }

    public List<Movie> findAll() throws SQLException {
        String sql = "SELECT id, title, director, release_year, rating FROM movies ORDER BY id";
        List<Movie> movies = new ArrayList<>();

        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Movie movie = new Movie(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("director"),
                        rs.getInt("release_year"),
                        rs.getDouble("rating")
                );
                movies.add(movie);
            }
        }

        return movies;
    }

    public Movie findById(int id) throws SQLException {
        String sql = "SELECT id, title, director, release_year, rating FROM movies WHERE id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Movie(
                            rs.getInt("id"),
                            rs.getString("title"),
                            rs.getString("director"),
                            rs.getInt("release_year"),
                            rs.getDouble("rating")
                    );
                }
            }
        }

        return null;
    }

    public void updateRating(int id, double rating) throws SQLException {
        String sql = "UPDATE movies SET rating = ? WHERE id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setDouble(1, rating);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }

    public void deleteById(int id) throws SQLException {
        String sql = "DELETE FROM movies WHERE id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
