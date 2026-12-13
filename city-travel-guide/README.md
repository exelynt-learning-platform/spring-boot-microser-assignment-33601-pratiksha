# Pune City Travel Guide

A collaborative Markdown-based travel guide showcasing popular tourist attractions in Pune, Maharashtra, India.

## 1. Project Overview

The Pune City Travel Guide is a collaborative project created to help visitors explore popular tourist destinations in Pune.

It covers historical monuments, religious places, gardens, caves, and scenic locations. Each destination has a separate Markdown file containing information for visitors.

### Tourist Attractions

1. Shaniwar Wada
2. Aga Khan Palace
3. Sinhagad Fort
4. Dagdusheth Halwai Ganpati Temple
5. Saras Baug
6. Pataleshwar Cave Temple

## 2. Technologies Used

- Markdown
- Git
- GitHub
- GitHub Branches
- GitHub Pull Requests
- GitHub Pages
- Jekyll
- GitHub Actions
- YAML

## 3. Project Structure

The project is maintained inside the `city-travel-guide` directory of the assignment repository.

```text
spring-boot-microser-assignment-33601-pratiksha/
│
├── .github/
│   └── workflows/
│       └── pages.yml
│
└── city-travel-guide/
    ├── .gitignore
    ├── Gemfile
    ├── _config.yml
    ├── README.md
    ├── index.md
    ├── conflict-demo.md
    │
    ├── assets/
    │   └── screenshots/
    │
    └── places/
        ├── aga-khan-palace.md
        ├── dagdusheth-temple.md
        ├── pataleshwar-cave.md
        ├── saras-baug.md
        ├── shaniwar-wada.md
        └── sinhagad-fort.md
```

### Important Files

- `index.md` – Main landing page of the travel guide.
- `README.md` – Project documentation and setup instructions.
- `_config.yml` – Jekyll configuration.
- `Gemfile` – Ruby dependencies required for the Jekyll project.
- `.gitignore` – Specifies files and folders that Git should ignore.
- `pages.yml` – GitHub Actions workflow for building and deploying the website.
- `conflict-demo.md` – Documents the Git merge conflict demonstration.
- `places/` – Contains individual tourist attraction guides.

## 4. Setup Instructions

### Prerequisites

Install or configure the following:

- Git
- GitHub account
- Ruby
- Bundler
- Jekyll
- Visual Studio Code or another Markdown editor

### Step 1: Clone the Repository

```bash
git clone git@github.com:exelynt-learning-platform/spring-boot-microser-assignment-33601-pratiksha.git
```

### Step 2: Navigate to the Repository

```bash
cd spring-boot-microser-assignment-33601-pratiksha
```

### Step 3: Switch to the Development Branch

```bash
git checkout feature/punecity-travel-guide-development
```

### Step 4: Navigate to the Travel Guide

```bash
cd city-travel-guide
```

### Step 5: Install Dependencies

```bash
bundle install
```

### Step 6: Run the Website Locally

```bash
bundle exec jekyll serve
```

Open the following URL in your browser:

```text
http://localhost:4000
```

## 5. Git and GitHub Collaboration Workflow

The project follows a feature branch and pull request workflow.

### Base Branch

`git-github-for-developers-week1-3054`

### Development Branch

`feature/punecity-travel-guide-development`

### Feature Branches

The following branches were created to develop individual tourist attraction pages:

- `feature/add-shaniwar-wada`
- `feature/add-aga-khan-palace`
- `feature/add-sinhagad-fort`
- `feature/add-dagdusheth-temple`
- `feature/add-saras-baug`

Additional branches were used for documentation, Git ignore configuration, and collaboration activities.

### Contribution Process

1. Create a separate feature branch from the development branch.
2. Add or update the required Markdown file.
3. Review the changes.
4. Commit the changes with a meaningful message.
5. Push the feature branch to GitHub.
6. Create a Pull Request.
7. Review and merge the Pull Request.

Each tourist attraction was developed independently to demonstrate collaborative Git workflows.

## 6. Merge Conflict Demonstration

A merge conflict demonstration was included as part of this assignment.

### Objective

To understand how Git handles conflicting changes when two contributors modify the same section of a file.

### Contributors

**Contributor A:**

"Pune is famous for its historical forts and monuments."

**Contributor B:**

"Pune is a wonderful destination for tourists."

### Conflict Resolution

Both contributors modified the same section in separate branches.

When their changes were merged, Git identified conflicting changes that required manual resolution.

The final resolved content preserves both contributions:

- Pune is famous for its historical forts and monuments.
- Pune is a wonderful destination for tourists.

The demonstration is documented in `conflict-demo.md`.

### What I Learned

- Why merge conflicts occur.
- How to identify conflicting changes.
- How to resolve conflicts manually.
- How to commit resolved changes.

## 7. Git Ignore Configuration

A `.gitignore` file was included to prevent unnecessary files from being tracked by Git.

It helps keep the repository clean by excluding temporary files, editor-specific configuration, and generated build files.

## 8. GitHub Pages Deployment

The project is configured to use GitHub Pages with Jekyll and GitHub Actions.

### Deployment Workflow

The workflow is maintained at:

`.github/workflows/pages.yml`

It performs the following operations:

1. Checks out the repository.
2. Configures GitHub Pages.
3. Builds the Jekyll website using the `city-travel-guide` directory.
4. Uploads the generated website artifact.
5. Deploys the website to GitHub Pages.

### Deployment Trigger

The workflow is configured to run when changes are pushed to the required base branch:

`git-github-for-developers-week1-3054`

It can also be started manually using GitHub Actions, subject to repository permissions and Pages configuration.

## Live Website

The project is intended to be published using GitHub Pages.

Website URL: To be updated after successful deployment.

Deployment status: Pending GitHub Pages enablement and publication.

## 9. Learning Outcomes

Through this assignment, I learned:

- How to initialize and manage Git repositories.
- How to create and manage feature branches.
- How to work with remote repositories.
- How to collaborate using GitHub Pull Requests.
- How to develop project features independently.
- How to identify and resolve merge conflicts.
- How to maintain repositories using `.gitignore`.
- How to organize project documentation using Markdown.
- How to configure Jekyll for static website generation.
- How to configure GitHub Pages.
- How to automate website deployment using GitHub Actions.
- How to manage project versions using Git tags and GitHub Releases.

## 10. Final Release

**Version:** `v1.0.0`

**Release Name:** Pune City Travel Guide – Initial Release

## Release

The Pune City Travel Guide `v1.0.0` release has been published on GitHub.

The release includes the landing page, six tourist attraction pages,
project documentation, Jekyll layout, stylesheet, and Git collaboration
demonstration.

GitHub Release: https://github.com/exelynt-learning-platform/spring-boot-microser-assignment-33601-pratiksha/releases/tag/v1.0.0

## 11. Author

Created as part of the Git and GitHub for Developers learning assignment.

**Project:** Pune City Travel Guide

**Repository:** `spring-boot-microser-assignment-33601-pratiksha`