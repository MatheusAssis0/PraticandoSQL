package com.pratice.Praticing.SQL.main;

import com.pratice.Praticing.SQL.models.Artist;
import com.pratice.Praticing.SQL.models.ArtistType;
import com.pratice.Praticing.SQL.models.Music;
import com.pratice.Praticing.SQL.repository.ArtistRepository;

import java.util.Optional;
import java.util.Scanner;

public class Main {

    private final ArtistRepository repository;
    private int option = -1;
    private Scanner scanner = new Scanner(System.in);

    public Main(ArtistRepository repository) {
        this.repository = repository;
    }

    public void MenuDisplay()
    {
        while (option != 0) {
            System.out.println("""
                    1- Register Artist
                    2- Register Music
                    3- Search musics by artist
                    
                    0- Leave
                    """);

            option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1:
                    registerArtist();
                    break;
                case 2:
                    registerMusic();
                    break;
                case 3:
                    searchMusicByArtist();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida");
                    break;
            }
        }
    }

    private void registerArtist() {
        System.out.println("Type the name of the Artist");
        var name = scanner.nextLine();
        System.out.println("Inform the type of the Artist: Solo, Duo or Band");
        var type = scanner.nextLine();
        ArtistType artistType = ArtistType.valueOf(type.toUpperCase());
        Artist artist = new Artist(name, artistType);
        repository.save(artist);
    }

    private void registerMusic() {
        System.out.println("Type the name of the artist");
        var name = scanner.nextLine();
        Optional<Artist> artist = repository.findByNameContainingIgnoreCase(name);
        if (artist.isPresent())
        {
            System.out.println("Type the name of the music");
            var title = scanner.nextLine();
            Music music = new Music(title);
            music.setArtist(artist.get());
            artist.get().getMusics().add(music);
            repository.save(artist.get());
        }
        else
        {
            System.out.println("Artist not found");
        }
    }

    private void searchMusicByArtist() {
        System.out.println("Type the name of the artist");
        var name = scanner.nextLine();
        Optional<Artist> artist = repository.findByNameContainingIgnoreCase(name);
        if (artist.isPresent())
        {
            artist.get().getMusics().forEach(System.out::println);
        }
        else {
            System.out.println("Artist not found");
        }
    }
}
