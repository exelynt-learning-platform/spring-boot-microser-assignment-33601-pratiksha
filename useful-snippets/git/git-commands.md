# Useful Git Commands

## Repository Setup

```bash
git init
git clone <repository-url>
git remote -v
```

## Basic Commands

```bash
git status
git add .
git commit -m "Add meaningful commit message"
git log --oneline
```

## Branching

```bash
git branch
git checkout -b feature/new-feature
git checkout main
git branch -d feature/new-feature
```

## Remote Operations

```bash
git fetch origin
git pull origin main
git push -u origin feature/new-feature
```

## Merge Operations

```bash
git merge feature/new-feature
git rebase main
```

## Useful Tips

- Write clear commit messages.
- Create feature branches for new work.
- Pull the latest changes before starting work.
- Review changes before committing.