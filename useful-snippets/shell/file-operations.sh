
#!/bin/bash

# Stop on errors, undefined variables, and pipeline failures.
set -euo pipefail

# Navigate to the project root directory.
PROJECT_DIR="$(cd "$(dirname "$0")/.." && pwd)"
cd "$PROJECT_DIR"

SOURCE="sample.txt"
BACKUP="backup.txt"
RENAMED="renamed.txt"

# Create the sample file if neither source nor renamed file exists.
if [[ ! -f "$SOURCE" && ! -f "$RENAMED" ]]; then
    echo "This is a sample file." > "$SOURCE"
    echo "Sample file created."
fi

# Create backup only when it does not already exist.
if [[ -f "$SOURCE" && ! -f "$BACKUP" ]]; then
    cp "$SOURCE" "$BACKUP"
    echo "Backup created."
elif [[ -f "$BACKUP" ]]; then
    echo "Backup already exists. Skipping copy."
else
    echo "Source file unavailable. Skipping backup."
fi

# Rename only when the source exists and destination does not.
if [[ -f "$SOURCE" && ! -f "$RENAMED" ]]; then
    mv "$SOURCE" "$RENAMED"
    echo "File renamed successfully."
elif [[ -f "$RENAMED" ]]; then
    echo "File already renamed. Skipping rename."
else
    echo "Source file unavailable. Cannot rename."
fi

echo "File operations completed."
