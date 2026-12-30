# MANTRA — Planning Stage 02: Reference Application Research

## Background Verification

Mantra is an open-source Android-first comic and novel reader with the tagline "Stories without boundaries."



Stage 01 established the complete canonical user requirements, initial requirements matrix, repository infrastructure, planning roadmap and permanent agent protocol.



Read AGENTS.md, USER_REQUIREMENTS.md, PRODUCT_SPEC.md, REQUIREMENTS_MATRIX.md and the planning roadmap, progress and state files.



Verify that Stage 01 actually exists and satisfies its completion criteria. Do not repeat completed work. Record missing prerequisites or inconsistencies.



Preserve this complete prompt under docs/planning/prompts/ and register the active stage before substantial research.

## Research Objectives

Inspect relevant portions of:

- Zangetsu: [https://github.com/Spyou/Zangetsu](https://github.com/Spyou/Zangetsu)
- Exquisive: [https://exquisive-mun.vercel.app/](https://exquisive-mun.vercel.app/)
- Kotatsu Reader.
- Kotatsu-Redo.
- Mangayomi.

Locate authoritative repositories and documentation for references without supplied URLs. Verify project identities rather than assuming similarly named projects are identical.

### Zangetsu

Inventory its actual features, navigation, Discovery/Home layouts, menus, media details pages, UI components, animations, readers, settings, gestures, accessibility and quality-of-life features.



Identify relevant implementation files and architectural patterns.

### Exquisive

Identify actual fonts, typography, color schemes, design tokens, visual hierarchy, component styling and design direction.



Inspect relevant stylesheets and assets rather than guessing from appearance.



Verify whether fonts and other relevant assets can legally be reused and identify appropriate alternatives if necessary.

### Kotatsu Reader and Kotatsu-Redo

Investigate reader functionality, customization, navigation, gestures, chapter management and source comparison.



Inspect Kotatsu-Redo's actual downloading implementation, including:

- Persistent queues and state transitions.
- Download concurrency and scheduling.
- Storage layouts and metadata.
- Resumability, retries and cancellation.
- Duplicate prevention.
- Failure and interruption recovery.
- Offline reading behavior.
- Source ranking and relative chapter counts.

Mantra should reproduce the relevant functional behavior and reliability as closely as technically and legally possible.

### Mangayomi

Investigate extension architecture, supported media types, extension management, interoperability, reader functionality and backup formats.

### Cross-Application Research

Identify actual backup formats, relevant dependencies, compatible data structures, architectural patterns, licenses and implementation constraints.



Inventory smaller features rather than restricting research to prominent functionality.



Mantra must achieve or exceed the combined relevant feature coverage of these applications, except where conflicting with explicit user requirements.



Distinguish reusable patterns from code or assets requiring specific licensing obligations.

## Required Outputs

Create structured research documents under docs/planning/research/, containing:

- Verified application feature inventories with stable IDs.
- Design and animation findings.
- Reader and downloading architecture findings.
- Extension and interoperability findings.
- Backup format and migration findings.
- Licensing and reuse constraints.
- References to relevant source files, documentation and inspected revisions.
- Unverified findings and remaining research gaps.

Merge inherited relevant features into PRODUCT_SPEC.md and REQUIREMENTS_MATRIX.md without modifying or weakening USER_REQUIREMENTS.md.



Distinguish observed behavior from inferred behavior. Do not invent functionality or claim to have inspected inaccessible files.

## Resource Management

Inspect targeted files and directories rather than entire repositories indiscriminately.



Research one application at a time and persist findings immediately.



Limit repeated exploration. Later stages must reuse these findings instead of conducting identical research again.



If necessary, stop after an application-specific checkpoint and provide an exact continuation command. Preserve sufficient context for continuation in another conversation.



Do not perform official provider research, finalize the technology stack or implement application code.



Update planning progress and state, report research coverage and remaining gaps, then stop.



Do not begin Stage 03.
