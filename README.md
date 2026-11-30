# Adaptive Assignment Scheduler

A Java application that helps college students organize assignments by automatically scheduling tasks around their availability and deadlines.

## The Problem

I often find it difficult to estimate how long assignments will take, which makes it difficult to determine what I can accomplish in the gaps in my schedule. Traditional planners require students to manually allocate time to assignments and do not account for inaccurate time estimates.

The goal of this project is to automate this process while using previous assignment completion times to improve future scheduling decisions.

## How It Works

Users enter assignments along with their categories, deadlines, difficulty levels, and estimated durations. They also enter time slots during which they are available to work.

The scheduler sorts incomplete assignments by deadline, merges overlapping availability, and greedily assigns tasks to available time slots. Assignments can be split across multiple time slots. If there is insufficient time to complete an assignment before its deadline, the program displays a warning.

When an assignment is completed, the user records how long it actually took. The program uses historical completion times from assignments with similar categories and difficulty levels to adjust future duration estimates.

Assignment information, availability, and completion history are stored in CSV files between sessions.

![System Diagram](docs/System-Diagram.png)

## MVP Features

- Add, edit, view, and remove assignments.
- Enter, view, and remove available study time slots.
- Generate schedules using a greedy deadline-based algorithm.
- Split assignments across multiple time slots.
- Merge overlapping availability to prevent double-booking.
- Report assignments that cannot be completed before their deadlines.
- Mark assignments as completed and record actual completion times.
- Save and load data using CSV files.

## Features Added from Scheduled

- Predict assignment durations using historical completion times from assignments with similar categories and difficulty levels.
- Automatically incorporate predicted durations into generated schedules.

## Tech Stack

- Language: Java
- Libraries: `java.util`, `java.time`, `java.io`
- Storage: CSV files
- Interface: Command-line interface (CLI)
- Scheduling: Greedy algorithm prioritizing deadlines
- Version Control: Git and GitHub
- External APIs: None
- External Dependencies: None

## Setup Instructions

### 1. Install Prerequisites

Install Java 17 or newer and Git.

- [Java JDK](https://adoptium.net/)
- [Git](https://git-scm.com/)

Verify that both are installed:

```bash
java -version
javac -version
git --version
```

### 2. Clone the Repository

```bash
git clone https://github.com/sseance/CS-193-Final-Project.git
cd CS-193-Final-Project
```

### 3. Compile the Program

From the root directory of the repository, run:

```bash
javac -d out src/*.java
```

### 4. Run the Program

```bash
java -cp out Main
```

No additional configuration is required. The program automatically creates a `data` directory containing CSV files when saving data.

Make sure to run the program from the root directory of the repository so saved data is loaded correctly.

## Example Usage

When the program starts, the following menu is displayed:

```text
<== Assignment Scheduler ==>
1. Add assignment
2. View assignments
3. Edit assignment
4. Remove assignment
5. Add availability
6. View availability
7. Remove availability
8. Generate schedule
9. Complete assignment
0. Exit
Choice:
```

### Adding an Assignment

```text
Choice: 1
Name: Math Homework
Category: Math
Deadline (YYYY-MM-DD HH:MM): 2030-12-05 17:00
Difficulty (1-5): 3
Estimated minutes: 90
Assignment added.
```

### Adding Availability

```text
Choice: 5
Start (YYYY-MM-DD HH:MM): 2030-12-05 09:00
End (YYYY-MM-DD HH:MM): 2030-12-05 10:00
Availability added.

Choice: 5
Start (YYYY-MM-DD HH:MM): 2030-12-05 14:00
End (YYYY-MM-DD HH:MM): 2030-12-05 16:00
Availability added.
```

### Generating a Schedule

```text
Choice: 8

<== Generated Schedule ==>
Math Homework | 2030-12-05T09:00 - 2030-12-05T10:00
Math Homework | 2030-12-05T14:00 - 2030-12-05T14:30
```

The scheduler splits the 90-minute assignment across two available time slots. If there is insufficient availability before the deadline, the program reports how many minutes could not be scheduled.

This example assumes there is no previous completion history. When testing the scheduler, enter future dates since past availability is ignored.

### Adaptive Duration Prediction

Suppose a student estimates that a Math assignment will take 60 minutes, but it actually takes 90 minutes. The program learns that similar assignments take approximately 1.5 times as long as estimated.

If the student enters another Math assignment with the same difficulty and an estimated duration of 80 minutes, the scheduler will allocate 120 minutes instead.

When no comparable completion history exists, the program uses the student's original estimate.

## Project Structure

```text
CS-193-Final-Project/
├── src/
│   ├── Main.java
│   ├── Assignment.java
│   ├── TimeSlot.java
│   ├── Scheduler.java
│   ├── DataManager.java
│   └── DurationPredictor.java
├── tests/
├── docs/
├── .gitignore
└── README.md
```

- `Main.java`: Command-line interface and input validation.
- `Assignment.java`: Stores assignment information and completion status.
- `TimeSlot.java`: Represents available study periods.
- `Scheduler.java`: Implements the greedy scheduling algorithm.
- `DataManager.java`: Handles saving and loading CSV files.
- `DurationPredictor.java`: Predicts assignment durations using historical completion times.

## Roadmap

### Completed

- [x] Set up the Git repository and Java project structure.
- [x] Implement assignment and time slot classes.
- [x] Create an interactive command-line interface.
- [x] Implement assignment management.
- [x] Implement availability management.
- [x] Develop a greedy deadline-based scheduling algorithm.
- [x] Handle overlapping time slots and insufficient availability.
- [x] Record actual assignment completion times.
- [x] Implement CSV data persistence.
- [x] Implement adaptive assignment duration prediction.

### Future Plans

- [ ] Automatically adjust schedules when assignments take longer or shorter than expected.
- [ ] Add Google Calendar integration.
- [ ] Support recurring weekly availability.
- [ ] Improve duration predictions as more historical data becomes available.

## Current Limitations

- Availability must be entered manually.
- Duration predictions require completed assignments with matching categories and difficulty levels.
- Assignment names and categories cannot contain commas or quotation marks.
- The scheduler prioritizes earlier deadlines rather than maximizing the number of completed assignments.

## Design Documents

### Eisenhower Matrix

[View Eisenhower Matrix](docs/eisenhower%20matrix.pdf)

### System Diagram

[View System Diagram](docs/System-Diagram.png)

## Demo

[Video Walkthrough](https://drive.google.com/file/d/1dUkov1lZHRg8JLewEwM0ezUHdsFaRUp5/view?usp=sharing)
