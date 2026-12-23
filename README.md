\# Assignment 2: Playlist (Java OOP)



Author: Серікбекұлы Шыңғыс (IT 2605)



\## 1. What the Program Does



This project models the core of a music app using three classes: `Artist`, `Song`, and `Playlist`. `Artist` is immutable and validates name, genre, and debut year. `Song` is linked to one `Artist` and tracks plays, likes (at most one like per play), like rate, and formatted duration. `Playlist` stores `Song` references in a fixed-size array with duplicate checking, gap-free removal, `moveUp`, `mostPlayed()`, and defensive copying in `getSongs()`.



!\[UML class diagram](docs/classes.png)



\## 2. How to Compile and Run



```bash

javac -d out src/\*.java

java -cp out Main

java -cp out LabTests

```



!\[Main output](docs/screenshots/Main.png)

!\[LabTests output](docs/screenshots/tests.png)



\## 3. Reflection Questions



\- \*\*Why `getArtist()` can return the object itself, while `getSongs()` must return a new array:\*\* `Artist` is immutable (`private final` fields, no setters), so returning the reference cannot change its state. `Playlist` holds a mutable `Song\[]` array; returning it directly would let outside code overwrite elements and break `count` and duplicate rules, so `getSongs()` returns a new array copy of length `count`.

\- \*\*Why `Playlist` to `Song` is an aggregation:\*\* A `Song` exists independently of any `Playlist` and can be shared across several playlists at the same time (for example, `Shyngys` is in both `Study Mix` and `Gym Mix`). Removing a song from a playlist does not destroy the `Song` object.

\- \*\*Bug met and fix:\*\* When removing a song, leaving a gap or forgetting to clear the last cell leaves a stale reference and breaks indexing. Shifting elements left from `index` to `count - 2`, setting `songs\[count - 1] = null`, and decrementing `count` fixes it.



\## 4. AI Use



Used Gemini for code structure, edge-case checks, `LabTests` drafting, and `README.md` setup. IDE AI code completion is turned off.

