# braindump

A Java command-line tool for getting open loops out of your head and onto a list, which shows up as a clean dashboard.

## The Problem

I'm constantly facing the problem of having too many open loops in my head, including small tasks, goals, and things I'm stressed about, all requiring a bit of my energy and focus. Trying to remember all of these things makes it incredibly difficult to gain clarity on what I actually have to do and accomplish. BrainDump gives me a fast way to get everything out of my head and into a program, so I can focus on essential things.

## How It Works

- add "text": saves a new task
- list: shows all open tasks in one organized dashboard
- done (id): marks a task as completed
- stats: shows how many tasks are open and completed

![System diagram](docs/BrainDump.drawio.png)

The stats command was added after this diagram was created.


## Roadmap

- [x] Add tasks
- [x] List open tasks
- [x] Mark tasks done
- [x] Input validation for bad commands and ids
- [x] Stats command (open vs. completed counts)
- [ ] Category labels (school, gym, business, life) with filtering
- [ ] Priority levels
- [ ] "Today's top 3" section

## Tech Stack

- Language: Java (version 25+)
- Libraries: Java standard library (java.io, java.util, java.time)
- Data storage: Plain CSV file with id, text, date added, done
- Tools: Git/Github, terminal

## Setup

Requires Java 25 or newer (check with `java -version`).

- Clone the repo: `git clone https://github.com/SpikyRobot/braindump.git`
- Go into the source folder: `cd braindump/src`
- Compile: `javac *.java`
- Add a task: `java BrainDump add "buy milk"`
- See your tasks: `java BrainDump list`

Example Output:

    Added task 1: buy milk
    Open tasks: 1
    1: buy milk (2026-11-29)

`tasks.csv` is created in the folder you run the commands from, so run them from `src`.

## Demo

A video that shows the project :)

Link -
