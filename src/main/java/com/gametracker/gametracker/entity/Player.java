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

    @OneToMany(mappedBy = "player", cascade = CascadeType.REMOVE)
    private Set<Game> games = new HashSet<>();

    @ManyToMany // Console can be owned by more players, one player can own more consoles
    @JoinTable(
            name = "player_console", // Table will contain two IDs (player, console)
            joinColumns = @JoinColumn(name = "player_id"), // Creates column with player_id to serve as key to player
            inverseJoinColumns = @JoinColumn(name = "console_id") // Creates column with console_id to serve as key on console
    )
    private Set<Console> ownedConsoles = new HashSet<>();

    @PreRemove
    private void removeConsoleAssociations() {
        for (Console console : this.ownedConsoles) {
            console.getOwners().remove(this);
        }
        this.ownedConsoles.clear();
    }

    public void addGame(Game game) {this.games.add(game);}

}
