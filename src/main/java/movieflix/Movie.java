package movieflix;

import java.util.Objects;

/** Immutable movie information used in notifications. */
public record Movie(String name, Genre genre) {
    public Movie {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Movie name must not be blank.");
        }
        Objects.requireNonNull(genre, "Movie genre must not be null.");
        name = name.trim();
    }
}
