# Mobile Programming — Android labs (Kotlin)

Ten lab assignments from my Mobile Programming course (Jan–Apr 2025), each kept in its own
folder with its **original commit history and dates preserved** (the commits were imported
from the course's private lab repositories).

| Lab | Folder | Topic (from the code) |
|---|---|---|
| 1 | `lab-1/` | Kotlin fundamentals — implement function bodies against provided unit tests (`./gradlew test`) |
| 2 | `lab-2/` | First Android app, UI basics |
| 3 | `lab-3/` | Android UI / activity basics |
| 4 | `lab-4/` | Image loading with Glide |
| 5 | `lab-5/` | Custom painting app with selectable brush colour |
| 6 | `lab-6/` | MVVM with `ViewModel` and coroutines |
| 7 | `lab-7/` | To-do app with Room persistence and `ViewModel` |
| 8 | `lab-8/` | To-do app with REST (Retrofit/OkHttp) plus Room |
| 9 | `lab-9/` | Layered app (data / domain / presentation) with Jetpack Compose, Koin, Retrofit, Room |
| 10 | `lab-10/` | Clean-architecture app (Koin, Retrofit, Room, Navigation, Cucumber UI tests) |

**Provenance.** Several labs started from instructor-provided material: lab 1 supplies the
function signatures and tests, and lab 10 starts from the course's `ma-starter-android`
template (the architecture skeleton and docs are the instructor's; the app code built on top
is mine). Commits by `github-classroom[bot]` in the history are the course's assignment
scaffolding. For safety, lab 10's committed signing keystore and its passwords were removed
from the history; the build now reads `KEYSTORE_PASSWORD` from the environment.
