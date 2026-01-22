# Git Branching Strategy

## Overview

We follow a modified GitFlow strategy with main, develop, and feature branches.

## Branch Types

### 1. Main Branch (main)

- Contains production-ready code
- Protected branch (no direct pushes)
- Only updated via pull requests from develop
- Tag releases with semantic versioning (v1.0.0)

### 2. Development Branch (develop)

- Integration branch for features
- Always deployable to staging
- All feature branches merge here
- Protected branch (requires PR approval)

### 3. Feature Branches (feature/*)

- Created from: `develop`
- Merge to: `develop`
- Naming: `feature/user-authentication`, `feature/lesson-crud`
- Delete after merging
- Should be short-lived (1-3 days)

### 4. Bugfix Branches (bugfix/*)

- Created from: `develop`
- Merge to: `develop`
- Naming: `bugfix/login-error`, `bugfix/progress-tracking`
- For non-critical bug fixes

### 5. Hotfix Branches (hotfix/*)

- Created from: `main`
- Merge to: `main` AND `develop`
- Naming: `hotfix/production-issue`, `hotfix/security-patch`
- For critical production issues

## Workflow

### Creating a Feature

```bash
# Start from latest develop
git checkout develop
git pull origin develop

# Create feature branch
git checkout -b feature/your-feature-name

# Work on feature, commit regularly
git add .
git commit -m "feat: add user registration"

# Push to remote
git push -u origin feature/your-feature-name
```
