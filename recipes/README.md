
# My Recipes and Desserts Collection

A small collection of recipes demonstrating Git version control.

## Recipes

1. Vegetable Pulao
2. Paneer Butter Masala
3. Masala Dosa

## Git Ignore

The `.gitignore` file excludes:
- `target/` - Build output
- `.idea/` - IntelliJ IDEA settings
- `.env` - Environment configuration files

## Git Restore Demonstration

I modified the vegetable-pulao.md file by adding a temporary line.

I used `git restore vegetable-pulao.md` to undo the uncommitted modification.

The temporary change was removed, and the original file content was restored.

## Git Revert Demonstration

I created a temporary file and committed it to demonstrate Git revert.

I then used `git revert` to undo that commit.

Git created a new commit that reverses the previous commit, preserving the repository history without deleting existing commits.
