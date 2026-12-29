package movieflix;

import java.util.Set;

/** Small executable demonstration of the MovieFlix notification system. */
public final class MovieFlixDemo {
    private MovieFlixDemo() {
    }

    public static void main(String[] args) {
        MoviePublisher movieFlix = new MoviePublisher();

        User ali = new User("U001", "Ali", Set.of(Genre.HORROR, Genre.THRILLER));
        User sara = new User("U002", "Sara", Set.of(Genre.COMEDY));
        User omar = new User("U003", "Omar", Set.of(Genre.HORROR));

        movieFlix.subscribe(ali);
        movieFlix.subscribe(sara);
        movieFlix.subscribe(omar);

        System.out.println("--- Upload 1: Horror ---");
        movieFlix.uploadMovie(new Movie("The Silent House", Genre.HORROR));

        // Users can change their favorite genres at any time.
        sara.updateFavoriteGenres(Set.of(Genre.THRILLER, Genre.COMEDY));
        omar.updateFavoriteGenres(Set.of(Genre.COMEDY));

        System.out.println("\n--- Upload 2: Comedy ---");
        movieFlix.uploadMovie(new Movie("Laugh Out Loud", Genre.COMEDY));

        System.out.println("\n--- Upload 3: Thriller ---");
        movieFlix.uploadMovie(new Movie("Chasing Shadows", Genre.THRILLER));

        // A user can also unsubscribe from future notifications.
        movieFlix.unsubscribe("U003");
        System.out.printf("\nActive subscribers: %d%n", movieFlix.getSubscriberCount());
    }
}
