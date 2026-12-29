package movieflix;

/** Observer: anything that wants to be told about new movies. */
public interface MovieObserver {
    void update(Movie movie);
}
