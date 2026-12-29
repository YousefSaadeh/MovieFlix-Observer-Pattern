# MovieFlix — Software Design Patterns Lab

**Student:** Yousef Saadeh  
**Student ID:** Add university ID before Moodle submission  
**Course:** Software Development and Documentation Lab

## 1. Design Pattern
The **Observer Design Pattern** is used. MoviePublisher is the Subject, MovieObserver is the Observer interface, and User is the Concrete Observer.

## 2. Design
MoviePublisher stores subscribed observers. When a movie is uploaded, it notifies each observer. Each User compares the uploaded movie genre with the current favoriteGenres set and displays a notification only when the genre matches.

This design separates event publishing from user-specific filtering and allows preferences to change without changing the publisher.

## 3. Implementation
- Genre: enum of Thriller, Horror, and Comedy.
- Movie: immutable record containing name and genre.
- MovieObserver: notification interface.
- MoviePublisher: manages subscribers and publishes uploads.
- User: stores and updates favorite genres, and filters notifications.
- MovieFlixDemo: demonstrates subscriptions, preference updates, uploads, and unsubscription.

## 4. Verification
The sample execution produced these notifications:
- Horror — Ali and Omar.
- Comedy — Sara and Omar after their preferences were updated.
- Thriller — Ali and Sara.

Users whose current favorite genres did not match the uploaded movie received no notification.

## 5. Run Instructions
Install JDK 17 or newer and run `run.bat` on Windows, or `./run.sh` on macOS/Linux.

## 6. Conclusion
Observer is a suitable pattern because MovieFlix can publish one movie-upload event to multiple users while each user independently filters it according to current genre preferences.
