
# Useful Code Snippets

A collection of reusable Java and shell script examples for common programming and file management tasks.

## Project Structure

```text
useful-snippets/
│
├── java/
│   └── StringUtils.java
│
├── shell/
│   └── file-operations.sh
│
└── README.md
```

## 1. Java String Utilities

**File:** `java/StringUtils.java`

This utility class provides reusable methods for common string operations.

### Features

- Check whether a string is empty or null.
- Reverse a string.
- Convert a string to uppercase.

### Usage

Compile the Java file:

```bash
javac java/StringUtils.java
```

Run the Java program:

```bash
java -cp java StringUtils
```

### Expected Output

```text
Is empty: false
Reversed string: olleh
Uppercase string: HELLO
```

## 2. Shell File Operations

**File:** `shell/file-operations.sh`

This script demonstrates basic file operations using Bash.

### Features

- Create a sample text file if it does not exist.
- Copy the sample file to create a backup.
- Rename the sample file.
- Check whether files exist before performing operations.
- Avoid duplicate operations when the script is executed multiple times.
- Handle command failures using `set -euo pipefail`.

### Usage

Make the script executable:

```bash
chmod +x shell/file-operations.sh
```

Execute the script:

```bash
./shell/file-operations.sh
```

Alternatively:

```bash
bash shell/file-operations.sh
```

### Expected Files

After successful execution, the project directory contains:

```text
backup.txt
renamed.txt
```

The original `sample.txt` is renamed to `renamed.txt`.

### Repeated Execution

The script can be executed multiple times.

- It does not overwrite an existing backup.
- It does not attempt to rename an already-renamed file.
- It checks file availability before performing operations.

## Requirements

- Java Development Kit (JDK).
- Bash shell.
- Git (for version control).

## Learning Objectives

This project demonstrates:

- Creating reusable Java utility methods.
- Working with strings in Java.
- Compiling and executing Java programs.
- Performing file operations using shell scripts.
- Using conditional statements in Bash.
- Handling errors and preventing repeated operations.
- Organizing reusable code into separate directories.

## Author

Pratiksha
