
#!/bin/bash

# Stop execution if a command fails or an undefined variable is used.
set -euo pipefail

# Move to the project root directory.
PROJECT_DIR="$(cd "$(dirname "$0")/.." && pwd)"
cd "$PROJECT_DIR"

SOURCE="sample.txt"
BACKUP="backup.txt"
RENAMED="renamed.txt"

# Create the sample file if this is the first run.
if [[ ! -f "$SOURCE" && ! -f "$RENAMED" ]]; then
    echo "Sample file does not exist. Creating it."
    echo "This is a sample file." > "$SOURCE"
fi

# Create backup only if it does not already exist.
if [[ -f "$SOURCE" && ! -f "$BACKUP" ]]; then
    cp "$SOURCE" "$BACKUP"
    echo "Backup created successfully."
else
    echo "Backup already exists or source file is unavailable."
fi

# Rename the source file only if the destination does not exist.
if [[ -f "$SOURCE" && ! -f "$RENAMED" ]]; then
    mv "$SOURCE" "$RENAMED"
    echo "File renamed successfully."
elif [[ -f "$RENAMED" ]]; then
    echo "File is already renamed."
else
    echo "Source file is unavailable. Cannot rename."
fi

echo "File operations completed."
