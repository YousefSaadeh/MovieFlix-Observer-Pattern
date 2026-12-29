package movieflix;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Subject in the Observer pattern; publishes movies to subscribed users. */
public final class MoviePublisher {
    private final Map<String, MovieObserver> observers = new LinkedHashMap<>();

    /** Subscribe a user. A user ID is registered only once. */
    public synchronized void subscribe(User user) {
        Objects.requireNonNull(user, "User must not be null.");
        observers.put(user.getId(), user);
    }

    /** Stop sending movie updates to the specified user. */
    public synchronized void unsubscribe(String userId) {
        if (userId != null) {
            observers.remove(userId);
        }
    }

    public synchronized int getSubscriberCount() {
        return observers.size();
    }

    /** Called when MovieFlix uploads a movie. */
    public void uploadMovie(Movie movie) {
        Objects.requireNonNull(movie, "Movie must not be null.");

        List<MovieObserver> currentObservers;
        synchronized (this) {
            currentObservers = List.copyOf(observers.values());
        }

        for (MovieObserver observer : currentObservers) {
            observer.onMovieUploaded(movie);
        }
    }
}
