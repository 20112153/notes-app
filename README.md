# Notes App

A Kotlin console app for keeping track of notes and tasks, built for the SDT labs.

## What it does

- Add, list, update, delete and archive notes.
- Search by title or body and filter by category, priority or archive status.
- Set a status and add tags to a note.
- Create items, mark them complete and link the same item to multiple notes.
- Save and load notes, items and links. JSON is used by default; XML serializers are also included and tested.

## Running it

Requires JDK 25. On Windows, run:

    gradlew.bat build
    java -jar build/libs/notes-app-1.0.jar

On Linux or macOS, use ./gradlew instead of gradlew.bat.

The menu has options 20 and 21 to save and load all data. Option 0 exits the app. Saved files are kept locally, not in Git.

## Tests and reports

    gradlew.bat test
    gradlew.bat jacocoTestReport
    gradlew.bat dokkaGenerateHtml
    gradlew.bat ktlintCheck

The HTML reports are in build/reports and build/dokka/html. The GitHub Actions workflow also builds the JAR and uploads the three reports.

## Versions

| Version | Changes |
| --- | --- |
| V1.0 | Original CRUD app |
| V1.0.1 | Fixes compilation and input handling in the original version |
| V2.0 | JUnit tests, note IDs, archive and count functions |
| V3.0 | List menu, reports and XML/JSON persistence |
| V4.0 | Lambdas, search, status, tags and input validation |
| V5.0 | Items and many-to-many links |
| Labs 09-10 | Gradle tasks, documentation, coverage, linting and GitHub Actions |

The lab exercises are based on the [SDT course](https://tutors.dev/course/sdt-sept-2026). AI assistance was used for implementation, debugging and checking the lab work.