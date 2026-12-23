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

![Main output](docs/screenshots/main.png)

All tests passing:

![Tests](docs/screenshots/tests.png)

## 3. Questions

**Why may `getArtist()` return the object itself, while `getSongs()` must return a new array?**

TODO: your own words

**Why is the link between Playlist and Song an aggregation?**

TODO: your own words

**One bug I met and how I fixed it**

TODO: a real bug of yours

## 4. AI use

Tool: Claude (Anthropic). It wrote the first version of `Artist`, `Song`, `Playlist`, `Main` and `LabTests`, the class diagram and parts 1, 2 and 4 of this README.
TODO: add what you changed or wrote yourself. AI code completion in the IDE was turned off (TODO: check that this is true).
