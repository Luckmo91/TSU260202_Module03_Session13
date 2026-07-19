package baitap2;

import java.time.LocalDate;

public class Movies {
    private String title;
    private String actor;
    private LocalDate releaseDate;
    private int id ;

    public Movies () {}
    public Movies(String title, String actor, LocalDate releaseDate) {
        this.title = title;
        this.actor = actor;
        this.releaseDate = releaseDate;
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getActor() {
        return actor;
    }

    public void setActor(String actor) {
        this.actor = actor;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public  void printMovies() {
        System.out.println("Title: " + this.getTitle());
        System.out.println("Actor: " + this.getActor());
        System.out.println("ReleaseDate: " + this.getReleaseDate());
        System.out.println("ID: " + this.getId());
    }
}
