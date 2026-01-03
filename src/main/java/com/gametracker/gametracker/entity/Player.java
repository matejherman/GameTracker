package com.gametracker.gametracker.entity;

import java.util.Set;
import java.util.HashSet;

import jakarta.persistence.*;


@Entity
public class Player {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @OneToMany(mappedBy = "player")
    private Set<Game> games = new HashSet<>();

    @ManyToMany
    @JoinTable(
            name = "player_console",
            joinColumns = @JoinColumn(name = "player_id"),
            inverseJoinColumns = @JoinColumn(name = "console_id")
    )
    private Set<Console> ownedConsoles = new HashSet<>();

    public Player(){}
    public Player(String nickname) {
        this.username = nickname;
    }

    // ------ Getters and setters ------

    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}

    public String getUsername() {return username;}
    public void setUsername(String nickname) {this.username = nickname;}

    public Set<Game> getGames() {return games;}
    public void setGames(Set<Game> games) {this.games = games;}

    public Set<Console> getOwnedConsoles() {return ownedConsoles;}
    public void setOwnedConsoles(Set<Console> consoles) {this.ownedConsoles = consoles;}

    public void addGame(Game game) {this.games.add(game);}

}
