
# Basic GUI with Threads Project

This is a project of a Java application with graphic interface, made for the discipline of Object Oriented Programming II (Si400). The main objective is to create a simple app that uses threads for a dynamic background, read files and show custom dialogs.


## What it does

* Open a `.txt` file and read it inside the app.
* Change the background animation (gradients, rectangles, lines).
* Pick your own colors for the animation.
* Control how fast (or slow) the animation runs.
* Built-in **Help** and **About** windows.

---

## running

First, you need to be in the project folder in your terminal, for example:
`PS C:\projeto\poo` or `PS C:\projeto\poo`

1. Need for**Java 8 or higher** installed.
2. Compile the code:

   ```bash
   javac -d bin src/*.java -> to clean the cache
   java -cp bin ApplicationStart -> to open the application
   ```

* The app tries to load icons from a `lib/` folder (`app_icon.png`).
  If they’re not there, it’ll just show the default Java icon.
---




