# MovieFlix - Observer Design Pattern

**Course:** Software Development and Documentation Lab  
**Lab:** Software Design Patterns  
**Student Name:** Yousef Saadeh  
**GitHub:** [@YousefSaadeh](https://github.com/YousefSaadeh)  
**Student ID:** Add your university ID before Moodle submission.

## 1. Problem

MovieFlix supports Thriller, Horror, and Comedy. Each user can choose one or more favorite genres and update those preferences at any time. When a movie is uploaded, only users who currently follow its genre receive a notification containing the movie name and genre.

## 2. Design Pattern

The solution uses the **Observer Design Pattern**.

- `MoviePublisher` is the Subject. It manages subscribers and notifies them when a movie is uploaded.
- `MovieObserver` defines the observer notification contract.
- `User` is a Concrete Observer. It stores each user's favorite genres and filters incoming movie events.
- `Movie` and `Genre` represent a movie and its genre.

The publisher broadcasts the event without knowing each user's preferences. Each user decides whether the movie matches their current preferences.

## 3. Requirements Covered

1. Users can select favorite genres when created.
2. Users can update or clear their favorite genres at any time.
3. Users can subscribe to and unsubscribe from MovieFlix notifications.
4. A movie upload notifies only users whose current favorites include that movie's genre.
5. Every notification includes the movie name and genre.

## 4. Project Structure

```text
MovieFlix-Observer-Pattern/
├── README.md
├── .gitignore
├── run.bat
├── run.sh
├── src/main/java/movieflix/
│   ├── Genre.java
│   ├── Movie.java
│   ├── MovieObserver.java
│   ├── MoviePublisher.java
│   ├── User.java
│   └── MovieFlixDemo.java
├── uml/
│   ├── MovieFlix-Class-Diagram.png
│   ├── MovieFlix-Class-Diagram.svg
│   ├── MovieFlix-Class-Diagram.puml
│   └── MovieFlix-Class-Diagram.dot
└── docs/
    └── MovieFlix-Lab-Report.docx
```

## 5. How to Run

**Requirement:** JDK 17 or newer.

Windows: run `run.bat`.  
macOS/Linux: run `chmod +x run.sh && ./run.sh`.

No external libraries are required.

## 6. UML Diagram

See [`uml/MovieFlix-Class-Diagram.png`](uml/MovieFlix-Class-Diagram.png). Editable PlantUML source is provided in the same folder.

## 7. Verification

The Java demo was compiled and executed. Its sample run confirms that Horror, Comedy, and Thriller uploads notify only the users subscribed to the corresponding genres, and that updated preferences apply to later uploads.

## 8. Moodle Submission

Submit this public repository URL through Moodle before the deadline:

https://github.com/YousefSaadeh/MovieFlix-Observer-Pattern

**Before submitting:** add your actual university ID above. It was not present in the available information, so it has intentionally not been guessed.
