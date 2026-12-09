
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
- Name field
- Email field with validation
- Message textarea
- Required field validation
- JavaScript form submission handler
- Submission confirmation message

### Pull Request Workflow

- Created feature branch: `feature/contact-page`
- Added `contact.html`
- Opened Pull Request #2 against `pull-requests-collaboration-week1-3054`
- Added a review comment requesting a Message field.
- Addressed the review feedback by adding the Message field.
- Pushed a follow-up commit.

### Pull Request Description

**Summary:**
Added a contact page with name, email and message fields.

**Screenshots:**
Contact page screenshot attached to the Pull Request.

**Testing Notes:**
- Verified the contact page in the browser.
- Tested required field validation.
- Tested email validation.
- Tested the JavaScript submission handler.
- Verified the confirmation message.

### Merge Information

Pull Request: #2

Status: Merged using the repository's available merge option.

Squash merge was not available because the repository settings
did not permit it. Repository administrator permission is required
to enable squash merging.
