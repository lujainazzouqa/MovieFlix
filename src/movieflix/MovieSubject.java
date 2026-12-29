package movieflix;

/** Subject: keeps track of observers for each genre and notifies them. */
public interface MovieSubject {
    void subscribe(Genre genre, MovieObserver observer);

    void unsubscribe(Genre genre, MovieObserver observer);

    void notifyObservers(Movie movie);
}
