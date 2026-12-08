
# My Recipes, Desserts and Homemade Favorites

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



## Git Branching and Merge Conflict Resolution

### Branches Created

1. feature/desserts - Added a desserts page and updated the README heading.
2. feature/recipe-heading - Changed the same README heading with different text.

### Merge Conflict Description

A merge conflict occurred because both feature branches modified
the same heading line in README.md.

### Two Conflicting Versions

**Version 1 - feature/desserts:**
My Recipes and Desserts Collection

**Version 2 - feature/recipe-heading:**
Homemade Food Collection

### Final Resolution

I manually resolved the conflict by choosing:

My Recipes, Desserts and Homemade Favorites

I removed all Git conflict markers, saved the README file,
and committed the resolved merge.

This demonstrates how Git handles conflicting changes
when merging two feature branches.

