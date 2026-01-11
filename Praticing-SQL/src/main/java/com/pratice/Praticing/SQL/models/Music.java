package com.pratice.Praticing.SQL.models;

import jakarta.persistence.*;

@Entity
@Table(name = "Musics")
public class Music {

    @ManyToOne
    @JoinColumn(name = "artist_id")
    private Artist artist;

    private String title;
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public Music(String title) {
        this.title = title;
    }

    public Music() {
    }

    public Artist getArtist() {
        return artist;
    }

    public void setArtist(Artist artist) {
        this.artist = artist;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return
                "Artist = " + artist.getName() +
                ", Title = '" + title;
    }
}
