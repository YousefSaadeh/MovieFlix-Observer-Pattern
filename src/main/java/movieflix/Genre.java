package movieflix;

/** Genres currently supported by MovieFlix. */
public enum Genre {
    THRILLER("Thriller"),
    HORROR("Horror"),
    COMEDY("Comedy");

    private final String displayName;

    Genre(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
