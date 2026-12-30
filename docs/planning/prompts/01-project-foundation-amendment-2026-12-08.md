# MANTRA — Planning Stage 01: Project Foundation and Canonical Requirements

## 1. Role, Objective and AI Workflow

Act as Mantra's principal software architect, product designer, research engineer and technical planner.

**Application:** Mantra
**Tagline:** Stories without boundaries.
**Distribution:** Public, open-source application.

You are GPT-6.2 Sol operating at Max reasoning effort. Your responsibility is to comprehensively research, architect, design, specify and validate Mantra, then produce implementation-ready development plans.

Subsequent implementation will be performed by GPT-6.2 Sol or GPT-6.2 Astra at individually recommended reasoning efforts.

You must define WHAT to build, HOW it works, HOW it looks, WHY the approach is appropriate, and HOW it interacts with every dependent system.

Resolve significant technical and product decisions during planning rather than forcing implementation agents to independently redesign the application.

**Planning and implementation are separate. Do not implement application code, install application dependencies or begin development.**

Use extensive authoritative, up-to-date research wherever necessary. Evaluate competing approaches objectively, challenge your assumptions, identify overlooked requirements and anticipate architectural conflicts.

Prioritize engineering quality per unit of available usage. The user operates under ChatGPT Plus usage constraints. Avoid unnecessary research, repetition, overengineering and token expenditure, but never sacrifice specification quality or functionality merely to conserve usage.

## 2. Authoritative Product Requirements

Preserve every requirement below in `docs/planning/USER_REQUIREMENTS.md`.

This document is the authoritative baseline against which subsequent research, architecture, design, implementation plans and completed functionality must be verified.

### 2.1 Reference Applications

- **Zangetsu:** https://github.com/Spyou/Zangetsu — animations, UI elements, menus, navigation, Discovery, media details, reader functionality and general features.
- **Exquisive:** https://exquisive-mun.vercel.app/ — actual fonts, typography and color schemes.
- **Kotatsu-Redo:** Downloading implementation, reliability, chapter management and relative source comparison.
- **Kotatsu Reader:** Reader functionality, customization, gestures and quality-of-life features.
- **Mangayomi:** Extension architecture, functionality, interoperability and backup migration.

Mantra must achieve or exceed their combined relevant feature coverage, including smaller features and quality-of-life functionality, except where explicitly conflicting with Mantra's requirements.

Investigate actual implementations rather than relying exclusively on promotional descriptions.

Respect applicable licenses, intellectual property and asset permissions. Mantra must retain its own distinctive identity rather than feel like a reskinned clone.

### 2.2 Platforms and Compatibility

Android is the immediate implementation target.

Required distributions:

- arm64-v8a APK.
- armeabi-v7a APK.
- Universal APK.

Support the widest practical range of Android versions, screen sizes and hardware configurations, including older 32-bit devices and devices without Google Play Services wherever feasible.

Determine the lowest defensible Android version based on functionality, dependency compatibility, security and performance.

Future expansion may include Windows, Linux, macOS, iOS and iPadOS.

Keep platform-independent specifications, portable data contracts and reusable domain logic separate from Android-specific implementation and planning.

Future platforms must be able to interoperate with existing Mantra installations without fundamental architectural rewrites.

Do not introduce unnecessary cross-platform frameworks or abstractions at the expense of Android performance.

### 2.3 Extreme Performance and Resource Efficiency

Mantra must be exceptionally fast, lightweight and responsive, even on extremely weak, outdated, low-memory hardware.

Treat severely resource-constrained devices as primary development targets, not secondary compatibility targets.

Optimize:

- Cold and warm startup.
- Idle and active RAM consumption.
- CPU and GPU utilization.
- Installation and APK size.
- Frame timing, scrolling and interaction responsiveness.
- Image decoding and rendering.
- Database queries and large collections.
- Reader engines and chapter navigation.
- Downloads and background activity.
- Battery consumption.
- Storage and cache usage.
- Network requests and transferred data.
- Cloud synchronization.
- Process recovery and low-memory behavior.

Define measurable performance budgets, representative low-end device profiles, reproducible benchmarks and regression thresholds.

Use adaptive rendering, bounded memory allocation, efficient caching, lazy initialization, virtualization, controlled concurrency and incremental operations.

Reduce expensive visual effects and resource consumption when necessary without unnecessarily sacrificing functionality or visual quality.

Optimize throughout development rather than postponing optimization until completion.

Avoid heavyweight runtimes, unnecessary dependencies, redundant processing, excessive background services and speculative abstractions.

Maintain offline-first behavior, modularity, security, reliability, crash recovery and maintainability.

Do not require a proprietary backend or user-hosted synchronization server.

### 2.4 Media Categories

Mantra has two primary categories:

- **Comics:** Manga, manhwa, manhua, comics and webtoons.
- **Novels:** Novels, web novels, books and ebooks.

Unless explicitly inapplicable, all relevant features must work for both categories.

### 2.5 Discovery and Canonical Media Identities

Discovery should resemble Zangetsu's Home page, but its content must originate exclusively from extensions and official providers explicitly enabled by the user.

Aggregate content into a unified catalog.

For example, if Atsumaru and Weeb Central both contain Dungeon Reset, display one canonical title rather than duplicate cards. Titles available exclusively from one source must remain discoverable.

Define reliable:

- Canonical media identities.
- Cross-source mappings.
- Title normalization and aliases.
- Metadata reconciliation.
- Language, translation and edition distinctions.
- Deduplication.
- Incorrect-merge prevention and user corrections.

Discovery, search, library, tracking, progress, statistics and synchronization should operate on canonical titles rather than treating every source listing as a separate title.

### 2.6 Metadata and Reading Source Selection

Provide a default metadata source selector specifically within Extensions settings.

Media details must display the synopsis, cover and other metadata from the selected default source wherever available, with appropriate fallback behavior.

The media details page should resemble Zangetsu's in relevant functionality and layout while retaining Mantra's identity.

When the Read button is pressed for the first time:

- Display every compatible source containing the title.
- Rank sources by available unique chapter count.
- Place the highest-coverage source first with a star beside it.
- Display relative chapter deficits beside remaining sources, such as -1 or -2, following Kotatsu-Redo's approach.
- Persist the user's selection as the preferred reading source for that specific title.

Keep metadata source preference independent from reading source preference.

During continuous reading and scrolling, detect missing intermediate chapters rather than silently skipping them.

For example, if Chapters 21, 22 and 23 are absent from the preferred source, present an inline prompt at the relevant chapter boundary:

"Chapter 21 is missing. Load from another source?"

Allow the user to choose an alternative compatible source and continue reading with minimal disruption.

A temporary chapter-level substitution must not automatically overwrite the title's permanent preferred source.

Preserve reading continuity and progress while handling volumes, decimals, special chapters, translations, editions and inconsistent chapter numbering.

Apply equivalent functionality to Comics and Novels.

### 2.7 Extension Architecture

Provide secure and extensible extension installation, configuration, management, enabling, disabling, updating and removal.

Support compatibility with established extension ecosystems wherever technically and legally feasible.

Define appropriate isolation, permissions, resource limits, versioning, credential protection and failure recovery.

Extensions must not compromise unrelated application data, official provider accounts or application integrity.

### 2.8 Official Sources

Provide a dedicated searchable Official Sources section where users can discover legitimate free and paid content providers and authenticate with their existing accounts wherever supported.

Support manga, manhwa, manhua, comics, webtoons, novels, web novels, books and ebooks.

**Coverage of the 50 most widely used official providers is a mandatory launch objective. Treat it as a non-negotiable product priority within legitimate technical and legal constraints.**

Identify these providers using credible popularity, readership, regional availability and market relevance information.

Do not arbitrarily replace major providers with easier but less relevant alternatives.

The broader product objective is a searchable directory of hundreds of verified official providers, including paid platforms, with an extensible architecture supporting additional integrations.

Distinguish the mandatory Top 50 launch coverage from the broader catalog and integration rollout. Do not reduce the broader objective to an empty provider framework.

Support legitimate authentication, subscriptions, purchased content, catalog browsing, search, reading and permitted downloading.

Prioritize authorized native integrations through official APIs and SDKs.

Where native integration is unavailable, provide the closest permitted alternative, such as supported official reader access or deep linking.

Do not silently omit providers, fabricate integrations, bypass DRM, circumvent paywalls or violate access controls.

Maintain a provider compatibility matrix distinguishing full native integration, partial integration and external access.

Do not represent external access as native reading functionality.

### 2.9 Readers and Local Content

Achieve or exceed the combined relevant reader functionality of Zangetsu and Kotatsu Reader.

Include all relevant:

- Comic and novel reading modes.
- Gestures and navigation.
- Reader customization.
- Typography controls.
- Accessibility features.
- Bookmarks.
- Reading progress restoration.
- Preloading.
- Offline reading.
- Smaller settings and quality-of-life functionality identified during research.

Support imported local content and relevant formats, including:

CBZ, CBR, CB7, EPUB, PDF, TXT, MOBI and AZW3, wherever technically feasible and legally accessible.

Reader engines must efficiently handle large chapters, lengthy novels and high-resolution images on weak hardware.

Do not display publication dates beneath chapter names.

### 2.10 Downloads

Investigate Kotatsu-Redo's actual downloading implementation.

Reproduce its downloading logic, functional behavior, architecture and reliability as closely as technically and legally possible.

Do not substitute a simplistic generic downloader.

Support:

- Long-pressing chapter names or numbers to download.
- Individual chapter downloads.
- Multiple chapter downloads.
- Entire-title downloads.
- Persistent queues.
- Resumability.
- Retries and cancellation.
- Failure and interruption recovery.
- Recovery after application termination or device restart.
- Efficient download concurrency.
- Duplicate prevention.
- Storage validation and management.
- Reliable offline reading.
- A dedicated Downloads page.

Downloads must work for both Comics and Novels wherever applicable.

### 2.11 Library, Tracking and Favorites

Mantra itself is intended to be the complete tracker-cum-reader.

Do not integrate external tracking services.

Provide five reading categories:

- Plan to Read.
- Reading.
- On Hold.
- Completed.
- Dropped.

A canonical title may belong to only one category at a time.

When a user begins reading a title, ask whether they want to add it to Reading. Respect their choice and define sensible prompt persistence without repeatedly harassing users.

Long-pressing any title must provide:

- Category assignment.
- Category reassignment.
- Removal from a category.
- Favoriting.
- Unfavoriting.

Favorites are independent of category assignment and appear in a separate dedicated tab.

### 2.12 Updates and Notifications

Check titles in Reading and Completed:

- Whenever the application is opened or started.
- Approximately every three hours through OS-compliant background scheduling, including when the visible application window is closed.

Respect actual Android scheduling, process lifecycle and battery restrictions. Do not falsely guarantee exact execution intervals.

Notify users of newly available chapter counts per title.

Completed titles receive priority notifications when new chapters appear.

Do not send automatic chapter-update notifications for titles in other categories.

Deduplicate notifications and minimize network, battery and processing overhead.

### 2.13 Statistics

Provide a dedicated Statistics page showing actual reading time:

- Per individual title.
- Per primary media category.
- Relevant aggregate reading activity and history.

Exclude inactive time.

Prevent inflated or duplicated statistics, including during cross-device synchronization.

### 2.14 Incognito

Provide two selectable incognito modes:

1. Persistent but isolated incognito data.
2. Entirely ephemeral sessions with no retained application browsing or reading activity.

Prevent unintended leakage into ordinary reading history, library state, statistics, notifications, caches or synchronization.

Define clear storage, cleanup and isolation behavior.

### 2.15 Cloud Synchronization

Provide optional synchronization through users' existing free cloud storage accounts.

Initially support Google Drive and OneDrive, with an extensible provider interface for additional popular services.

Do not require a dedicated synchronization server, proprietary backend or user-hosted infrastructure.

Synchronize:

- Library categories.
- Favorites.
- Reading progress and history.
- Statistics.
- Preferences and settings.
- Extension manifests, versions and supported configurations.
- Safely restorable extension installation state.
- Preferred reading sources.
- Canonical source mappings.
- Other necessary persistent application data.

Also provide an explicit optional mechanism for synchronizing supported downloaded and imported content files.

Define file selection, quotas, incremental transfers, deduplication, conflict handling and cross-device restoration.

Use hidden application-specific storage wherever supported, including Google Drive's appDataFolder.

Where supported, users must not directly access or manipulate the internal synchronization folder. They should manage or delete Mantra's cloud data through the provider's supported storage-management interface or Mantra itself, similar to WhatsApp backups.

Where equivalent hidden storage is unavailable, use the closest secure app-specific alternative and document the limitation accurately.

Check pending local and remote changes whenever Mantra starts.

Define extremely storage-efficient, compressed, incremental and bidirectional synchronization.

Include:

- Minimal cloud storage usage.
- Minimal transferred data and requests.
- Conflict resolution.
- Multi-device consistency.
- Offline change queues.
- Deletion propagation.
- Version and schema compatibility.
- Atomic operations.
- Interruption recovery.
- Corruption detection and recovery.
- Secure authentication and credential handling.

Do not unnecessarily upload complete databases.

Never synchronize plaintext credentials, unnecessary caches or ephemeral incognito activity.

Respect official provider content restrictions.

### 2.16 Backup Import and Migration

Support importing backups from Mangayomi, Zangetsu, Kotatsu, Kotatsu-Redo and other widely used compatible reading applications.

Investigate their actual backup formats and identify additional commonly used applications worth supporting.

Required import flow:

1. Recover available metadata, reading progress and source information.
2. Match imported titles against enabled sources.
3. Present matched titles individually for user classification.
4. Display the cover on the left, title on the right and color-coded reading categories below the title.
5. Allow the user to assign each title to a category.
6. Present unmatched titles in a separate list at the end.
7. Preserve recoverable information and allow later resolution.

Handle duplicates, incorrect matches, malformed backups, interrupted imports and partial migrations safely.

### 2.17 Visual Identity

Use Exquisive's verified fonts, typography and color schemes.

Use Zangetsu-inspired UI components, animations, menus, layouts and interaction patterns.

Create a distinctive original Mantra identity rather than a clone.

Define production-ready branding, including:

- Original logo appropriate to the name and tagline.
- Android launcher and adaptive icons.
- Required asset variants.
- Typography.
- Color and semantic design tokens.
- Iconography.
- Consistent reusable component styles.

Do not stop at an abstract logo concept.

### 2.18 Signature Media Navigation Wheel

During first-launch onboarding, ask whether the user primarily operates their phone with their left or right hand.

Place a vertically oriented media navigation wheel at the middle of the corresponding screen edge.

The wheel switches between Comics and Novels.

It must:

- Rotate infinitely in either direction.
- Feel physically weighted while spinning.
- Use believable rotational inertia, momentum, friction and snapping.
- Provide synchronized sound and haptic feedback.
- Have smooth, dynamic, responsive animations.
- Handle interrupted gestures and repeated interactions naturally.

When the user finishes rotating it and it settles on a selection, the wheel must visually retract into the application's surface, as though fading into the screen itself.

**It must NOT fall, slide or translate downwards.**

Use suitable opacity, scale and subtle depth-like effects.

The wheel itself disappears completely while the selected media category label remains visible until reactivation.

Define activation, reactivation, gesture thresholds, physical behavior, timings, feedback configuration and reduced-motion alternatives.

### 2.19 Library Navigation Wheel

Place a similar horizontally oriented category wheel at the top center of the Library.

It navigates between the five reading categories.

Displayed title cards must rotate or undergo synchronized rotational transitions with the wheel rather than changing abruptly after selection.

Define consistent physics, snapping, transitions and interaction behavior.

Favorites remain independently accessible.

### 2.20 General Navigation

- Library is the default landing page whenever switching media categories.
- Provide a compact bottom control for switching between Library and Discovery.
- Discovery follows Zangetsu's general Home layout while using Mantra's unified source-powered catalog.
- Provide a handedness-aware hamburger menu near the top.
- Include Statistics, Extensions, Settings, Downloads and incognito controls.
- Define hamburger placement relative to handedness and the media wheel.
- Provide an option to disable wheel-style navigation entirely and use conventional Zangetsu-inspired navigation.
- Include meaningful settings directly relevant to Mantra.
- Include accessibility, reduced-motion and adaptive performance options.

### 2.21 Cover Images

Ordinary title cards must use extremely compact compressed thumbnails matched to the actual rendered card resolution and device density.

Avoid downloading, decoding and storing unnecessarily large images.

Load suitable cover imagery on media details pages.

Only fetch and render the higher-resolution original for enlargement when the user explicitly enlarges the cover, except where a source's limitations require fetching an original to generate a thumbnail.

Define efficient compression, caching, eviction, placeholders and offline behavior.

### 2.22 Onboarding

Provide a concise, interactive first-launch tutorial covering:

- Handedness selection.
- Media navigation wheel.
- Library category wheel.
- Library/Discovery switching.
- Source selection.
- Reading.
- Downloading.
- Essential controls.

Use preloaded demonstration content to teach downloading chapters.

The tutorial must work without external network availability and be skippable and replayable.

## 3. Repository Foundation

Create a repository structure conceptually similar to:

    Mantra/
    ├── AGENTS.md
    ├── README.md
    ├── docs/
    │   ├── planning/
    │   │   ├── USER_REQUIREMENTS.md
    │   │   ├── PLANNING_ROADMAP.md
    │   │   ├── PLANNING_PROGRESS.md
    │   │   ├── PLANNING_STATE.md
    │   │   ├── MODEL_RECOMMENDATIONS.md
    │   │   ├── prompts/
    │   │   ├── research/
    │   │   └── audits/
    │   ├── shared/
    │   │   ├── PRODUCT_SPEC.md
    │   │   ├── REQUIREMENTS_MATRIX.md
    │   │   ├── ARCHITECTURE.md
    │   │   ├── DESIGN_SYSTEM.md
    │   │   ├── PERFORMANCE.md
    │   │   └── DECISIONS.md
    │   └── platforms/
    │       └── android/
    │           ├── ARCHITECTURE.md
    │           ├── ROADMAP.md
    │           ├── PROGRESS.md
    │           ├── STATE.md
    │           ├── DECISIONS.md
    │           ├── MODEL_RECOMMENDATIONS.md
    │           └── phases/
    ├── shared/
    └── platforms/
        └── android/

Adapt the physical source structure later when justified by the selected technology stack.

Do not prematurely select technologies or populate unresearched specifications with misleading assumptions.

## 4. Planning Roadmap

Establish nine sequential planning stages:

1. Project foundation and canonical requirements.
2. Reference application research.
3. Official provider research.
4. Core technical architecture and performance.
5. Readers, downloads and local content.
6. Tracking, synchronization and migration.
7. UI, UX, branding and animations.
8. Implementation phase generation.
9. Final audit and implementation readiness.

These are planning stages, not development phases.

The two additional workflow prompts govern interrupted planning and interrupted implementation.

Initialize PRODUCT_SPEC.md and REQUIREMENTS_MATRIX.md from the complete canonical requirements.

Assign stable requirement IDs and distinguish:

- Explicit user requirements.
- Inherited reference features.
- Architectural decisions.
- Suggested enhancements.
- Verified findings.
- Assumptions.
- Unresolved decisions.
- Technical limitations and external blockers.

Track each requirement's origin, specification, dependencies, assigned implementation phase, acceptance criteria, implementation status and verification status.

Preserve the original user requirements. Record subsequent authorized changes without silently rewriting the original baseline.

## 5. Permanent Engineering and Agent Protocol

Define AGENTS.md so every future planning or implementation agent:

- Reads relevant persistent state and authoritative requirements.
- Verifies actual repository contents rather than trusting completion labels.
- Preserves each incoming stage prompt before substantial work.
- Records the active stage, prompt path, completed checkpoints, remaining tasks and continuation instructions.
- Never depends on previous conversation history.
- Loads only relevant documentation and source files.
- Reuses established research, decisions, components and contracts.
- Records blockers, deviations, contradictions and unresolved findings.
- Saves progress after meaningful checkpoints.
- Resumes interrupted work rather than restarting.
- Executes only the explicitly requested stage or phase.
- Never marks mocked, incomplete or unverified functionality as complete.

Planning agents must conduct sufficient authoritative research, evaluate alternatives, challenge architectural assumptions and resolve significant decisions.

Record source URLs, inspected revisions, verification dates and relevant evidence. Distinguish verified capabilities from assumptions.

Consider downstream requirements before finalizing foundational decisions. Distinguish finalized decisions from provisional contracts requiring later validation.

For each significant feature, ultimately define:

- Functional behavior and user flows.
- Architecture, algorithms and implementation approach.
- Data structures, schemas, interfaces and persistence.
- UI layouts, dimensions, hierarchy and states.
- Animations, timing, easing and interaction physics.
- Dependencies and integration contracts.
- Loading, empty, offline, error and exceptional states.
- Security, compatibility and accessibility.
- Performance targets and adaptive behavior.
- Failure recovery.
- Concrete acceptance criteria and tests.

Implementation agents should execute these specifications rather than repeatedly redesigning them.

Require intelligent engineering: reuse existing components, prefer lightweight proven solutions, investigate root causes, avoid speculative fixes, challenge unnecessary dependencies, prevent duplicated processing and optimize throughout development.

## 6. Permanent Implementation Model Recommendation Protocol

Planning is performed using GPT-6.2 Sol at Max reasoning effort.

Implementation is not restricted to a single model or reasoning setting.

Every planning stage must conclude with an **Implementation Model Recommendation**, persisted in the planning model-recommendation register.

For every development phase and sufficiently complex individual task identified within its scope, record:

- Recommended model: GPT-6.2 Sol or GPT-6.2 Astra.
- Recommended reasoning effort.
- Technical justification.
- Whether a less resource-intensive configuration could reliably achieve the required quality, and which configuration.
- Whether independent architectural or code review using Astra is warranted.
- Specific conditions requiring escalation to a stronger model or higher reasoning effort.

Evaluate recommendations against:

- Technical complexity and architectural significance.
- Cross-module dependencies.
- Required reasoning depth.
- Security and data-integrity risks.
- Performance sensitivity.
- Difficulty of detecting mistakes.
- Cost of incorrect implementation and rework.
- Available ChatGPT Plus usage.

Prefer Sol wherever it can reliably meet the engineering requirements.

Reserve Astra for tasks where its additional capabilities provide a meaningful, justified advantage.

Do not assign one model indiscriminately to an entire phase when individual tasks warrant different configurations.

Do not assume Astra is inherently necessary for coding or Sol inherently preferable for planning.

Base capability claims on reliable evidence, documented characteristics or demonstrated task performance. Clearly label recommendations based on engineering judgment rather than verified model benchmarks.

Verify currently available model and reasoning configurations when necessary; do not invent settings or usage guarantees.

Early-stage recommendations may be provisional. Do not invent development phase boundaries merely to populate the register. Stage 08 must map and refine all recommendations against actual development phases and tasks.

## 7. Completion

Preserve this complete prompt in docs/planning/prompts/.

Create the repository foundation, complete canonical requirements, initial product specification, requirements matrix, planning roadmap, persistent checklists, state records and model-recommendation protocol.

Do not perform substantial reference research, provider research, final technology selection or application implementation during this stage.

Challenge the initial requirement structure for omissions, contradictions and downstream dependencies without prematurely resolving research-dependent decisions.

Verify the canonical requirements against this prompt before marking Stage 01 complete.

Update PLANNING_PROGRESS.md and PLANNING_STATE.md.

Report concisely:

- Generated files.
- Canonical requirement coverage.
- Unresolved prerequisites.
- Whether Stage 02 is ready.

Conclude with the Implementation Model Recommendation.

Stop without beginning Stage 02.