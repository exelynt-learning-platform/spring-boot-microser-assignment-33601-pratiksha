# Useful Snippets

A collection of practical and reusable shell commands, Git commands, and Java code snippets for everyday development tasks.

## Overview

This repository serves as a quick reference for commonly used commands and reusable code examples.

## Repository Structure

```text
useful-snippets/
├── shell/
│   ├── file-operations.sh
│   └── system-info.sh
├── git/
│   └── git-commands.md
├── java/
│   └── StringUtils.java
└── README.md
```

## Categories

### Shell Scripts
Useful commands for file management, directory operations, and system information.

### Git Commands
Common Git commands for repository management, branching, commits, and collaboration.

### Java Snippets
Reusable Java examples covering common programming operations.

## Getting Started

1. Clone this repository.
2. Navigate to the category you need.
3. Open the relevant snippet file.
4. Copy and adapt the examples for your project.

## Requirements

- Windows CMD, PowerShell, or a Unix-like shell for shell examples.
- Git installed for Git commands.
- JDK installed for Java examples.

## Contributing

Contributions are welcome!

1. Create a feature branch.
2. Add or improve a snippet.
3. Commit your changes with a descriptive message.
4. Open a Pull Request for review.

## Version

Current development version: 1.0.0

## License

This project is available for educational and personal reference purposes.

## Shell Snippets

The `shell/` directory contains useful Bash scripts.

- `file-operations.sh`: Common file and directory operations.
- `system-info.sh`: Commands to display system information.

### Usage

Run the scripts using Bash:

```bash
bash shell/file-operations.sh
bash shell/system-info.sh

### Step 6: Commit and push

Run:

```cmd
git status
git add shell README.md
git commit -m "Add useful shell command snippets"
git push -u origin feature/shell-snippets-new


## Git Snippets

The `git/` directory contains commonly used Git commands for repository setup, commits, branching, remote operations, and merging.

See [Git Commands](git/git-commands.md) for examples.


## Java Snippets

The `java/` directory contains reusable Java string utility methods.

- Check whether a string is empty.
- Reverse a string.
- Convert a string to uppercase.

### Run

```bash
javac java/StringUtils.java
java -cp java StringUtils