package org.example;

public class Juego {

    private int idGame;
    private String title;
    private String developer;
    private String publisher;
    private String europePAL;
    private String japan;
    private String northAmerica;

    public Juego() {
    }

    public Juego(int idGame, String title, String developer, String publisher, String europePAL, String japan, String northAmerica) {
        this.idGame = idGame;
        this.title = title;
        this.developer = developer;
        this.publisher = publisher;
        this.europePAL = europePAL;
        this.japan = japan;
        this.northAmerica = northAmerica;
    }

    public int getIdGame() {
        return idGame;
    }

    public void setIdGame(int idGame) {
        this.idGame = idGame;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDeveloper() {
        return developer;
    }

    public void setDeveloper(String developer) {
        this.developer = developer;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public String getEuropePAL() {
        return europePAL;
    }

    public void setEuropePAL(String europePAL) {
        this.europePAL = europePAL;
    }

    public String getJapan() {
        return japan;
    }

    public void setJapan(String japan) {
        this.japan = japan;
    }

    public String getNorthAmerica() {
        return northAmerica;
    }

    public void setNorthAmerica(String northAmerica) {
        this.northAmerica = northAmerica;
    }

    @Override
    public String toString() {
        return idGame + " - " + title + " | " + developer + " | " + publisher;
    }
}
