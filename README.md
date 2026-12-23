
# Assignment 2 — Playlist

## 1. Project Description

This project simulates a simple music application using Java.
It manages artists, songs, and playlists.
Songs can record plays and likes, while playlists can add, remove, reorder, and play songs.
The project demonstrates encapsulation, immutability, association, and aggregation.

### UML Class Diagram

![Class Diagram](docs/classes.png)

## 2. How to Compile and Run

Requirements: Java 17 or newer.

Compile:

```bash
javac -d out src/*.java
```

Run the main program:

```bash
java -cp out Main
```

Run tests:

```bash
java -cp out LabTests
```

### Main Output

![Main Output](docs/screenshots/main.png)

### Test Results

![Test Results](docs/screenshots/LabTests.png)

## 3. Encapsulation

getArtist() can return the original Artist object because Artist is immutable. Its fields cannot be changed after creation.

getSongs() must return a new array because changing the original array would break the encapsulation of Playlist.

## 4. Aggregation and Bug Fix

The relationship between Playlist and Song is aggregation because a song can exist without a playlist. The same song can also belong to multiple playlists.

Bug fix: I made an integer division bug in the likeRate() method. ChatGPT helped me understand the problem, and I fixed it by converting likes to double before division.

## 5. AI Usage

ChatGPT was used to explain me programming concepts, tests, and and help me understand errors.
