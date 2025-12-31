package com.gametracker.gametracker.entity;

import java.util.Set;
import java.util.HashSet;
import jakarta.persistence.*;

@Entity
public class Console {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private String manufacturer;

    @OneToMany(mappedBy = "console")
    private Set<Game> games = new HashSet<>();

    @ManyToMany(mappedBy = "ownedConsoles")
    private Set<Player> owners = new HashSet<>();

    public Console(){}

    public Console(String title, String manufacturer) {
        this.title = title;
        this.manufacturer = manufacturer;
    }

    // ------ Getters and setters ------

    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}

    public String getTitle() {return title;}
    public void setTitle(String title) {this.title = title;}

    public String getManufacturer() {return manufacturer;}
    public void setManufacturer(String manufacturer) {this.manufacturer = manufacturer;}

    public Set<Game> getGames() {return games;}
    public void setGames(Set<Game> games) {this.games = games;}

    public void addGame(Game game) {
        this.games.add(game);
        game.setConsole(this);
    }
}