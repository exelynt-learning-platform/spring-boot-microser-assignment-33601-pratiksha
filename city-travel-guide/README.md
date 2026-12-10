# Pune City Travel Guide

A Markdown-based travel guide to explore the history, culture, architecture and popular tourist attractions of Pune, Maharashtra, India.

## 1. Project Overview

The Pune City Travel Guide is a collaborative Git and GitHub project that provides information about five popular tourist destinations in Pune.

The project demonstrates how developers can collaborate using Git feature branches, commits, pull requests, merge conflict resolution and GitHub Pages deployment.

## 2. Places to Visit

| No. | Tourist Attraction | Description |
|---|---|---|
| 1 | Shaniwar Wada | Historic fortification associated with the Peshwa rulers. |
| 2 | Aga Khan Palace | Historic landmark connected with India's freedom movement. |
| 3 | Sinhagad Fort | Famous hill fort offering beautiful views and historical significance. |
| 4 | Dagadusheth Halwai Ganpati Temple | One of Pune's most famous Ganpati temples. |
| 5 | Pataleshwar Cave Temple | Ancient rock-cut cave temple dedicated to Lord Shiva. |

Detailed information about each destination is available in the `places/` directory.

## 3. Project Features

- Information about five popular tourist attractions.
- Individual Markdown pages for each destination.
- Central homepage with links to destination pages.
- Organized project structure.
- Git feature branch workflow.
- Pull request-based collaboration.
- Demonstration and resolution of a merge conflict.
- GitHub Pages deployment using GitHub Actions.

## 4. Technologies Used

- Markdown – Documentation and travel guide content.
- Git – Version control.
- GitHub – Repository hosting and collaboration.
- GitHub Actions – Automated deployment workflow.
- GitHub Pages – Static website hosting.

## 5. Project Structure

```text
city-travel-guide/
│
├── .github/
│   └── workflows/
│       └── pages.yml
│
├── places/
│   ├── shaniwar-wada.md
│   ├── aga-khan-palace.md
│   ├── sinhagad-fort.md
│   ├── dagdusheth-temple.md
│   └── pataleshwar-cave.md
│
├── .gitignore
├── README.md
├── index.md
└── conflict-demo.txt
```

## 6. Installation and Setup

### Prerequisites

- Git installed on your computer.
- GitHub account.
- Command Prompt or Git Bash.
- Web browser.

### Step 1: Clone the repository

```bash
git clone git@github.com:exelynt-learning-platform/spring-boot-microser-assignment-33601-pratiksha.git
```

### Step 2: Navigate to the project directory

```bash
cd spring-boot-microser-assignment-33601-pratiksha/city-travel-guide
```

### Step 3: Open the project

Open `index.md` in a Markdown editor or browse the published GitHub Pages website.

No additional dependencies or package installation are required.

## 7. Git Branching and Pull Request Workflow

This project follows a team-style Git workflow.

Each tourist destination was added using a separate feature branch.

The development process included:

1. Creating a feature branch for each destination.
2. Adding the corresponding Markdown file.
3. Committing changes with meaningful commit messages.
4. Pushing feature branches to GitHub.
5. Creating pull requests.
6. Reviewing and merging pull requests.
7. Creating a separate deployment feature branch.

All project changes were managed through feature branches and pull requests.

## 8. Merge Conflict Demonstration

A merge conflict was deliberately created using two feature branches:

- Branch A added its own content.
- Branch B added conflicting content to the same file.
- Git identified the conflicting changes during merging.
- The conflict was manually resolved.
- The final changes were committed and merged through a pull request.

The resolved demonstration is available in:

`conflict-demo.txt`

The final file contains the combined changes from both branches.

## 9. GitHub Pages Deployment

The project uses GitHub Actions to automate deployment.

Workflow location:

`.github/workflows/pages.yml`

The deployment process:

1. Checks out the repository.
2. Configures GitHub Pages.
3. Builds the Markdown website using Jekyll.
4. Uploads the generated website artifact.
5. Deploys the artifact to GitHub Pages.

The workflow is configured to deploy the `city-travel-guide/` directory when changes are pushed to the `main` branch.

### Live Website

**Deployment URL:** Add the verified GitHub Pages URL after successful deployment.

## 10. Screenshots

Screenshots are included to demonstrate the project and its GitHub collaboration workflow.

The following screenshots should be saved in the `screenshots/` directory:

1. `homepage.png` – Published City Travel Guide homepage.
2. `places.png` – Tourist destination Markdown pages.
3. `pull-requests.png` – Merged feature pull requests.
4. `merge-conflict.png` – Merge conflict resolution.
5. `github-actions.png` – Successful GitHub Pages deployment.
6. `release.png` – Published v1.0.0 release.

## 11. What I Learned

Through this project, I gained practical experience in:

- Creating and managing Git repositories.
- Working with multiple feature branches.
- Following a pull request-based development process.
- Writing meaningful Git commit messages.
- Understanding merge conflicts and resolving them manually.
- Maintaining project documentation using Markdown.
- Creating and maintaining a `.gitignore` file.
- Automating deployment using GitHub Actions.
- Publishing static websites using GitHub Pages.
- Managing project versions using Git tags and GitHub Releases.

This assignment helped me understand how collaborative development works in a real-world team environment.

## 12. Version and Release

Project version: **v1.0.0**

Release title: City Travel Guide v1.0.0

The initial release includes five tourist destinations, project documentation, Git collaboration workflow and automated GitHub Pages deployment.

## 13. Author

Created by: Pratiksha

Project: Pune City Travel Guide
