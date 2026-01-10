package com.gametracker.gametracker.entity;

import java.util.Set;
import java.util.HashSet;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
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

    public void addGame(Game game) {this.games.add(game);}

}
