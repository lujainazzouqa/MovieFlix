package movieflix;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Concrete subject: stores the movies and the subscribers of each genre. */
public class MovieFlix implements MovieSubject {
    private final List<Movie> movies = new ArrayList<>();
    private final Map<Genre, Set<MovieObserver>> observers = new EnumMap<>(Genre.class);

    public MovieFlix() {
        for (Genre genre : Genre.values()) {
            observers.put(genre, new LinkedHashSet<>());
        }
    }

    @Override
    public void subscribe(Genre genre, MovieObserver observer) {
        observers.get(genre).add(observer);
    }

    @Override
    public void unsubscribe(Genre genre, MovieObserver observer) {
        observers.get(genre).remove(observer);
    }

    /** Notifies only the observers subscribed to the genre of the movie. */
    @Override
    public void notifyObservers(Movie movie) {
        // Loop over a copy so an observer may change its favorites while being notified.
        for (MovieObserver observer : new ArrayList<>(observers.get(movie.getGenre()))) {
            observer.update(movie);
        }
    }

    public void uploadMovie(Movie movie) {
        movies.add(movie);
        System.out.println("Uploaded: " + movie.getName() + " (" + movie.getGenre() + ")");
        notifyObservers(movie);
    }

    public List<Movie> getMovies() {
        return new ArrayList<>(movies);
    }
}
