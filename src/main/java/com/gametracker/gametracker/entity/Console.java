package com.gametracker.gametracker.entity;

import java.util.Set;
import java.util.HashSet;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Console {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private String manufacturer;

    @OneToMany(mappedBy = "console", cascade = CascadeType.REMOVE)
    private Set<Game> games = new HashSet<>();

    @ManyToMany(mappedBy = "ownedConsoles")
    private Set<Player> owners = new HashSet<>();

    @PreRemove
    private void removePlayerAssociations() {
        for (Player player : this.owners) {
            player.getOwnedConsoles().remove(this);
        }
    }

    public Console(String title, String manufacturer) {
        this.title = title;
        this.manufacturer = manufacturer;
    }

    public void addGame(Game game) {
        this.games.add(game);
        game.setConsole(this);
    }
}