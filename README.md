# Notes App

Kotlin command-line note keeper for the SETU Software Development Tools labs.

## V2.0
- CRUD for notes, stable note IDs, archive and counting operations.
- JUnit 5 tests for service operations and edge cases.

Build and test: gradlew.bat test (Windows) or ./gradlew test (Linux/macOS).

Course reference: https://tutors.dev/course/sdt-sept-2026
## V3.0
- Report notes by archive status, category and priority.
- Save and load using XML or JSON (JSON is the default).
- Restore IDs after loading to avoid duplicate identifiers.
- Persistence tests use isolated temporary files.

## V4.0
- Lambda-based counting, listing and title/body search.
- Note status and multiple tags.
- Input validation and tests for priority, category, status and tags.
- Paper exercise answers in lab-notes.

## V5.0
- Separate Item and NoteItem models and services.
- Many-to-many links, duplicate prevention, reverse lookup and item reports.
- Save/load all three lists and restore IDs and relationships.
- Tests include the course's exact two-note, two-item restart scenario.

## Lab 09 - Build tooling
- Gradle 9.3 wrapper and JDK 25.
- Run tests: ./gradlew test
- Coverage: ./gradlew jacocoTestReport
- Documentation: ./gradlew dokkaGenerateHtml
- Style: ./gradlew ktlintCheck (use ktlintFormat to format)
- Build the executable JAR: ./gradlew build
- Run: java -jar build/libs/notes-app-5.0.jar

## Lab 10 - Continuous integration
The Build, Test and Report workflow runs on pushes and pull requests to master, and can be launched manually. It produces four separately downloadable artifacts: executable JAR, JUnit HTML report, JaCoCo HTML report and Dokka HTML documentation.

Workflow: .github/workflows/build-test-report.yml
