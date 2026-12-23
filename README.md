# Playlist

## 1. What the program does

This Java program models artists, songs, and playlists. An artist has a name, genre, and debut year that stay fixed after construction. Songs track plays and likes, with at most one like per play. Playlists store references to songs in a fixed-size array, so the same song can appear in several playlists.

![UML class diagram](docs/classes.png)

## 2. Compile and run

Install Java 17 or newer. From the project directory, run the following commands in PowerShell or a terminal.

```text
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

Main demonstrates shared songs, playback, likes, moving and removing songs, and copying the playlist array. LabTests prints individual results and a final count.

### Main output

![Main output](docs/screenshots/Main.png)

### Test output

![LabTests output](docs/screenshots/LabTests.png)

The images show the captured console output rendered as terminal-style images.

## 3. Object relationships and a bug

I can return the artist directly because its fields are private and final, and it has no setters. A playlist's array can be changed by assigning a different element to it. Returning a new array protects the playlist's order and contents, while the songs inside still refer to the same objects.

The link from Playlist to Song is aggregation because a song can exist without a playlist and can belong to several playlists. Song has a reference to one Artist.

While reviewing the tests, I found that the test named for a tie ran after one song had already been played. I moved the tie check before playback and kept a separate check for the most-played song afterward.

## 4. AI use

ChatGPT helped implement the Java classes, demonstration, tests, diagram, and this README from the assignment specification. The provided Gemini screenshot showed Git commands only. The Java source was written for this project.
