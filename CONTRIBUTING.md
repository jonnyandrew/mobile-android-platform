# Contributing

## Adding a feature

When adding a new feature that may be adopted independently of existing features, create a new 
project within this monorepo to be published as a self-contained library.

Each project in this repository should have its own README.

## Updating build configuration

Don't repeat configuration in Gradle scripts. Aim to keep Gradle scripts as minimal as possible,
by applying common conventions using reusable Gradle plugins.

