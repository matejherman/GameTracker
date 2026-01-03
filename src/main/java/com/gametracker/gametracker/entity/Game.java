package com.gametracker.gametracker.entity;

import java.util.Set;
import java.util.HashSet;

import jakarta.persistence.*;

@Entity
public class Game {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private int releaseYear;

    private GameStatus gameStatus;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "console_id", nullable = false)
    private Console console;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "player_id", nullable = false)
    private Player player;

    public Game() {}

    public Game(String title, int releaseYear, GameStatus gameStatus, Console console, Player player) {
        this.title = title;
        this.releaseYear = releaseYear;
        this.gameStatus = gameStatus;
        this.console = console;
        this.player = player;
    }

    // ------ Getters and setters ------

    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}

    public String getTitle() {return title;}
    public void setTitle(String title) {this.title = title;}

    public int getReleaseYear() {return releaseYear;}
    public void setReleaseYear(int releaseYear) {this.releaseYear = releaseYear;}

    public Console getConsole() {return console;}
    public void setConsole(Console console) {this.console = console;}

    public Player getPlayer() {return player;}
    public void setPlayer(Player player) {this.player = player;}

    public GameStatus getGameStatus() {return gameStatus;}
    public void setGameStatus(GameStatus gameStatus) {this.gameStatus = gameStatus;}

}