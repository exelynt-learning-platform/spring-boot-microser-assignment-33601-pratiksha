
# My Recipe Collection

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



## Contact Page

Added a Contact Us page to the recipe project.

### Features
- Name input field
- Email input field with email validation
- Message textarea
- Required field validation
- JavaScript form submission handler
- Submission confirmation message

### Pull Request Workflow

1. Created the feature branch `feature/contact-page`.
2. Added `contact.html`.
3. Committed and pushed the contact page.
4. Opened a Pull Request against `main`.

### Pull Request Description

**Summary:**
Added a contact page with name, email and message fields.

**Screenshots:**
A screenshot of the contact page was included in the Pull Request.

**Testing Notes:**
- Verified the contact page in a browser.
- Checked required field validation.
- Checked email field validation.
- Tested the JavaScript submission handler.
- Verified the confirmation message.

### Code Review

A review comment requested adding a Message field to the contact form.

Addressed the review feedback by:
- Adding the Message textarea.
- Making the Message field required.
- Updating the form submission handler.

### Merge Process

- Follow-up commit pushed to the feature branch.
- Squash merge requested as part of the assignment.
- Squash merge availability depends on repository settings.
- Feature branch to be deleted after merging.
