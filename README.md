# To-Do List — Layered Java Application

A command-line task manager implementing the 12 user stories in the assignment.
Java 17, Maven, in-memory repositories, layered architecture, constructor injection.

## Requirements
- JDK 17+
- Maven 3.9+

## Run
```bash
mvn clean test
mvn package
java -cp target/classes ir.edu.todo.Main
```
Or run `ir.edu.todo.Main` from an IDE.

## Architecture
- `domain`: entities and value types.
- `repository`: repository contracts and in-memory implementations.
- `service`: use-case logic, validation, authentication and authorization.
- `cli`: command-line interaction; it calls services only.
- `Main`: composition root; creates repositories, services and CLI.

Repositories are injected into services through constructors and interfaces.
Search methods return `Optional`/collections for an empty result; storage failures
are represented by exceptions, so “not found” is not confused with data-access failure.

## Implemented behavior
1. Registration: trimmed unique username, password length >= 8, PBKDF2 hash.
2. Login: verifies credentials; failed login remains guest.
3. Logout: clears session.
4. Create list: trimmed name length 1..40; unique per owner.
5. List lists: ID, name, count of incomplete tasks; empty lists show zero.
6. Delete list: only an actually empty list can be deleted.
7. Add task: title length 1..80, priority LOW/MEDIUM/HIGH, optional date today or later, initially incomplete.
8. View tasks: shows ID/title/priority/due date/status.
9. Edit task: incomplete tasks only; validates all supplied values before mutation; due date can be removed.
10. Toggle status: rejects a request that sets the current status again.
11. Delete task: confirmation is requested in CLI.
12. Overdue tasks: incomplete tasks due before today, ordered by due date then task ID.

All list/task operations enforce ownership. Missing or foreign-owned identifiers are reported as not found.

## Git workflow required by assignment
Create a private/personal GitHub repository. Push `main`, create `develop`, and create a
separate feature branch for each independent stage. Open PRs into `develop`, then merge
`develop` into `main`. Suggested commit messages:
- `init: create layered Maven project`
- `feat: implement account registration and login`
- `feat: add list management use cases`
- `feat: implement task management use cases`
- `test: cover task and account services`
- `docs: add UML sources and project guide`

## UML source files
PlantUML source files are in `docs/uml/`. Render them with PlantUML to PNG/SVG
for inclusion in the final report. Review diagrams against the final code before submission.

## Before submission
Replace placeholders in `report/REPORT_TEMPLATE.md` with your name, student number,
repository URL, screenshots and actual test output. Do not claim tests passed until
you run them locally.

## UML deliverables
The UML source set includes use-case, activity, class, object, component/deployment,
and a sequence diagram for the add-task scenario. The sequence diagram is an optional
bonus in the assignment. Generate image files from the `.puml` sources and verify that
all method names and relationships match the final code before attaching them to the PDF.

## Acceptance-test checklist
| Story | Check |
|---|---|
| 1 | Trimmed unique username; password minimum length; stored value is a salted hash |
| 2 | Valid login succeeds; invalid credentials leave CLI in guest mode |
| 3 | Logout clears the session; protected menu is no longer available |
| 4 | List name is trimmed, 1–40 chars, unique for its owner |
| 5 | Show ID/name/incomplete count; empty list shows zero |
| 6 | Empty list can be deleted; list with any task cannot |
| 7 | Title 1–80 chars; valid priority; due date today or later; starts incomplete |
| 8 | Show task fields; no due date is rendered as “بدون مهلت” |
| 9 | Only incomplete tasks editable; invalid update must not partially mutate task |
| 10 | Reject setting the current status again; remaining count follows status |
| 11 | CLI asks confirmation; cancel preserves task |
| 12 | Only incomplete past-due tasks, sorted by due date then ID |

## Known review points before grading
- Run the full Maven test suite locally; Java compilation alone does not prove JUnit tests pass.
- Add tests for same-date overdue ID ordering, invalid due dates, cross-user list access,
  cancellation in the CLI, and atomic edit rejection.
- Review input validation for status selection in the CLI: only `0` and `1` should be accepted.
- Check the exact five SOLID principles against the instructor's expectations and document
  concrete examples for each; the current design most clearly demonstrates SRP and DIP.
- In-memory storage intentionally resets when the program exits, as required by the brief.
