# Assignment 2: Playlist

## 1. What the program does

This program is the core of a small music app. An `Artist` never changes after it is created. A `Song` belongs to one artist and counts its plays and likes. A `Playlist` keeps songs in a fixed order, and one song can be in several playlists at once. Bad input never crashes the program: it is stored as an unknown value.

![Class diagram](docs/classes.png)

## 2. How to compile and run

Java 17 or newer is needed.

```
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

Output of `Main`:

![Main output](docs/screenshots/main.jpg)
![Main output](docs/screenshots/main2.jpg)

All tests passing:

![Tests](docs/screenshots/tests.jpg)

## 3. Questions

**Why may `getArtist()` return the object itself, while `getSongs()` must return a new array?**

Nobody can change an artist anyway: its fields are final and there are no setters. So even if I return the object itself, nothing breaks. Songs are different. If I return the real array, someone can write null right into the playlist. That is why I make a copy with a for loop. People can change the copy as they like, and the playlist stays the same.

**Why is the link between Playlist and Song an aggregation?**

The playlist does not create the song. The song is created outside, in Main, and I just put it into the playlist with add. If I delete Study, the song object does not disappear. It is still there in Road trip. That is why this is an aggregation.

**One bug I met and how I fixed it**

My first version of remove() was wrong: I did not shift the songs after the removed one. I noticed it when I ran the program and looked at what was in the array after a remove. I fixed the condition and the shift, and then checked it again.

## 4. AI use

Tool: Claude (Anthropic). It was used as a java tutor and guidance.
