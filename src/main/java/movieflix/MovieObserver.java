package movieflix;

/** Observer notified whenever a new movie is uploaded. */
public interface MovieObserver {
    void onMovieUploaded(Movie movie);
}
