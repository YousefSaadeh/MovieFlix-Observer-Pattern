package movieflix;

import java.util.Collection;
import java.util.EnumSet;
import java.util.Objects;
import java.util.Set;

/** A MovieFlix user and an Observer of newly uploaded movies. */
public final class User implements MovieObserver {
    private final String id;
    private final String name;
    private EnumSet<Genre> favoriteGenres = EnumSet.noneOf(Genre.class);

    public User(String id, String name, Collection<Genre> favoriteGenres) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("User ID must not be blank.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("User name must not be blank.");
        }
        this.id = id.trim();
        this.name = name.trim();
        updateFavoriteGenres(favoriteGenres);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    /** Replace the user's preferences at any time. An empty collection clears them. */
    public synchronized void updateFavoriteGenres(Collection<Genre> genres) {
        Objects.requireNonNull(genres, "Favorite genres must not be null.");
        EnumSet<Genre> updated = EnumSet.noneOf(Genre.class);
        for (Genre genre : genres) {
            updated.add(Objects.requireNonNull(genre, "Favorite genre must not be null."));
        }
        favoriteGenres = updated;
    }

    public synchronized Set<Genre> getFavoriteGenres() {
        return Set.copyOf(favoriteGenres);
    }

    @Override
    public synchronized void onMovieUploaded(Movie movie) {
        Objects.requireNonNull(movie, "Movie must not be null.");
        if (favoriteGenres.contains(movie.genre())) {
            System.out.printf(
                "Notification for %s: New movie '%s' was uploaded in %s.%n",
                name,
                movie.name(),
                movie.genre().getDisplayName()
            );
        }
    }
}
