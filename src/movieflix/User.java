package movieflix;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

/** Concrete observer: a user who can change favorite genres at any time. */
public class User implements MovieObserver {
    private final String name;
    private final MovieSubject movieFlix;
    private final Set<Genre> favorites = EnumSet.noneOf(Genre.class);
    private final List<String> notifications = new ArrayList<>();

    public User(String name, MovieSubject movieFlix) {
        this.name = name;
        this.movieFlix = movieFlix;
    }

    public void addFavorite(Genre genre) {
        if (favorites.add(genre)) {
            movieFlix.subscribe(genre, this);
        }
    }

    public void removeFavorite(Genre genre) {
        if (favorites.remove(genre)) {
            movieFlix.unsubscribe(genre, this);
        }
    }

    /** Receives the notification, which contains the movie's name and genre. */
    @Override
    public void update(Movie movie) {
        String message = "New " + movie.getGenre() + " movie: " + movie.getName();
        notifications.add(message);
        System.out.println("  Notification to " + name + " -> " + message);
    }

    public Set<Genre> getFavorites() {
        return EnumSet.copyOf(favorites);
    }

    public List<String> getNotifications() {
        return new ArrayList<>(notifications);
    }
}
