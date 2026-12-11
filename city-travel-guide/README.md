# Pune City Travel Guide

A collaborative Markdown-based travel guide showcasing five popular tourist attractions in Pune, Maharashtra, India.

## 1. Project Overview

The Pune City Travel Guide helps visitors explore historical landmarks, religious destinations, gardens, and scenic locations.

### Attractions

1. Shaniwar Wada
2. Aga Khan Palace
3. Sinhagad Fort
4. Dagdusheth Halwai Ganpati Temple
5. Saras Baug

## 2. Technologies Used

- Markdown
- Git
- GitHub
- GitHub Pull Requests
- GitHub Pages
- Jekyll
- GitHub Actions

## 3. Project Structure

```text
city-travel-guide/
├── .github/
│   └── workflows/
│       └── pages.yml
├── assets/
│   └── screenshots/
├── places/
│   ├── shaniwar-wada.md
│   ├── aga-khan-palace.md
│   ├── sinhagad-fort.md
│   ├── dagdusheth-temple.md
│   └── saras-baug.md
├── .gitignore
├── Gemfile
├── README.md
├── _config.yml
├── index.md
└── conflict-demo.md
```

## 4. Setup Instructions

### Prerequisites

- Git
- GitHub account
- Windows PowerShell or terminal
- Visual Studio Code or another Markdown editor

### Clone Repository

```bash
git clone https://github.com/exelynt-learning-platform/spring-boot-microser-assignment-33601-pratiksha.git
```

### Navigate to Repository

```bash
cd spring-boot-microser-assignment-33601-pratiksha
```

### Switch to Project Branch

```bash
git checkout feature/punecity-travel-guide-development
```

### Open Project

```bash
code .
```

Open the `city-travel-guide` folder and explore the Markdown files.

## 5. Git Collaboration Workflow

The project follows a feature branch and pull request workflow.

### Main Branch

`git-github-for-developers-week1-3054`

### Development Branch

`feature/pune-travel-guide-development`

### Attraction Branches

- `feature/add-shaniwar-wada`
- `feature/add-aga-khan-palace`
- `feature/add-sinhagad-fort`
- `feature/add-dagdusheth-temple`
- `feature/add-saras-baug`

Every attraction was added through an independent feature branch and pull request.

### Contribution Process

1. Create a feature branch.
2. Add or update Markdown content.
3. Commit the changes.
4. Push the branch to GitHub.
5. Open a pull request.
6. Review and merge the pull request.

## 6. Merge Conflict Demonstration

A merge conflict was deliberately created in `conflict-demo.md`.

Two contributors modified the same section with different messages.

### Resolution

The conflict was resolved manually by preserving both contributors' messages.

This exercise demonstrated how Git identifies conflicting changes and how developers resolve them before merging.

## 7. Screenshots

### Home Page

![Pune City Travel Guide Home Page](assets/screenshots/home-page.png)

### Tourist Attractions

![Pune Tourist Attractions](assets/screenshots/places-page.png)

## 8. Deployment

The project uses GitHub Pages with Jekyll and GitHub Actions.

**Live Website:** Add the actual published GitHub Pages URL after deployment.

## 9. What I Learned

- Creating and managing Git branches.
- Developing features independently.
- Collaborating using GitHub pull requests.
- Creating and resolving merge conflicts.
- Maintaining repositories using `.gitignore`.
- Writing organized Markdown documentation.
- Configuring GitHub Pages.
- Automating deployment with GitHub Actions.
- Managing project versions using Git tags and GitHub Releases.

## 10. Final Release

**Version:** `v1.0.0`

**Release Name:** Pune City Travel Guide – Initial Release

This release includes five tourist attraction pages, project documentation, merge conflict resolution, and GitHub Pages deployment.

## 11. Author

Created as part of the Git and GitHub for Developers learning assignment.