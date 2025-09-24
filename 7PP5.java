PRACTICE PROBLEM 5: Entertainment System -
Mastering Downcasting
Learning explicit downcasting to access subclass-specific functionality.
// File: EntertainmentHub.java
public class Entertainment {
protected String title;
public Entertainment(String title) {
this.title = title;
}
// TODO: Create 'start()' method that prints "Starting [title]"
public void start() {
// ... (implementation)
}
// TODO: Create 'stop()' method that prints "Stopping [title]"
public void stop() {
// ... (implementation)
}
}
public class Movie extends Entertainment {
private String genre;
public Movie(String title, String genre) {

9

super(title);
this.genre = genre;
}
// TODO: Create 'showSubtitles()' that prints "Showing subtitles
for [title] ([genre])"
public void showSubtitles() {
// ... (implementation)
}
// TODO: Create 'adjustQuality()' that prints "Adjusting video
quality for [title]"
public void adjustQuality() {
// ... (implementation)
}
}
public class Game extends Entertainment {
private String platform;
public Game(String title, String platform) {
super(title);
this.platform = platform;
}
// TODO: Create 'saveProgress()' that prints "Saving [title]
progress on [platform]"
public void saveProgress() {
// ... (implementation)
}
// TODO: Create 'showLeaderboard()' that prints "[title]
leaderboard on [platform]"
public void showLeaderboard() {
// ... (implementation)
}
}

10

public class EntertainmentHub {
public static void main(String[] args) {
// TODO: Entertainment Center Simulation:
// 1. Create Entertainment reference and assign new
Movie("Avengers", "Action")
// 2. Call start() through Entertainment reference
// 3. Downcast Entertainment reference to Movie: Movie m =
(Movie) entertainment;
// 4. Call showSubtitles() and adjustQuality() using Movie
reference
// 5. Repeat with Game("FIFA 24", "PlayStation")
// 6. Demonstrate what happens if you try wrong downcast
(Movie to Game)
}
}
}