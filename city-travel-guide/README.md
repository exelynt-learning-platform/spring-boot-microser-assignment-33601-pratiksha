# City Travel Guide

## 1. Project Overview

City Travel Guide is a Java-based project that provides organized travel information about popular destinations in Pune, Maharashtra.

The project contains individual Markdown travel guides for five popular attractions.

## 2. Features

- Organized travel information about Pune.
- Individual Markdown files for each destination.
- Java application entry point.
- Easy-to-maintain project structure.
- Git branch management and collaboration practice.
- Demonstration of Git merge conflict resolution.

## 3. Destinations Covered

| Destination | File |
|---|---|
| Aga Khan Palace | `places/aga-khan-palace.md` |
| Dagdusheth Temple | `places/dagdusheth-temple.md` |
| Pataleshwar Cave | `places/pataleshwar-cave.md` |
| Shaniwar Wada | `places/shaniwar-wada.md` |
| Sinhagad Fort | `places/sinhagad-fort.md` |

## 4. Project Structure

```text
city-travel-guide/
│
├── .gitignore
├── README.md
├── conflict-demo.txt
├── city-travel-guide.iml
│
├── src/
│   └── Main.java
│
├── places/
│   ├── aga-khan-palace.md
│   ├── dagdusheth-temple.md
│   ├── pataleshwar-cave.md
│   ├── shaniwar-wada.md
│   └── sinhagad-fort.md
│
└── screenshots/
    ├── project-structure.png
    ├── main-java.png
    ├── application-output.png
    ├── destination-guides.png
    ├── git-branches.png
    └── merge-conflict.png
```

## 5. Technologies Used

- Java 25
- Markdown
- IntelliJ IDEA
- Git
- GitHub

## 6. Prerequisites

- Java Development Kit (JDK) 25 or compatible newer version.
- IntelliJ IDEA or another Java IDE.
- Git installed on the computer.

## 7. Installation and Setup

Prerequisites

1. Java JDK 25 or compatible version

2. IntelliJ IDEA or another Java IDE

3. Git installed

4. GitHub SSH authentication configured

Clone the Repository

git clone git@github.com:exelynt-learning-platform/spring-boot-microser-assignment-33601-pratiksha.git

Open the Project

1. Open IntelliJ IDEA.

2. Select Open.

3. Choose the city-travel-guide project folder.

4. Configure JDK 25 as the project SDK.

5. Open src/Main.java.

6. Run the Java application.

## 8. Running the Application

The application can be executed from the project directory using:

```bash
javac -d out src/Main.java
java -cp out Main
```

The application prints a welcome message followed by numbers from 1 to 5.

### Git Branches

![Git Branches](screenshots/git-branches.png)

### Merge Conflict Resolution

![Merge Conflict Resolution](screenshots/merge-conflict.png)

## 9. Git Workflow

The project demonstrates the following Git and GitHub operations:

- Creating and managing Git branches.
- Working with feature branches.
- Tracking changes using Git commits.
- Pushing changes to GitHub.
- Creating and merging Pull Requests.
- Identifying and resolving merge conflicts.
- Maintaining project documentation.
- Preparing a versioned release.

## 10. Merge Conflict Resolution

A merge conflict was demonstrated by modifying the same file in two different branches.

The conflicting changes were inspected and manually resolved by combining the contributions from both branches.

The final resolved file was committed to Git.

Refer to `conflict-demo.txt` for the conflict demonstration record.

## 11. What I Learned

Through this project, I gained practical experience with:

1. Creating and managing Git repositories.
2. Creating and switching between feature branches.
3. Writing project documentation using Markdown.
4. Tracking changes using meaningful commit messages.
5. Pushing local changes to GitHub.
6. Creating and merging Pull Requests.
7. Understanding why Git merge conflicts occur.
8. Inspecting conflicting changes from different branches.
9. Resolving conflicts while preserving contributions from both branches.
10. Organizing project files and documentation.
11. Capturing screenshots to document project progress.
12. Preparing a project for versioned releases.

## 12. Deployment

This project is maintained as a Java application with Markdown documentation.

The Java application requires a compatible JDK to run. GitHub Pages is not used to execute the Java application.

## 13. Version

Planned release: `v1.0.0`

## 14. Release

Current release: `v1.0.0`

This project is released using Git tags and GitHub Releases.

See the GitHub Releases page for the published release and version details.

## 15. Author

Pratiksha

