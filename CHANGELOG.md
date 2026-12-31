# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/), and this project adheres
to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [30.7.0] - 2026-12-31

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 44.6.1 → 44.7.0 (minor)
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 12.3.0 → 12.3.2 (patch)

## [30.6.1] - 2026-12-31

### Changed
- Maven wrapper: use the script-only wrapper of maven-wrapper 3.4.0 without the `maven-wrapper.jar`

## [30.6.0] - 2026-12-30

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 44.6.0 → 44.6.1 (patch)
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 12.2.0 → 12.3.0 (minor)

## [30.5.0] - 2026-12-30

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 44.5.0 → 44.6.0 (minor)

## [30.4.0] - 2026-12-30

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 44.4.0 → 44.5.0 (minor)
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 12.1.0 → 12.2.0 (minor)

## [30.3.0] - 2026-12-29

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 44.3.0 → 44.4.0 (minor)

## [30.2.0] - 2026-12-29

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 44.2.0 → 44.3.0 (minor)

## [30.1.0] - 2026-12-27

### Dependencies
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 12.0.0 → 12.1.0 (minor)

## [30.0.0] - 2026-12-23

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 44.1.0 → 44.2.0 (minor)
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 11.3.0 → 12.0.0 (major)

## [29.0.0] - 2026-12-22

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 43.4.0 → 44.1.0 (major)

## [28.4.0] - 2026-12-20

### Dependencies
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 11.2.0 → 11.3.0 (minor)

## [28.3.0] - 2026-12-18

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 43.3.0 → 43.4.0 (minor)
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 11.1.0 → 11.2.0 (minor)

## [28.2.0] - 2026-12-18

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 43.1.0 → 43.3.0 (minor)

## [28.1.0] - 2026-12-17

### Dependencies
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 11.0.0 → 11.1.0 (minor)

## [28.0.0] - 2026-12-16

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 43.0.0 → 43.1.0 (minor)
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 10.4.0 → 11.0.0 (major)

## [27.0.0] - 2026-12-16

### Changed
- Added the `deferred_message_header` table (migration `V5__create_deferred_message_header.sql`), which is required by jeap-messaging-outbox 19.0.0.

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 42.7.0 → 43.0.0 (major)
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 10.3.0 → 10.4.0 (minor)

## [26.3.0] - 2026-12-13

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 42.6.0 → 42.7.0 (minor)
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 10.2.0 → 10.3.0 (minor)

## [26.2.0] - 2026-12-09

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 42.5.0 → 42.6.0 (minor)
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 10.1.0 → 10.2.0 (minor)

## [26.1.0] - 2026-12-09

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 42.2.0 → 42.5.0 (minor)
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 10.0.0 → 10.1.0 (minor)

## [26.0.0] - 2026-12-06

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 42.0.0 → 42.2.0 (minor)
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 9.27.0 → 10.0.0 (major)
- **org.checkerframework:checker-qual**: 4.4.0 → 4.5.0 (minor)

## [25.0.0] - 2026-12-03

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.46.0 → 42.0.0 (major)
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 9.25.0 → 9.27.0 (minor)

## [24.32.0] - 2026-12-03

### Added
- Plugin API: new startup callback `ArtifactArchivedListener.archivedArtifactTypesDeclared(Set<ArchivedArtifactType>)`,
  invoked once before any message is consumed with all archive types known to the instance (system, name, version and
  reference ID type), from both an `ArchiveTypeProvider` and the configuration. A listener can use it to validate the
  types of the artifacts the instance will archive, e.g. the reference ID types; an exception aborts the startup.
- The method has a no-op default implementation, existing listeners are unaffected.

## [24.31.0] - 2026-12-02

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.45.1 → 41.46.0 (minor)

## [24.30.0] - 2026-12-02

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.44.0 → 41.45.1 (minor)

## [24.29.0] - 2026-12-01

### Security
- `jeap-process-archive-avro-validator`, `jeap-process-archive-type-registry`: removed the unused `com.github.java-json-tools:jackson-coreutils` dependency (and its transitive `msg-simple` and `btf`), which Snyk reports with CVE-2026-86321 (SSRF in `JsonLoader.fromURL`) and for which no fixed version exists. The library was not called anywhere, so the service was not affected.

## [24.28.0] - 2026-11-29

### Dependencies
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 9.24.0 → 9.25.0 (minor)

## [24.27.0] - 2026-11-26

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.42.0 → 41.44.0 (minor)
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 9.23.0 → 9.24.0 (minor)

## [24.26.0] - 2026-11-25

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.41.0 → 41.42.0 (minor)
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 9.22.0 → 9.23.0 (minor)

## [24.25.0] - 2026-11-22

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.39.0 → 41.41.0 (minor)

## [24.24.0] - 2026-11-19

### Dependencies
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 9.20.0 → 9.22.0 (minor)

## [24.23.0] - 2026-11-18

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.37.0 → 41.39.0 (minor)

## [24.22.0] - 2026-11-15

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.36.0 → 41.37.0 (minor)
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 9.19.0 → 9.20.0 (minor)

## [24.21.0] - 2026-11-11

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.34.0 → 41.36.0 (minor)
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 9.18.1 → 9.19.0 (minor)

## [24.20.0] - 2026-11-09

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.29.1 → 41.34.0 (minor)
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 9.18.0 → 9.18.1 (patch)
- **org.checkerframework:checker-qual**: 4.3.1 → 4.4.0 (minor)

## [24.19.3] - 2026-11-01

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.29.0 → 41.29.1 (patch)

## [24.19.2] - 2026-10-29

### Security
- `jeap-process-archive-test-types`: declare `jackson-core` and `jackson-databind` directly so that the parent-managed version is used instead of the version avro 1.12.2 brings in transitively (2.22.1). Fixes the findings reported for jackson 2.22.1: CVE-2026-68497 (SNYK-JAVA-COMFASTERXMLJACKSONCORE-19778370), CVE-2026-89425 (-20059179), CVE-2026-91777 (-20059683), CVE-2026-68498 (-21193287) and CVE-2026-110879, CVE-2026-54512 (-21761837).

## [24.19.1] - 2026-10-29

### Security
- `jeap-process-archive-test-types`: removed the local `avro.version` override (1.12.0) so that the version managed by the parent (1.12.2) is used. Avro 1.12.0 pulled in `jackson-core` / `jackson-databind` 2.17.2 and `commons-lang3` 3.14.0, which Snyk reports with known vulnerabilities (e.g. SNYK-JAVA-COMFASTERXMLJACKSONCORE-17440598, SNYK-JAVA-ORGAPACHECOMMONS-10734078).

## [24.19.0] - 2026-10-28

### Dependencies
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 9.17.0 → 9.18.0 (minor)

## [24.18.0] - 2026-10-28

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.27.0 → 41.29.0 (minor)

## [24.17.0] - 2026-10-27

### Dependencies
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 9.14.0 → 9.17.0 (minor)

## [24.16.0] - 2026-10-27

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.25.0 → 41.27.0 (minor)

## [24.15.0] - 2026-10-27

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.23.0 → 41.25.0 (minor)

## [24.14.0] - 2026-10-25

### Dependencies
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 9.13.0 → 9.14.0 (minor)

## [24.13.0] - 2026-10-21

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.21.0 → 41.23.0 (minor)
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 9.12.0 → 9.13.0 (minor)

## [24.12.0] - 2026-10-18

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.20.0 → 41.21.0 (minor)
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 9.11.0 → 9.12.0 (minor)

## [24.11.0] - 2026-10-14

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.17.1 → 41.20.0 (minor)
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 9.8.0 → 9.11.0 (minor)
- **org.checkerframework:checker-qual**: 4.3.0 → 4.3.1 (patch)

## [24.10.1] - 2026-10-13

### Changed
- Consolidate service documentation, including architecture, storage, diagrams and integration examples, and link shared guidance.

## [24.10.0] - 2026-10-07

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.14.0 → 41.17.1 (minor)

## [24.9.0] - 2026-10-02

### Dependencies
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 9.6.0 → 9.8.0 (minor)
- **org.checkerframework:checker-qual**: 4.2.3 → 4.3.0 (minor)

## [24.8.0] - 2026-10-01

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.13.0 → 41.14.0 (minor)

## [24.7.0] - 2026-10-01

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.10.0 → 41.13.0 (minor)
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 9.5.0 → 9.6.0 (minor)

## [24.6.0] - 2026-09-27

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.9.0 → 41.10.0 (minor)
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 9.4.0 → 9.5.0 (minor)

## [24.5.0] - 2026-09-23

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.7.0 → 41.9.0 (minor)

## [24.4.0] - 2026-09-20

### Dependencies
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 9.3.0 → 9.4.0 (minor)

## [24.3.0] - 2026-09-17

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.5.1 → 41.7.0 (minor)

## [24.2.1] - 2026-09-17

### Removed
- Removed version management for maven-api, maven-plugin-annotations, json-schema-validator, commons-io, jgit, file-management and wiremock from the root pom: the same versions are already managed by `jeap-internal-spring-boot-parent`.
- Dropping the local `json-schema-validator.version` property also stops it from forcing the unrelated `com.github.java-json-tools:json-schema-validator` to a non-existent 3.0.7.
- Removed the redundant `maven-invoker.version`, `maven-plugin-plugin.version`, `maven-plugin-testing-harness.version` and `plexus-xml.version` properties: all repeat values the parent already sets, so the remaining `${...}` references resolve to the same versions from there.
- Removed the explicit versions on `maven-invoker`, `plexus-xml` and `system-stubs-jupiter` in the two maven-plugin modules, plus the now-unused `system-stubs-jupiter.version` property: all resolve to the versions the parent already manages.

## [24.2.0] - 2026-09-17

### Dependencies
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 9.2.0 → 9.3.0 (minor)

## [24.1.0] - 2026-09-16

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.3.0 → 41.5.1 (minor)

## [24.0.0] - 2026-09-15

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 40.11.0 → 41.3.0 (major)
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 8.7.0 → 9.2.0 (major)

## [23.10.0] - 2026-09-09

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 40.9.2 → 40.11.0 (minor)
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 8.6.0 → 8.7.0 (minor)
- **org.eclipse.jgit:org.eclipse.jgit**: 7.7.1.202607240634-r → 7.8.0.202609011348-r (minor)
- **org.apache.maven.plugin-tools:maven-plugin-annotations**: 3.15.2 → 3.16.0 (minor)
- **org.apache.maven.plugins:maven-plugin-plugin**: 3.15.2 → 3.16.0 (minor)
- **org.wiremock.integrations:wiremock-spring-boot-standalone**: 4.2.2 → 4.2.3 (patch)

## [23.9.1] - 2026-09-07

### Added
- Added diagnostic logging for the Kafka factory, listener adapter and effective messaging service name used by dynamically created consumers.
- Added regression coverage for listener-related factory configuration on dynamically created Kafka consumers.

## [23.9.0] - 2026-09-06

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 40.8.0 → 40.9.2 (minor)
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 8.5.0 → 8.6.0 (minor)

## [23.8.0] - 2026-09-03

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 40.7.0 → 40.8.0 (minor)
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 8.4.0 → 8.5.0 (minor)

## [23.7.0] - 2026-09-02

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 40.5.1 → 40.7.0 (minor)
- **org.checkerframework:checker-qual**: 4.2.2 → 4.2.3 (patch)

## [23.6.2] - 2026-09-01

### Fixed
- Fixed programmatically created PAS Kafka consumers not inheriting listener configuration from their factory.

## [23.6.1] - 2026-08-31

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 40.5.0 → 40.5.1 (patch)

## [23.6.0] - 2026-08-30

### Dependencies
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 8.3.1 → 8.4.0 (minor)

## [23.5.0] - 2026-08-28

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 40.4.0 → 40.5.0 (minor)
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 8.3.0 → 8.3.1 (patch)

## [23.4.1] - 2026-08-28

### Fixed
- Exclude both AWS SDK Apache HTTP clients when using the URL connection client.

## [23.4.0] - 2026-08-28

### Dependencies
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 8.2.1 → 8.3.0 (minor)

## [23.3.0] - 2026-08-28

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 40.2.0 → 40.4.0 (minor)
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 8.1.0 → 8.2.1 (minor)

## [23.2.1] - 2026-08-26

### Fixed
- Exclude the AWS SDK Apache 5 HTTP client when using the URL connection client.

## [23.2.0] - 2026-08-26

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 40.1.0 → 40.2.0 (minor)
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 8.0.0 → 8.1.0 (minor)

## [23.1.0] - 2026-08-24

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 40.0.0 → 40.1.0 (minor)

## [23.0.1] - 2026-08-21

### Dependencies
- **com.networknt:json-schema-validator**: 3.0.6 → 3.0.7 (patch)

## [23.0.0] - 2026-08-20

### Changed
- Avro 1.12.2 introduces the Avro class whitelist: Avro only instantiates classes that are explicitly trusted. The
  whitelist is installed by the `AvroClassSecurityAutoConfiguration` of jeap-messaging, no code in this repository
  installs it. Archived Avro objects whose types live outside of `ch.admin` have to be trusted explicitly with
  `jeap.messaging.avro.trusted-packages` or `jeap.messaging.avro.trusted-classes` - see the
  [configuration reference](docs/configuration.md).

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 39.5.0 → 40.0.0 (major), bringing jeap-messaging 18.0.0 and Avro 1.12.2

## [22.0.0] - 2026-08-19

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 39.0.1 → 39.5.0 (minor)
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 6.5.0 → 7.0.0 (major)
- **org.codehaus.plexus:plexus-xml**: 4.1.1 → 4.2.0 (minor)
- **org.apache.avro:avro-maven-plugin**: 1.12.1 → 1.12.2 (patch)

## [21.0.1] - 2026-08-18

### Fixed
- The YAML converter of the backfill REST API is registered on the server-side message converters only. It used to be
  exposed as an `HttpMessageConverter` bean, which put it ahead of the JSON converter in the auto-configured
  `RestClient.Builder` as well. Requests sent with a `RestClient` built from that shared builder without an explicit
  content type were therefore serialized as `application/yaml` instead of `application/json`.

## [21.0.0] - 2026-08-16

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 38.6.0 → 39.0.1 (major)

## [20.6.0] - 2026-08-13

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 38.3.0 → 38.6.0 (minor)

## [20.5.0] - 2026-08-13
### Changed
- update jeap-process-archive-reader from 6.2.0 to 6.5.0
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 38.5.0 → 38.6.0 (minor)

## [20.4.0] - 2026-08-11

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 38.2.0 → 38.3.0 (minor)
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 6.1.0 → 6.2.0 (minor)

## [20.3.0] - 2026-08-10

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 38.1.0 → 38.2.0 (minor)

## [20.2.1] - 2026-08-09

### Dependencies
- **org.checkerframework:checker-qual**: 4.2.1 → 4.2.2 (patch)

## [20.2.0] - 2026-08-06

### Dependencies
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 6.0.1 → 6.1.0 (minor)

## [20.1.0] - 2026-08-05

### Dependencies
- Updated dependencies

## [20.0.1] - 2026-08-04

### Dependencies
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 6.0.0 → 6.0.1 (patch)

## [20.0.0] - 2026-08-02

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 38.0.0 → 38.0.1 (patch)
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 5.3.0 → 6.0.0 (major)

## [19.0.1] - 2026-07-30

### Fixed
- The archive types compiler now fetches the tags of the archive type registry with a Git process pinned to the registry
  repository. Previously the process inherited the working directory of the build and fetched the tags into whatever
  repository enclosed it.

## [19.0.0] - 2026-07-29

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 37.6.0 → 38.0.0 (major)
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 5.2.0 → 5.3.0 (minor)

## [18.4.0] - 2026-07-26

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 37.4.0 → 37.6.0 (minor)
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 5.1.0 → 5.2.0 (minor)
- **org.eclipse.jgit:org.eclipse.jgit**: 7.7.0.202606012155-r → 7.7.1.202607240634-r (patch)

## [18.3.0] - 2026-07-23

### Changed
- Renamed the internal `ProcessArchiveReader` bean from `archiveReader` to `processArchiveReader` to prevent a bean name
  collision with the `archiveReader` bean registered by `ProcessArchiveReaderAutoConfiguration` when
  `jeap-process-archive-reader` is included as a dependency in the same service instance.

## [18.2.0] - 2026-07-23

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 37.2.0 → 37.4.0 (minor)
- **ch.admin.bit.jeap:jeap-opensearch-searchitem-model**: 2.1.0 → 2.3.0 (minor)
- **ch.admin.bit.jeap:jeap-opensearch-searchitem-api**: 2.1.0 → 2.3.0 (minor)
- **ch.admin.bit.jeap:jeap-opensearch-index-type**: 1.8.0 → 1.10.0 (minor)

### Changed
- Removed the `jeap-opensearch-*` from dependency management since they are managed by the parent 

## [18.1.0] - 2026-07-22

### Dependencies
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 5.0.0 → 5.1.0 (minor)

## [18.0.0] - 2026-07-22

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 37.0.0 → 37.2.0 (minor)
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 4.5.0 → 5.0.0 (major)
- **ch.admin.bit.jeap:jeap-opensearch-searchitem-model**: 2.0.0 → 2.1.0 (minor)
- **ch.admin.bit.jeap:jeap-opensearch-searchitem-api**: 2.0.0 → 2.1.0 (minor)
- **ch.admin.bit.jeap:jeap-opensearch-index-type**: 1.7.0 → 1.8.0 (minor)

## [17.2.0] - 2026-07-21

### Dependencies
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 4.4.0 → 4.5.0 (minor)

## [17.1.0] - 2026-07-20

### Changed
- Update to jeap-spring-boot-parent 37.0.0 and use the standalone WireMock Spring Boot integration.

## [17.0.0] - 2026-07-18

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 36.9.0 → 36.10.0 (minor)
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 4.3.0 → 4.4.0 (minor)
- **ch.admin.bit.jeap:jeap-opensearch-searchitem-model**: 1.10.0 → 2.0.0 (major)
- **ch.admin.bit.jeap:jeap-opensearch-searchitem-api**: 1.10.0 → 2.0.0 (major)

## [16.7.0] - 2026-07-17

### Added
- Expose the enabled backfill job endpoints as a dedicated Swagger/OpenAPI group.

## [16.6.0] - 2026-07-15

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 36.7.0 → 36.9.0 (minor)
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 4.2.0 → 4.3.0 (minor)
- **ch.admin.bit.jeap:jeap-opensearch-searchitem-model**: 1.8.0 → 1.10.0 (minor)
- **ch.admin.bit.jeap:jeap-opensearch-searchitem-api**: 1.8.0 → 1.10.0 (minor)
- **ch.admin.bit.jeap:jeap-opensearch-index-type**: 1.5.0 → 1.7.0 (minor)
- **org.wiremock.integrations:wiremock-spring-boot**: 4.2.1 → 4.2.2 (patch)

## [16.5.0] - 2026-07-13

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 36.3.1 → 36.7.0 (minor)
- **ch.admin.bit.jeap:jeap-opensearch-searchitem-model**: 1.5.2 → 1.8.0 (minor)
- **ch.admin.bit.jeap:jeap-opensearch-searchitem-api**: 1.5.2 → 1.8.0 (minor)

## [16.4.0] - 2026-07-08
### Changed
- update jeap-process-archive-reader from 4.1.0 to 4.2.0
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 36.2.0 → 36.3.1 (minor)

## [16.3.0] - 2026-07-08

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 36.2.2 → 36.3.1 (minor)
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 4.0.0 → 4.1.0 (minor)
- **ch.admin.bit.jeap:jeap-opensearch-searchitem-model**: 1.5.1 → 1.5.2 (patch)
- **ch.admin.bit.jeap:jeap-opensearch-searchitem-api**: 1.5.1 → 1.5.2 (patch)
- **com.networknt:json-schema-validator**: 3.0.5 → 3.0.6 (patch)

## [16.2.0] - 2026-07-07

### Added

- Made trunk branch name configurable in jeap-process-archive-type-registry-maven-plugin 

## [16.1.0] - 2026-07-06

### Changed

- Shorten the artifact and event idempotence ID to `<messageType>_<sha256-hex>`, hashing the message idempotence ID
  and the artifact discriminator (system, schema, referenceId, version) to bound the ID length. The ID format changes,
  so messages redelivered across the upgrade are not deduplicated against their pre-upgrade events.

## [16.0.0] - 2026-07-02

### Added

- Support for archiving multiple artifacts per message: multiple archive configurations may now be registered for the
  same message/topic in `messages.json`, each producing one artifact.
- Optional `id` attribute on archive configurations in `messages.json`, mandatory and unique when a message has multiple
  configurations.
- Backfill jobs can target a specific configuration via an optional `config-id` (mandatory when a message has multiple
  remote-data configurations).
- Backfill jobs no longer take a `topic`; the archive configuration is resolved from the `message` (and `config-id`).

### Changed

- **BREAKING**: The artifact and event idempotence ID now includes an artifact discriminator (
  `<messageType>_<messageIdempotenceId>_<system>_<schema>_<referenceId>[_<version>]`). The idempotence ID format and
  length changed; consumers relying on the previous `<messageType>_<messageIdempotenceId>` format or its length must
  adapt.

## [15.0.1] - 2026-07-01

### Fixed

- Add missing `test` scope to the `spring-boot-starter-test` dependency in `jeap-process-archive-remote-data-provider`

## [15.0.0] - 2026-06-30

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 35.11.0 → 36.1.0 (major)
- **ch.admin.bit.jeap:jeap-process-archive-reader**: 3.3.0 → 4.0.0 (major)
- **ch.admin.bit.jeap:jeap-opensearch-index-type**: 0.18.0 → 1.5.0 (major)
- **ch.admin.bit.jeap:jeap-opensearch-searchitem-model**: 0.18.0 → 1.5.0 (major)
- **ch.admin.bit.jeap:jeap-opensearch-searchitem-api**: 0.18.0 → 1.5.0 (major)
- **com.networknt:json-schema-validator**: 3.0.3 → 3.0.5 (patch)
- **org.apache.avro:avro-maven-plugin**: 1.12.0 → 1.12.1 (patch)
- **org.eclipse.jgit:org.eclipse.jgit**: 7.6.0.202603022253-r → 7.7.0.202606012155-r (minor)
- **org.checkerframework:checker-qual**: 3.49.3 → 4.2.0 (major)

## [14.3.0] - 2026-06-24

### Added
-  Added default properties for the pas-backfill-db module

## [14.2.0] - 2026-06-23

### Changed
- Update parent from 35.6.0 to 35.11.0
- update jeap-process-archive-reader from 3.2.0 to 3.3.0

## [14.1.2] - 2026-06-23

### Added
- Add documentation for backfill jobs

### Changed
- Make the backfill reference version optional
- Use collision-safe idempotence ids for backfill commands with optional reference versions

## [14.1.1] - 2026-06-18

### Added
- Add YAML REST report endpoint for persisted backfill jobs

## [14.1.0] - 2026-06-18

### Changed
- The SharedArtifactVersionCreatedEvent produced by the PAS now contains the system and the name of the schema of the data as variant (System_SchemaName)

## [14.0.1] - 2026-06-17

### Added
- Add backfill job command consumer

## [14.0.0] - 2026-06-12

### Added
- Add backfill job submission support
- Add database persistence for backfill jobs and tasks
- Add REST API and Kafka command publishing for backfill job processing

### Changed
- Update project parent/module versions from 13.6.0-SNAPSHOT to 14.0.0-SNAPSHOT

## [13.5.0] - 2026-06-12

### Changed
- Update parent from 35.3.0 to 35.6.0
- update jeap-process-archive-reader from 3.0.0 to 3.2.0

## [13.4.0] - 2026-06-11

### Changed

- Update jeap-opensearch from 0.14.0 to 0.18.0

## [13.3.0] - 2026-06-08

### Changed

- Integrate new standard openSearch API for archive data retrieval

## [13.2.0] - 2026-06-04

### Changed

- Add Rest API for the OpenSearch integration for archive data retrieval

## [13.1.0] - 2026-06-04

### Changed

- Update parent from 35.0.0 to 35.3.0
- update json-schema-validator from 3.0.2 to 3.0.3
- update maven.api from 3.9.12 to 3.9.16
- update maven-plugin-testing-harness 3.5.0 to 3.5.1

## [13.0.0] - 2026-05-28

### Changed

- Official release with spring boot 4

## [11.8.0] - 2026-04-16

### Changed

- Update parent from 33.2.0 to 33.3.0

## [11.7.0] - 2026-04-13

### Changed

- Update parent from 33.1.1 to 33.2.0

## [11.6.0] - 2026-04-09

### Changed

- Update parent from 33.1.0 to 33.1.1

## [11.5.0] - 2026-04-09

### Changed

- Update parent from 33.0.0 to 33.1.0

## [11.4.0] - 2026-04-02

### Changed

- Update parent from 32.0.0 to 33.0.0

## [11.3.0] - 2026-03-31

### Changed

- Update parent from 31.5.0 to 32.0.0

## [11.2.1] - 2026-03-26

### Changed

- Set default for objectStorageProperties.schemaOverwriteAllowed to false, avoiding the storage of duplicate schema
  versions. The avro schema for a certain archive type is immutable.

## [11.2.0] - 2026-03-26

### Changed

- Update parent from 31.4.0 to 31.5.0

## [11.1.1] - 2026-03-24

### Changed

- Test archival condition before extracting process ID from message

## [11.1.0] - 2026-03-23

### Changed

- Update parent from 31.0.0 to 31.4.0

## [11.0.0] - 2026-03-12

### Changed

- Add support for an operation mode without an archive type registry, where archive types are directly defined in the
  PAS configuration. This allows using the PAS without the archive type registry and simplifies the setup for users
  who do not require the registry's features.
- Validation of archive data is no longer strictly required for all content types. If not validator for a content type
  is registered, validation will be skipped. The built-in validator for avro/binary is still always active. This enables
  archival of arbitrary content types without requiring custom validators.

## [10.20.0] - 2026-03-12

### Changed

- Support all message types (events, commands) as archive data triggers/sources

## [10.19.0] - 2026-03-10

### Changed

- Update parent from 30.19.0 to 30.20.0

## [10.18.0] - 2026-03-05

### Changed

- Update parent from 30.18.0 to 30.19.0

## [10.17.0] - 2026-03-02

### Changed

- Update parent from 30.15.0 to 30.18.0

## [10.16.0] - 2026-01-28

### Changed

- Update parent from 30.14.0 to 30.15.0

## [10.15.0] - 2026-01-26

### Changed

- Update parent from 30.8.0 to 30.14.0

## [10.14.0] - 2026-01-15

### Changed

- Update parent from 30.7.0 to 30.8.0
- update org.eclipse.jgit from 7.3.0.202506031305-r to 7.5.0.202512021534-r
- update maven.api from 3.9.10 to 3.9.12
- update maven-plugin-testing-harness from 3.3.0 to 3.5.0
- update wiremock from 3.13.1 to 3.13.2

## [10.13.0] - 2026-01-07

### Changed

- Update parent from 30.6.0 to 30.7.0

## [10.12.0] - 2025-12-23

### Changed

- Update parent from 30.5.0 to 30.6.0

## [10.11.0] - 2025-12-19

### Changed

- Update parent from 30.4.0 to 30.5.0

## [10.10.0] - 2025-12-17

### Changed

- Update parent from 30.3.0 to 30.4.0

## [10.9.0] - 2025-12-16

### Changed

- Update parent from 30.2.0 to 30.3.0

## [10.8.0] - 2025-12-08

### Changed

- Update parent from 30.1.0 to 30.2.0

## [10.7.0] - 2025-12-05

### Changed

- Update parent from 30.0.0 to 30.1.0

## [10.6.0] - 2025-12-03

### Changed

- Update parent from 29.4.0 to 30.0.0

## [10.5.0] - 2025-12-02

### Changed

- Enhance schema storage logic with overwrite checks to prevent accidental overwrites of existing schemas with different
  content
    - Set jeap.processarchive.objectstorage.schema-overwrite-allowed to false to enable this behavior (default is true
      for backward compatibility)

## [10.4.0] - 2025-12-02

### Changed

- Update parent from 29.2.0 to 29.4.0

## [10.3.0] - 2025-11-28

### Changed

- Update parent from 28.3.0 to 29.2.0

## [10.2.1] - 2025-11-28

### Changed

- Update maven-plugin-plugin to 3.15.2 for Java 25 compatibility

## [10.2.0] - 2025-11-24

### Changed

- Deprecate `ReferenceProvider` in plugin API in favor of `ArchiveDataReferenceProvider` (existing implementations continue to work but should migrate).
- Introduce `ArchiveDataReferenceProvider` in plugin API to supply archive data based on the full `Message` instead of just references and wire it into configuration and domain model handling.

## [10.1.0] - 2025-11-14

### Changed

- Update parent from 27.4.0 to 28.3.0

## [10.0.0] - 2025-11-10

### Changed

- Breaking Change: remove webflux support

## [9.5.0] - 2025-10-03

### Changed

- Update parent from 27.3.0 to 27.4.0
- update json-schema-validator from 1.5.8 to 1.5.9

## [9.4.0] - 2025-09-29

### Changed

- Update parent from 27.2.0 to 27.3.0

## [9.3.0] - 2025-09-19

### Changed

- Update parent from 27.1.1 to 27.2.0

## [9.2.0] - 2025-09-11

### Changed

- Update parent from 26.76.0 to 27.1.1

## [9.1.0] - 2025-09-02

### Changed

- Update parent from 26.75.1 to 26.76.0

## [9.0.0] - 2025-08-29

### Changed

- Note that this a major version update! Archive types are no longer retrieved from the archive type registry
  during the buildphase, but rather published as maven artifacts. They can then simply be added as a dependency
  to the PAS and other services. See the updated documentation for details.

## [8.20.0] - 2025-08-26

### Changed

- Update parent from 26.73.0 to 26.74.0

## [8.19.0] - 2025-08-15

### Changed

- Update parent from 26.72.0 to 26.73.0

## [8.18.0] - 2025-08-05

### Changed

- Update parent from 26.71.0 to 26.72.0
- update file-management from 3.0.0 to 3.2.0
- update json-schema-validator from 1.4.0 to 1.5.8
- update org.eclipse.jgit from 6.9.0.202403050737-r to 7.3.0.202506031305-r
- update maven.api from 3.8.8 to 3.9.11
- update maven-plugin-plugin from 3.15.0 to 3.15.1
- remove commons-io from pom.xml
- update wiremock from 3.12.0 to 3.13.1
- update wiremock-spring-boot from 3.7.0 to 3.10.0

## [8.17.0] - 2025-07-25

### Changed

- Update parent from 26.68.0 to 26.71.0

## [8.16.0] - 2025-07-08

### Changed

- Update parent from 26.67.0 to 26.68.0

## [8.15.0] - 2025-07-03

### Changed

- Support for Git token authentication when accessing a remote repository in the archive type registry maven plugins
- Support for using the system's Git installation when accessing a remote repository without a Git token in the archive type registry maven plugins
- Update parent from 26.63.0 to 26.67.0

## [8.14.0] - 2025-07-03

### Changed

- ArtifactArchivedListener supports feature flags
- Update parent from 26.63.0 to 26.66.1

## [8.13.0] - 2025-06-19

### Changed

- Update parent from 26.61.0 to 26.63.0
- Update maven.api.version from 3.8.1 to 3.8.8

## [8.12.0] - 2025-06-17

### Changed

- Update parent from 26.57.0 to 26.61.0

## [8.11.0] - 2025-06-13

### Changed

- Update parent from 26.55.0 to 26.57.0

## [8.10.0] - 2025-06-06

### Changed

- Update parent from 26.43.2 to 26.55.0

## [8.9.0] - 2025-04-15

### Changed

- Update parent from 26.42.0 to 26.43.2

## [8.8.0] - 2025-04-01

### Changed

- Update parent from 26.41.3 to 26.42.0

## [8.7.1] - 2025-04-01

### Changed

- Update parent from 26.35.0 to 26.41.3

## [8.7.0] - 2025-03-07

### Changed

- Configure proxy to work around the issue https://github.com/aws/aws-sdk-java-v2/issues/4728 which is coming with the aws sdk update
- Update parent from 26.33.0 to 26.35.0

## [8.6.0] - 2025-03-06

### Changed

- Update parent from 26.31.0 to 26.33.0

## [8.5.0] - 2025-03-05

### Changed

- Update parent from 26.24.2 to 26.31.0

## [8.4.0] - 2025-02-14

### Changed

- Prepare repository for Open Source distribution

## [8.3.0] - 2025-02-13

### Changed

- Update parent from 26.23.0 to 26.24.2
- Disable license plugins for service instances

## [8.2.1] - 2025-02-12

### Changed

- Configured the javadoc plugin in the instance module to not fail on errors in javadoc comments.

## [8.2.0] - 2025-02-10

### Changed

- Update parent from 26.22.3 to 26.23.0

## [8.1.0] - 2025-01-15

### Changed

- Added the module jeap-process-archive-service-instance which will instantiate a PAS instance when used as parent project.

## [8.0.0] - 2025-01-10

### Changed

- At startup, the PAS validates contracts against the template to ensure that all necessary contracts are present. Otherwise, the startup will fail.

## [7.12.0] - 2024-12-20

### Changed

- Update parent from 26.21.1 to 26.22.2

## [7.11.1] - 2024-12-20

### Changed

- Remove arden-file dependency

## [7.11.0] - 2024-12-19

### Changed

- Update parent from 26.5.0 to 26.21.1

## [7.10.0] - 2024-10-31

### Changed

- Update parent from 26.4.0 to 26.5.0

## [7.9.1] - 2024-10-22

### Changed

- Update maven.api.version to 3.8.1 (CVE-2021-26291)
- Update commons-io to 2.14 (CVE-2024-47554)

## [7.9.0] - 2024-10-17

### Changed

- Update parent from 26.3.0 to 26.4.0

## [7.8.0] - 2024-09-20

### Changed

- Update parent from 26.0.0 to 26.3.0

## [7.7.0] - 2024-09-13

### Changed

- Add hashReferenceId to HashProvider interface

## [7.6.0] - 2024-09-06

### Changed

- Update parent from 25.4.0 to 26.0.0

## [7.5.0] - 2024-08-22

### Changed

- Update parent from 25.1.0 to 25.4.0

## [7.4.1] - 2024-07-24

### Changed

- Use env var AWS_REGION for S3 client if set

## [7.4.0] - 2024-07-16

### Changed

- Update parent from 23.16.0 to 24.5.0, which includes upgrade to Spring Boot 3.3.1.

## [7.3.0] - 2024-05-06

### Changed

- Update parent from 23.12.0 to 23.16.0
- Add a correlationProvider interface in order to implement how the processId is read from the received message

## [7.2.0] - 2024-03-28

### Changed

- Support conditional archival of data

## [7.1.0] - 2024-03-28

### Changed

- Update parent from 23.10.5 to 23.12.0

## [7.0.0] - 2024-03-22

### Changed

- Produce SharedArchivedArtifactVersionCreatedEvent in PAS
- Update parent to 23.10.5

## [6.10.1] - 2024-03-11

### Changed

- Update parent to 23.10.4 (latest jeap-crypto version with some configuration improvements)

## [6.10.0] - 2024-03-05

### Changed

- Support encryption of archive data by reference an encryption key by its name. This makes the PAS encryption
  KMS-agnostic and no longer Vault-specific.

## [6.9.0] - 2024-03-04

### Changed

- Avro-Maven-Plugin: the property enableDecimalLogicalType of avro compiler is configurable

## [6.8.0] - 2024-02-27

### Changed

- Upgraded jeap parent from 23.0.0 to 23.6.1 
- Switched from WebClient to RestClient and removed webflux and reactor dependencies.

## [6.7.0] - 2024-02-21

### Changed

- Add compatibilityMode to archive type versions in descriptor
- Validate compatibility of avro schemas between versions

## [6.6.0] - 2024-02-01

### Changed

- Update parent from 22.5.0 to 23.0.0
- Remove support for v1 messaging contracts

## [6.5.0] - 2024-01-25

### Changed

- Update parent from 22.2.3 to 22.5.0

## [6.4.0] - 2024-01-23

### Changed

- Update parent from 22.1.0 to 22.2.3

## [6.3.1] - 2024-01-17

### Changed

- Make ObjectLockMode configurable

## [6.3.0] - 2024-01-16

### Changed

- Update parent from 22.0.0 to 22.1.0

## [6.2.2] - 2024-01-12

### Fixed

- Make TimedS3Client compatible with AWS S3
 
## [6.2.1] - 2024-01-10

### Fixed

- Improve error handling in case no lifecycle policies are present on bucket

## [6.2.0] - 2024-01-09

### Changed

- Update parent from 21.2.0 to 21.3.3 (no bootstrap)
- add multi cluster support for events defined in event configuration

## [6.1.2] - 2023-12-22

### Changed

- Explicitly excluding apache client 

## [6.1.1] - 2023-12-21

### Changed

- Changing jeap-process-archive-adapter-objectstorage to use url-connection-client instead of apache http client

## [6.1.0] - 2023-12-15

### Changed

- Update parent from 21.0.0 to 21.2.0

## [6.0.1] - 2023-12-07

### Changed

- Support optional archiving of data by allowing null return values in ReferenceProvider

## [6.0.0] - 2023-11-21

### Changed

- upgrade to jeap-parent 21.0.0 with multi-cluster support in jeap-messaging

## [5.1.0] - 2023-11-10

### Changed

- Update parent from 20.0.0 to 20.10.1
- S3 region is configurable 
- S3 credentials (accessKey, secretKey) are now optional: if not configured, the default aws credentials are used

## [5.0.0] - 2023-08-16

### Changed

- Update to Spring Boot 3

## [4.16.0] - 2023-08-09

### Changed

- Update parent from 19.16.1 to 19.17.0

## [4.15.1] - 2023-08-08

### Fixed

- Removed non-working startup object storage connection check

## [4.15.0] - 2023-08-08

### Changed

- Update parent from 19.15.0 to 19.16.1

## [4.14.0] - 2023-07-12

### Changed

- Update to AWS SDK v2
- Update parent to 19.15.0

## [4.13.0] - 2023-06-22

### Changed

- Update parent to 19.13.0

## [4.12.0] - 2023-05-30

### Changed

- Update parent from 19.10.1 to 19.12.1

## [4.11.0] - 2023-04-21

### Changed

- Update parent from 19.7.1 to 19.10.1

## [4.10.0] - 2023-03-24

### Changed

- Change default prefix mode to DAY
- Add histogram metrics for S3 timers

## [4.9.0] - 2023-03-20

### Changed

- Update parent from 19.5.1 to 19.6.0
- Configure new timed metrics to analyze performance

## [4.8.0] - 2023-03-16

### Changed

- Update parent from 19.2.0 to 19.5.1
- Integration of jeap-crypto to encrypt the archive data

## [4.7.0] - 2023-02-21

### Changed

- Update parent from 18.6.1 to 19.2.0

## [4.6.1] - 2022-12-08

### Changed

- Update parent from 18.5.0 to 18.6.1
- Set the event version from contract file to validate the consumer contracts

## [4.6.0] - 2022-11-28

### Changed

- Update parent from 18.2.0 to 18.5.0

## [4.5.0] - 2022-10-31

### Changed

- Update parent from 18.0.0 to 18.2.0
- Added option to directly set non-proxy hosts on connections to the S3 storage.
- IdempotenceId of ArchiveArtifact is the name of the event concatenated with the idempotenceId of event

## [4.4.0] - 2022-10-06

### Changed

- Update parent from 17.3.0 to 18.0.0 (spring boot 2.7)

## [4.3.0] - 2022-09-21

### Changed

- Update parent from 17.2.2 to 17.3.0

## [4.2.0] - 2022-09-21

### Changed
- Archived objects are now locked in S3 in 'compliance' mode for the duration specified by the expiration days number of the corresponding archive type.

## [4.1.0] - 2022-09-13

### Changed
- Update parent from 16.0.1 to 17.2.2
- Remove component scan of jeap messaging and import kafka configurations separately in integration tests

## [4.0.0] - 2022-06-23

### Changed

- Added referenceIdType in artifactSchema
- Added referenceIdType in hash provider interface
- Moved ArchiveDataSchema from domain to plugin-api module

## [3.1.1] - 2022-06-03

### Fixed

- Fixed default lifecycle phase binding of ArchiveTypeDefinitionDownloadMojo

## [3.1.0] - 2022-06-02

### Added

- Compute name of storage object using the reference ID hash by default

## [3.0.0] - 2022-05-30

### Added

- Support lifecycle policies for object expirations (archive data time-to-live) in S3 and archive type descriptor

## [2.0.1] - 2022-05-16

### Changed

- Updated to jeap-parent 15.11.1 with jeap-messaging 3.7.1 (automated message version attribute value), no functional
  changes

## [2.0.0] - 2022-03-02

### Changed

- The process archive service no longer sets the 'javax.net.ssl.trustStore' property to the 'truststore.jks' resource on start-up.
  Therefore, you now will have to define the truststore for SSL connections yourself in your error handling service instance. For
  microservices in Cloudfoundry you can do this e.g. in the Cloudfoundry manifest file.
- Upgraded to jeap-spring-boot-parent 15.5.1.

## [1.7.1] - 2021-12-23

### Changed

- update to jeap-spring-boot-parent 15.2.0 (spring boot 2.6.2)

## [1.7.0] - 2021-12-02

### Added

- HTTP Converter for avro

## [1.6.2] - 2021-12-01

### Fixed

- Invalid javadoc in geneated avro records

## [1.6.1] - 2021-12-01

### Changed

- Require specific name for archive-types.json to avoid clash with registry plugin

## [1.6.0] - 2021-11-30

### Added

- Avro schema validation against archive type definition from registry

### Changed

- Schema version changed to integer

## [1.5.0] - 2021-11-30

### Added

- Added archive type registry validator maven plugin
- Added archive type avro maven plugin
- Added system to ArchiveData

## [1.4.1] - 2021-08-11

### Fixed

- Fixed default configuration of http timeout and Kafka polling.

## [1.4.0] - 2021-07-23

### Added

- Added support for versioned artifacts.

## [1.3.0] - 2021-07-09

### Changed

- Upgraded to jeap-spring-boot-parent 14.2.0 (optimized kafka config defaults)

## [1.2.2] - 2021-06-23

### Changed

- Upgraded to jeap-spring-boot-parent 14.0.4 (spring boot 2.5.1).

## [1.2.1] - 2021-06-15

### Fixed

- Setting truststore on startup to resource named 'truststore.jks'.

## [1.2.0] - 2021-06-11

### Changed

- Removed ignored configuration option 'retentionPeriod' from domain archive event configurations.
- The 'referenceId' path parameter in the URI used to fetch archive data is no longer just added to the end of the URI
  specified in the configuration. Instead the configured URI now has to specify a path template containing a single path
  parameter for the 'referenceId'.
- Trying to prevent archive data from getting overwritten.

## [1.1.1] - 2021-06-10

### Fixed

- Removed incorrectly present spring-boot-maven-ch.admin.bit.jeap.messaging.avro.plugin from pom.

## [1.1.0] - 2021-06-07

### Added

- Notify listener on new archived artifacts
- Read metadata/attributes from remote data provider
- Archiving artifacts to object storage.

## [1.0.0] - 2021-05-19

### Added

- Initial version
