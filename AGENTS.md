# Project overview

This is a Kotlin Multiplatform Japanese N5 vocabulary study application.

The intended platform architecture is:

* `sharedLogic`: platform-independent domain and study-session logic shared by all platforms.
* `webApp`: Web UI implemented with Compose Multiplatform.
* `androidApp`: native Android UI implemented with Jetpack Compose.
* `iosApp`: native iOS UI implemented with SwiftUI.
* `sharedUI`: currently not part of the intended platform UI architecture.

Not every platform UI may be implemented yet. The architecture above represents the intended direction of the project.

## Architecture

* `sharedLogic` is the shared source of truth for domain and study logic.
* Android, Web, and iOS intentionally have separate UI implementations.
* Do not move platform UI into `sharedUI` unless explicitly requested.
* Do not duplicate domain, session, or validation logic that already exists in `sharedLogic`.
* Platform-specific presentation logic should remain in the corresponding platform module.
* Existing platform implementations may be used as functional or visual references when implementing another platform.
* Do not modify another platform's implementation when working on a platform-specific feature unless explicitly requested.

## Android

* Android UI is implemented with Jetpack Compose.
* Prefer Material 3 components.
* Keep Android-specific presentation code inside `androidApp`.
* Prefer simple architecture appropriate to the size of the application.
* Do not introduce additional architectural layers, frameworks, or dependencies unless they provide a clear benefit or are explicitly requested.
* Use ViewModels where screen state and lifecycle make them useful; do not create ViewModels solely for architectural symmetry.

## Web

* Web UI is implemented independently from Android and iOS.
* `webApp` may be used as a functional and visual reference for other platforms.
* Preserve existing Web behavior when performing unrelated work.

## iOS

* iOS UI should be implemented natively with SwiftUI.
* iOS should consume domain and study logic from `sharedLogic`.
* Do not recreate shared domain or validation logic in Swift.
* Keep iOS-specific presentation and navigation code inside `iosApp`.
* Do not migrate iOS UI to Compose Multiplatform or `sharedUI` unless explicitly requested.
* When implementing iOS in the future, existing Web and Android versions may be used as functional references without coupling their UI implementations.

## Development workflow

* Prefer small, incremental changes with reviewable diffs.
* Respect the scope given in the current task.
* Do not implement later phases or unrelated improvements unless explicitly requested.
* Before changing architecture or adding a significant dependency, explain why it is necessary.
* Preserve existing behavior unless the task explicitly changes it.
* Do not modify unrelated files.

## Verification

* Prefer targeted build and test tasks over running the entire project build.
* For platform-specific changes, verify the smallest relevant build or test target.
* Run relevant tests after changes when they exist.
* If verification fails, investigate failures caused by the current change before modifying unrelated code.
* Do not declare a task complete if the requested verification is failing.

## Existing project state

* Preserve unrelated local changes.
* Do not modify generated or untracked files unless they are directly required by the task.
* Treat `kotlin-js-store/` and unrelated `gradlew` changes as outside the scope of platform feature work unless explicitly requested.

## Agent behavior

* Inspect existing implementations before introducing new patterns.
* Reuse existing project conventions when they are appropriate.
* Ask for or propose an architectural decision when multiple substantially different approaches are possible instead of silently choosing a large-scope option.
* When the task is ambiguous, prefer the smallest change that satisfies the stated requirement.
* At the end of implementation tasks, summarize the files changed, the reason for each change, and the verification performed.