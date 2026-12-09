# Recipe Collection

## Project Overview

This project is a collection of simple and easy-to-follow recipes organized in Markdown files.

Each recipe includes:
- Recipe name
- Ingredients required
- Step-by-step cooking instructions

## Available Recipes

- Vegetable Pulao
- Paneer Butter Masala

The project also demonstrates Git and GitHub workflows, including branching, SSH authentication, remote repository configuration, cloning, pushing, and pulling changes between two local folders.

## SSH Key Setup

SSH authentication was configured to securely connect the local Git repository with GitHub.

### Steps followed

1. Generated an SSH key using:

   ```bash
   ssh-keygen -t ed25519 -C "pratikshafate@gmail.com"
   ```

2. Located the public key in:

   ```text
   C:\Users\sfate\.ssh\id_ed25519.pub
   ```

3. Copied the public key and added it to GitHub under Settings → SSH and GPG keys → New SSH key.

4. Verified SSH authentication using:

   ```bash
   ssh -T git@github.com
   ```

5. Successful authentication confirmation:

   ```text
   Hi pratikshafate! You've successfully authenticated, but GitHub does not provide shell access.
   ```

6. Configured the GitHub remote using the SSH URL.

### SSH Remote Verification

```bash
git remote -v

origin  git@github.com:exelynt-learning-platform/spring-boot-microser-assignment-33601-pratiksha.git (fetch)
origin  git@github.com:exelynt-learning-platform/spring-boot-microser-assignment-33601-pratiksha.git (push)

```

The remote uses SSH for both fetch and push operations.


## Git Commit and Push History

The following clear commit messages were used during the assignment:

| Commit message | Description |
|---|---|
| Add paneer butter masala recipe | Added a new recipe from the second cloned repository |
| Document GitHub remote configuration | Documented GitHub remote configuration |

### Push Confirmation

The paneer butter masala recipe was committed and pushed successfully from the second cloned repository.

Commit: `77a103f`

Feature branch:

`github-remote-repositories-week1-3054`

Push command:

```bash
git push origin github-remote-repositories-week1-3054
```

GitHub confirmed the successful push:

```text
ea37357..77a103f
github-remote-repositories-week1-3054 -> github-remote-repositories-week1-3054
```


## Pull Changes into Original Repository

After adding and pushing the new recipe from the second cloned repository (`recipes-second`), the latest changes were pulled into the original repository (`recipes`).

### Pull command

```bash
git pull origin github-remote-repositories-week1-3054
```

### Pull result

From github.com:exelynt-learning-platform/spring-boot-microser-assignment-33601-pratiksha
 * branch            github-remote-repositories-week1-3054 -> FETCH_HEAD
Already up to date.

The new `paneer-butter-masala.md` recipe was verified in the original repository after pulling the changes.