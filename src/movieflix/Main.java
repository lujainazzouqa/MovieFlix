package movieflix;

/** Demonstrates the MovieFlix notification system. */
public class Main {
    public static void main(String[] args) {
        MovieFlix movieFlix = new MovieFlix();

        User sara = new User("Sara", movieFlix);
        User omar = new User("Omar", movieFlix);
        User lina = new User("Lina", movieFlix);

        sara.addFavorite(Genre.THRILLER);
        sara.addFavorite(Genre.COMEDY);
        omar.addFavorite(Genre.HORROR);
        lina.addFavorite(Genre.COMEDY);

        movieFlix.uploadMovie(new Movie("Silent Witness", Genre.THRILLER));
        movieFlix.uploadMovie(new Movie("The Old House", Genre.HORROR));
        movieFlix.uploadMovie(new Movie("Family Trip", Genre.COMEDY));

        System.out.println();
        System.out.println("Sara removes Comedy, Omar adds Comedy");
        sara.removeFavorite(Genre.COMEDY);
        omar.addFavorite(Genre.COMEDY);

        movieFlix.uploadMovie(new Movie("Office Party", Genre.COMEDY));
    }
}
