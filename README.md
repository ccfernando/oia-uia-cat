# 🐱 OIA UIA Cat Random Name Picker

A fun Java Swing application that randomly selects names from a list with an animated **OIA UIA Cat** and sound effects.

---

## Requirements

- Java 17 or later
- Eclipse IDE (or any Java IDE)

---

## Project Structure

```
project/
│
├── src/
│   ├── Main.java
│   └── SoundAdapter.java
│
├── res/
│   ├── list.txt
│   └── oiauia.wav
│
└── images/
    ├── oia-uia.png
    └── oia-uia-loop.gif
```

---

## How to Use

1. Open the project in Eclipse.
2. Edit:

```
res/list.txt
```

3. Enter one name per line.

Example:

```
Alice
Bob
Charlie
David
Emily
```

4. Run `Main.java`.

5. Hover your mouse over the cat.
6. Move the mouse away to randomly select a name.

---

## Reset the Selection

Each name is selected only once.

To start over:

- Restart the application.

---

## Customization

### Change the name list

Simply edit:

```
res/list.txt
```

### Change the sound

Replace:

```
res/oiauia.wav
```

with another `.wav` file using the same filename.

### Change the images

Replace:

```
oia-uia.png
oia-uia-loop.gif
```

with your own images while keeping the filenames unchanged.

---

## Building

Compile and run from Eclipse, or export as a Runnable JAR.

---

## License

This project is released under the MIT License.

---

## Credits

Inspired by the viral **OIA UIA Cat** meme.

Made with ❤️ using Java Swing.
