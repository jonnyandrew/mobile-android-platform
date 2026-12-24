# Decision 001: Organise libraries as a monorepo with a Gradle composite build

## Summary

This repository holds a set of libraries and tools for Android and Kotlin development.

It's organised as a monorepo with each library being an independent Gradle project. The projects
can additionally be built together as a multi-project Gradle build (composite build).

## Options considered

### Each library in a separate repository 

This is already the setup for libraries such as Design System and Secure Store.

Discounted because the overhead of creating and working in new repositories is too high for smaller
utilities.

### All libraries in a single repository in a single Gradle project

All libraries are subprojects (Gradle modules) within a single root Gradle project.

This is already the setup for the libraries within projects such as CRI Orchestrator SDK.

Discounted because the performance overhead of developing a large multi-module project is too high.

### All libraries in a single repository in separate Gradle projects (and composite build) (chosen)

All libraries have their own Gradle project that can be built independently.

All libraries can also be built together in a single composite build.

From the [Gradle documentation]:

> When to Use Composite Builds
> 
> [...]
> 
> Organizing large codebases: Composite builds let you split a large codebase into independent builds that can each be opened and worked on in isolation (for example, in the IDE), while still being buildable together as a whole. This is a common approach in monorepo setups.

Selected as a way to experiment with scaling a monorepo, with code that is low risk.

## Decision

Keep small libraries in this repository in separate Gradle projects.

Aim for high reuse of build logic through `mobile-android-pipelines` and a local `build-logic`
module.

Aim for compatibility between libraries in this repository through shared version catalogue and
composite build.

[Gradle documentation]: https://docs.gradle.org/9.9.4/userguide/composite_builds.html#composite_build_use_cases