# Agent guide

Notes for anyone (human or coding agent) changing or releasing this repository.

## Branches

`publish` is the release branch. Pull requests target `publish`, and releases are tagged on it.

## Release notes

Every release publishes this version's section of `CHANGELOG.md` as the GitHub Release body. The release workflow cuts that section out with `.github/scripts/extract-release-notes.sh` **before anything is published**, and the run fails when the section is missing, empty, or present more than once. There is no fallback text, so a release without notes does not go out.

- Write the section before you tag the release.
- Write user-facing changes only: what someone using the SDK will notice (new features, fixes, behaviour changes, required migrations). Leave out CI, refactoring and test-only changes.
- Use exactly the heading format below. The version in the heading must equal the version being released.
- `.github/scripts/extract-release-notes.sh` is shared by all Flashcat SDK repositories. Keep it byte-identical to the other copies; change it everywhere or not at all.

Heading: `# X.Y.Z / YYYY-MM-DD (Flashcat Release)` (a level-1 heading), added at the top of the file.

Only the part of `CHANGELOG.md` above the first `# ... (Datadog Original)` heading is searched; the upstream history below it is ignored. Keep that marker heading: without it the release fails.

## Releasing

`.github/workflows/publish.yml`:

- **Push a `vX.Y.Z` tag** → builds and uploads the release to Maven Central (it then still has to be published in the Central Portal), and creates the GitHub Release from the `CHANGELOG.md` section with the plugin jars attached.
- **Snapshots** are published only on demand: run the workflow manually on `publish`. Merging into `publish` publishes nothing. A manual run from any other branch is refused, because the build would give it a release version.
