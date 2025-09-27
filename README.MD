Vote Tally Engine

A small, no-frills Java console app that lets you capture election results fast, validate user input, and show clear ASCII bar charts. Simple to run, easy to read, ready for demos.

What it does
•	Prints uppercase and lowercase letters (A–Z, a–z).
•	Given a number (33..126), shows the corresponding ASCII character.
•	Election results:
•	Creates 5 parties (name + percentage).
•	Asks for each party’s vote percentage (0..100) with input validation.
•	Displays a bar chart using “#” (one # per percent).
•	Lets you update results in a loop (S/N). On exit, clears the screen and says goodbye.

Why it’s useful
•	Fast data entry with guardrails.
•	Clear, visual output in any terminal.
•	Perfect for classroom exercises, quick prototypes, or coding interviews.

Requirements
•	Java 17+
•	(Optional) IntelliJ IDEA Community

How to run
•	IntelliJ: open the project and run Main.main().
•	CLI:
•	javac -d out src/*.java
•	java -cp out Main

Usage (election module)
1.	The app asks the percentage for each party.
2.	It validates that input is an integer and within 0..100.
3.	It prints the table with ASCII bars.
4.	It asks “Update results (S/N)?”:
•	S: clears screen and repeats the input flow.
•	N: clears screen and finishes.

Validation & extras
•	Non-integer input is rejected (Scanner.hasNextInt()).
•	Warns if total percentages exceed 100%.
•	S/N is case-insensitive; only the first character is used.

Configuration
•	Change the bar character in Metodos.mostrarResultado (e.g., “#” → “*”).
•	Screen clear uses ANSI escape codes; if your terminal doesn’t support them, replace with several blank lines.

Project structure
•	src/Main.java — main flow and menus
•	src/Partido.java — party model: name + percentage (mutable)
•	src/Metodos.java — helper methods: show results, clear screen, press enter

License
•	MIT (or your preferred license)