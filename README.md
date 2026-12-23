# Assignment 2 | Playlist

## 1. What the program does

This Java program keeps songs in ordered playlists. Each song has one artist and tracks its own plays and likes. The demo plays Tagir twice in Study and once in Travel, so both playlists show three plays. It also moves and removes songs and prints the remaining duration.

![UML diagram of Playlist, Song and Artist](docs/classes.png)

## 2. Compile and run

Use JDK 17 or newer. Run these commands from the project root.

~~~sh
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
~~~

### Main

![Shared play count and playlist changes](docs/screenshots/Main.png)

### LabTests

![22 checks passed and 0 failed](docs/screenshots/LabTests.png)

## 3. Design and debugging

**Why do the getters work differently?** An Artist has final fields and no setters. Returning the same artist is safe because callers cannot change its data. An array lets callers replace entries. If getSongs() returned the internal array, setting its first element to null would leave a gap while count stayed the same. The method copies the occupied slots and keeps the song references so the play counts stay shared.

**Why aggregation?** A song can exist before either playlist. Removing Tagir from Study would leave the same song in Travel with all its plays and likes.

**What went wrong?** The tie test failed because mostPlayed() used `>=`. Each equally popular song replaced the previous leader. Changing the comparison to `>` keeps the first song when two counts match.

## 4. AI use

OpenAI ChatGPT (Codex) generated Artist, Song, Playlist, Main and LabTests, ran the checks, fixed the tie comparison, and prepared the diagram, output screenshots and README. The code was compiled from the command line without IDE code completion.
