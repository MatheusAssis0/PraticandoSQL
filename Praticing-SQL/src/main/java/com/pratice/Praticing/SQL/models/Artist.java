package com.pratice.Praticing.SQL.models;

import jakarta.persistence.*;

import javax.annotation.processing.Generated;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Artists")
public class Artist {

    @OneToMany(mappedBy = "artist", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Music> musics = new ArrayList<>();

@Column(unique = true)
    private String name;
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
@Enumerated(EnumType.STRING)
    private ArtistType artistType;

    public Artist(String name, ArtistType artistType) {
        this.name = name;
        this.artistType = artistType;
    }

    public Artist() {
    }

    public List<Music> getMusics() {
        return musics;
    }

    public void setMusics(List<Music> musics) {
        this.musics = musics;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ArtistType getArtistType() {
        return artistType;
    }

    public void setArtistType(ArtistType artistType) {
        this.artistType = artistType;
    }

    @Override
    public String toString() {
        return
                "Artist = '" + name + '\'' +
                        "Musics=" + musics +
                        ", Artist Type=" + artistType +
                        '}';
    }
}
