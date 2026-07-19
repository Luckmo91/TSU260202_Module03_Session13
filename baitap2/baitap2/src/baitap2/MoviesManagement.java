package baitap2;

import database.Database;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Date;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MoviesManagement {
    public void addMovie(Scanner scanner) {
        Movies movies = new Movies();
        movies.setTitle(Validator.getString(scanner, "Enter title : "));
        movies.setActor(Validator.getString(scanner, "Enter actor : "));
        movies.setReleaseDate(Validator.getLocalDate(scanner, "Enter releaseDate (dd/mm/yyyy) : "));
        try (Connection connection = Database.getConnection()) {
            CallableStatement callableStatement = connection.prepareCall("{call add_movies(?,?,?)}");
            callableStatement.setString(1, movies.getTitle());
            callableStatement.setString(2, movies.getActor());
            callableStatement.setDate(3, Date.valueOf(movies.getReleaseDate()));
            boolean rs = callableStatement.executeUpdate() > 0;
            if (rs){
                System.out.println("Added movie successfully");
            }else {
                System.out.println("Added movie failed");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    public void listMovie() {
        List<Movies>  movies = new ArrayList<>();
        try (Connection connection = Database.getConnection()) {
            CallableStatement callableStatement = connection.prepareCall("{call get_all_movies()}");
            ResultSet resultSet = callableStatement.executeQuery();

            while (resultSet.next()) {
                Movies movie = new Movies();
                movie.setId(resultSet.getInt("id"));
                movie.setTitle(resultSet.getString("title"));
                movie.setActor(resultSet.getString("actor"));
                movie.setReleaseDate(resultSet.getDate("releaseDate").toLocalDate());
                movies.add(movie);
            }
        } catch (Exception e) {
            System.out.println("Lấy dữ liệu ko thành công");
        }
        if (movies.isEmpty()) {
            System.out.println("Danh sách phim trống !");
        }else {
            System.out.println("Danh sách phim");
            for (Movies movie : movies) {
                movie.printMovies();
            }
        }
    }
    public void editMovie(Scanner scanner) {
        int id = Validator.getInt(scanner, "Enter movie id want to be updated : ");
        Movies oldMovie  = findById(id);
        if (oldMovie == null) {
            System.out.println("Movie not found");
        }else {
            Movies movies   = new Movies();
            movies.setId(oldMovie.getId());
            movies.setTitle(Validator.getString(scanner, "Enter title : "));
            movies.setActor(Validator.getString(scanner, "Enter actor : "));
            movies.setReleaseDate(Validator.getLocalDate(scanner, "Enter date of release (dd/mm/yyyy) : "));
            try (Connection connection = Database.getConnection()) {
                CallableStatement callableStatement = connection.prepareCall("{call update_movies(?,?,?,?)}");
                callableStatement.setInt(1, movies.getId());
                callableStatement.setString(2, movies.getTitle());
                callableStatement.setString(3, movies.getActor());
                callableStatement.setDate(4, Date.valueOf(movies.getReleaseDate()));
                boolean rs = callableStatement.executeUpdate() > 0;
                if (rs) {
                    System.out.println("Movie has been updated");
                }else {
                    System.out.println("Movie has not been updated");
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void deleteMovie(Scanner scanner) {
        int movieId = Validator.getInt(scanner, "Enter movie id want to be deleted : ");
        Movies movies = findById(movieId);
        if (movies == null) {
            System.out.println("Movie not found");
        }else {
            try (Connection connection = Database.getConnection()) {
                CallableStatement callableStatement = connection.prepareCall("{call delete_movies(?)}");
                callableStatement.setInt(1, movieId);
                boolean rs = callableStatement.executeUpdate() > 0;
                if (rs){
                    System.out.println("Xóa thành công !");
                }else {
                    System.out.println("Không thể xóa !");
                }
            }catch (Exception e) {
                System.out.println("Xóa thất bại !");
            }
        }
    }
    public Movies findById(int movieId) {

        try (Connection connection = Database.getConnection()) {
            CallableStatement callableStatement = connection.prepareCall("{call find_movies_by_id(?)}");
            callableStatement.setInt(1, movieId);
            ResultSet resultSet = callableStatement.executeQuery();
            if (resultSet.next()) {
                Movies movies = new Movies();
                movies.setId(resultSet.getInt("id"));
                movies.setTitle(resultSet.getString("title"));
                movies.setReleaseDate(resultSet.getDate("releaseDate").toLocalDate());
                movies.setActor(resultSet.getString("actor"));
                return movies ;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    

}
