package movieflix;

import java.util.Objects;

/** A movie that can be uploaded to MovieFlix. */
public class Movie {
    private final String name;
    private final Genre genre;

    public Movie(String name, Genre genre) {
        this.name = Objects.requireNonNull(name, "name");
        this.genre = Objects.requireNonNull(genre, "genre");
    }

    public String getName() {
        return name;
    }

    public Genre getGenre() {
        return genre;
    }
}
