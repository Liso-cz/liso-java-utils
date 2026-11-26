---
sessionId: session-261126-202456-a61z
---

# Requirements

### Overview & Goals
Provide a safe, actionable first-publication path for this Java utility library as a GitHub source repository.

### Scope
- Prepare the repository contents and basic project documentation for public review.
- Validate the Gradle project, create an empty GitHub repository, and push the current project branch.
- Exclude local Mercurial metadata and generated/local files; preserve existing project edits while reviewing the current Git staging state.
- Out of scope: publishing a binary to GitHub Packages or Maven Central; `maven-publish` currently targets only `mavenLocal()`.

### Acceptance Criteria
- The GitHub repository contains only intended project files, a useful `README.md`, and a license selected by the owner.
- Tests pass before the initial push, and the GitHub remote contains the intended branch.

# Technical Design

### Current Implementation
- This is a Java library under `src/main/java/cz/ebrothers/common/utils` with tests under `src/test/java`; `build.gradle.kts` uses the Java, `maven-publish`, JavaFX, and module plugins, configures Java 27, and uses JUnit 5.
- `gradlew` and `gradlew.bat` are present. `settings.gradle.kts` names the project `Liso_cz-java-utils`.
- `.gitignore` excludes Gradle build output and common IDE files but does not exclude `.hg/`. No README, license, or `.github` workflow exists.
- Git is on `master`, has no commits or remote, and has substantial staged and unstaged changes; staged content includes `.hg` metadata. Review rather than discard or blindly recommit these changes.

### Proposed Changes
- Extend `.gitignore` to exclude `.hg/` and ensure generated files and local-only data are not included. Remove Mercurial repository metadata from the Git index while retaining local files, then inspect the complete staged diff before committing.
- Add a root `README.md` describing the library, Java 27 prerequisite, and Gradle wrapper build/test commands. Add a `LICENSE` only after the owner chooses the license terms.
- Run the Gradle tests, create a new empty GitHub repository, and push the reviewed first commit to it. Do not initialize the GitHub remote with a second README or license, since these are prepared locally.
- Example remote setup after creating the repository: `git remote add origin https://github.com/<username>/liso-java-utils.git`; then push the current branch with `git push -u origin master`.

### Risks
- The existing staged state includes local Mercurial metadata and there are unstaged edits; publishing without auditing could expose irrelevant files or omit intended edits.
- Confirm authorization to publish the source and verify no secrets or private data are in the full commit diff before making the GitHub repository public.

# Testing

### Validation Approach
- Run `./gradlew clean test` using a Java 27 JDK, as configured in `build.gradle.kts`.
- Before committing, inspect `git status` and the complete staged diff; confirm `.hg/`, generated output, credentials, and unintended local files are absent.
- After pushing, verify the GitHub page shows the intended branch, source tree, README, and license.

# Delivery Steps

###   Step 1: Prepare the Git snapshot for publication
The Git index contains only reviewed project files and excludes local Mercurial metadata.
- Add `.hg/` to `.gitignore` and remove `.hg/` from the Git index without deleting the local Mercurial directory.
- Review existing staged, unstaged, and untracked changes; preserve intended edits and exclude generated files, secrets, and unrelated local data.
- Inspect the final staged diff rather than using a blanket reset or blindly staging everything.

###   Step 2: Add GitHub-facing project documentation
The project root has a README and an owner-approved license for visitors to the repository.
- Add `README.md` describing the Java utility library, its Java 27 prerequisite, and build/test commands using the Gradle wrapper.
- Add `LICENSE` using terms selected by the project owner; do not assume a license choice.
- Keep GitHub-only source hosting in scope; do not configure a binary publishing destination.

###   Step 3: Validate the project and final commit contents
The Gradle test suite passes and the intended first commit is ready to publish.
- Run `./gradlew clean test` with Java 27 and resolve any failures before publishing.
- Recheck Git status and the complete staged diff for unintended files, `.hg/`, generated output, or sensitive data.
- Create the initial commit from the reviewed snapshot.

###   Step 4: Create the GitHub repository and push
The reviewed project is available in the user's GitHub repository on the intended branch.
- Create an empty GitHub repository named `liso-java-utils` and confirm its public/private visibility; avoid generating another README or license remotely.
- Add the repository URL as `origin` and push the existing `master` branch with upstream tracking, or use `main` if the branch is intentionally renamed first.
- Verify the repository page displays the intended files, README, license, and branch.