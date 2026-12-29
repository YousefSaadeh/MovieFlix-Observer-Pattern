# MovieFlix - Observer Design Pattern

**Course:** Software Development and Documentation Lab  
**Lab:** Software Design Patterns  
**Student Name:** Yousef Saadeh  
**GitHub:** [@YousefSaadeh](https://github.com/YousefSaadeh)  
**Student ID:** Add your university ID before Moodle submission.

## Problem
MovieFlix supports Thriller, Horror, and Comedy. Each user can select one or more favorite genres and update preferences at any time. When a movie is uploaded, only users who currently follow its genre receive a notification with the movie name and genre.

## Design Pattern
The solution uses the **Observer Design Pattern**:
- `MoviePublisher` is the Subject. It manages subscribers and announces movie uploads.
- `MovieObserver` defines the notification contract.
- `User` is a Concrete Observer. It stores favorite genres and filters incoming movie events.
- `Movie` and `Genre` represent uploaded movies and their genres.

The publisher broadcasts an event without implementing user-specific filtering; each user checks their own current preferences.

## Requirements
1. Select one or more favorite genres.
2. Update or clear favorite genres at any time.
3. Subscribe to and unsubscribe from notifications.
4. Notify only users whose current favorites include the uploaded movie's genre.
5. Include movie name and genre in each notification.

## Project Structure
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
│   ├── MovieFlix-Class-Diagram.svg
│   ├── MovieFlix-Class-Diagram.puml
│   └── MovieFlix-Class-Diagram.dot
└── docs/
    ├── MovieFlix-Lab-Report.md
    ├── MovieFlix-Lab-Report.docx (included in the local submission ZIP)
    └── run-output.txt
```

## Run
Requirement: **JDK 17 or newer**. No external dependencies.
- Windows: run `run.bat`.
- macOS/Linux: run `chmod +x run.sh && ./run.sh`.

## UML
View the [class diagram (SVG)](uml/MovieFlix-Class-Diagram.svg). The editable PlantUML source is also included.

## Verification
The Java demo was compiled and executed. Its sample run confirms that Horror, Comedy, and Thriller uploads notify only users whose current favorite genres match each uploaded movie. Updated preferences are applied to later uploads.

## Moodle Submission
Submit this public repository URL through Moodle:
https://github.com/YousefSaadeh/MovieFlix-Observer-Pattern

**Before submitting:** add your actual university ID above. It was not available in the supplied information, so it has not been guessed.
