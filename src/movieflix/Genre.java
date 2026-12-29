package movieflix;

/** The movie genres currently offered by MovieFlix. */
public enum Genre {
    THRILLER("Thriller"),
    HORROR("Horror"),
    COMEDY("Comedy");

    private final String label;

    Genre(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}
