# Mantra user requirements

This document preserves the product wording of the [2026-12-08 Stage 01 amendment](prompts/01-project-foundation-amendment-2026-12-08.md). Stable IDs identify a requirement and its associated list items and follow-on clauses. The [original Stage 01 baseline](USER_REQUIREMENTS.stage-01-original.md) preserves the earlier wording and IDs. The [Stage 01 amendment audit](audits/STAGE_01_AMENDMENT_2026-12-08.md) records what changed and which downstream owners need to validate it.

## Product identity

<a id="u-idn-001"></a> **U-IDN-001** **Application:** Mantra

<a id="u-idn-002"></a> **U-IDN-002** **Tagline:** Stories without boundaries.

<a id="u-idn-003"></a> **U-IDN-003** **Distribution:** Public, open-source application.

The following product intent carries forward from the original Stage 01 baseline.

<a id="u-idn-004"></a> **U-IDN-004** Mantra is intended to be a complete manga, comic and novel reader, library manager and tracker.

For [U-PLT-010](#u-plt-010), the original secure storage and interruption recovery requirements carry forward within the wider security and crash-recovery requirement.

## Product requirements

### 2.1 Reference Applications

- <a id="u-ref-001"></a> **U-REF-001** **Zangetsu:** https://github.com/Spyou/Zangetsu — animations, UI elements, menus, navigation, Discovery, media details, reader functionality and general features.
- <a id="u-ref-002"></a> **U-REF-002** **Exquisive:** https://exquisive-mun.vercel.app/ — actual fonts, typography and color schemes.
- <a id="u-ref-003"></a> **U-REF-003** **Kotatsu-Redo:** Downloading implementation, reliability, chapter management and relative source comparison.
- <a id="u-ref-004"></a> **U-REF-004** **Kotatsu Reader:** Reader functionality, customization, gestures and quality-of-life features.
- <a id="u-ref-005"></a> **U-REF-005** **Mangayomi:** Extension architecture, functionality, interoperability and backup migration.

<a id="u-ref-006"></a> **U-REF-006** Mantra must achieve or exceed their combined relevant feature coverage, including smaller features and quality-of-life functionality, except where explicitly conflicting with Mantra's requirements.

<a id="u-ref-008"></a> **U-REF-008** Investigate actual implementations rather than relying exclusively on promotional descriptions.

<a id="u-ref-007"></a> **U-REF-007** Respect applicable licenses, intellectual property and asset permissions. Mantra must retain its own distinctive identity rather than feel like a reskinned clone.

### 2.2 Platforms and Compatibility

Android is the immediate implementation target.

Required distributions:

- <a id="u-plt-001"></a> **U-PLT-001** arm64-v8a APK.
- <a id="u-plt-002"></a> **U-PLT-002** armeabi-v7a APK.
- <a id="u-plt-003"></a> **U-PLT-003** Universal APK.

<a id="u-plt-004"></a> **U-PLT-004** Support the widest practical range of Android versions, screen sizes and hardware configurations, including older 32-bit devices and devices without Google Play Services wherever feasible.

<a id="u-plt-012"></a> **U-PLT-012** Determine the lowest defensible Android version based on functionality, dependency compatibility, security and performance.

<a id="u-plt-005"></a> **U-PLT-005** Future expansion may include Windows, Linux, macOS, iOS and iPadOS.

Keep platform-independent specifications, portable data contracts and reusable domain logic separate from Android-specific implementation and planning.

<a id="u-plt-013"></a> **U-PLT-013** Future platforms must be able to interoperate with existing Mantra installations without fundamental architectural rewrites.

<a id="u-plt-014"></a> **U-PLT-014** Do not introduce unnecessary cross-platform frameworks or abstractions at the expense of Android performance.

### 2.3 Extreme Performance and Resource Efficiency

<a id="u-plt-006"></a> **U-PLT-006** Mantra must be exceptionally fast, lightweight and responsive, even on extremely weak, outdated, low-memory hardware.

<a id="u-plt-007"></a> **U-PLT-007** Treat severely resource-constrained devices as primary development targets, not secondary compatibility targets.

Optimize:

- <a id="u-per-001"></a> **U-PER-001** Cold and warm startup.
- <a id="u-per-002"></a> **U-PER-002** Idle and active RAM consumption.
- <a id="u-per-003"></a> **U-PER-003** CPU and GPU utilization.
- <a id="u-per-004"></a> **U-PER-004** Installation and APK size.
- <a id="u-per-005"></a> **U-PER-005** Frame timing, scrolling and interaction responsiveness.
- <a id="u-per-006"></a> **U-PER-006** Image decoding and rendering.
- <a id="u-per-007"></a> **U-PER-007** Database queries and large collections.
- <a id="u-per-008"></a> **U-PER-008** Reader engines and chapter navigation.
- <a id="u-per-009"></a> **U-PER-009** Downloads and background activity.
- <a id="u-per-010"></a> **U-PER-010** Battery consumption.
- <a id="u-per-011"></a> **U-PER-011** Storage and cache usage.
- <a id="u-per-012"></a> **U-PER-012** Network requests and transferred data.
- <a id="u-per-013"></a> **U-PER-013** Cloud synchronization.
- <a id="u-per-014"></a> **U-PER-014** Process recovery and low-memory behavior.

<a id="u-plt-008"></a> **U-PLT-008** Define measurable performance budgets, representative low-end device profiles, reproducible benchmarks and regression thresholds.

<a id="u-plt-009"></a> **U-PLT-009** Use adaptive rendering, bounded memory allocation, efficient caching, lazy initialization, virtualization, controlled concurrency and incremental operations.

Reduce expensive visual effects and resource consumption when necessary without unnecessarily sacrificing functionality or visual quality.

Optimize throughout development rather than postponing optimization until completion.

<a id="u-plt-015"></a> **U-PLT-015** Avoid heavyweight runtimes, unnecessary dependencies, redundant processing, excessive background services and speculative abstractions.

<a id="u-plt-010"></a> **U-PLT-010** Maintain offline-first behavior, modularity, security, reliability, crash recovery and maintainability.

<a id="u-plt-011"></a> **U-PLT-011** Do not require a proprietary backend or user-hosted synchronization server.

### 2.4 Media Categories

Mantra has two primary categories:

- <a id="u-med-001"></a> **U-MED-001** **Comics:** Manga, manhwa, manhua, comics and webtoons.
- <a id="u-med-002"></a> **U-MED-002** **Novels:** Novels, web novels, books and ebooks.

<a id="u-med-003"></a> **U-MED-003** Unless explicitly inapplicable, all relevant features must work for both categories.

### 2.5 Discovery and Canonical Media Identities

<a id="u-cat-001"></a> **U-CAT-001** Discovery should resemble Zangetsu's Home page, but its content must originate exclusively from extensions and official providers explicitly enabled by the user.

<a id="u-cat-002"></a> **U-CAT-002** Aggregate content into a unified catalog.

<a id="u-cat-003"></a> **U-CAT-003** For example, if Atsumaru and Weeb Central both contain Dungeon Reset, display one canonical title rather than duplicate cards. Titles available exclusively from one source must remain discoverable.

<a id="u-cat-004"></a> **U-CAT-004** Define reliable:

- Canonical media identities.
- Cross-source mappings.
- Title normalization and aliases.
- Metadata reconciliation.
- Language, translation and edition distinctions.
- Deduplication.
- <a id="u-cat-020"></a> **U-CAT-020** Incorrect-merge prevention and user corrections.

<a id="u-cat-005"></a> **U-CAT-005** Discovery, search, library, tracking, progress, statistics and synchronization should operate on canonical titles rather than treating every source listing as a separate title.

### 2.6 Metadata and Reading Source Selection

<a id="u-cat-006"></a> **U-CAT-006** Provide a default metadata source selector specifically within Extensions settings.

<a id="u-cat-007"></a> **U-CAT-007** Media details must display the synopsis, cover and other metadata from the selected default source wherever available, with appropriate fallback behavior.

<a id="u-cat-021"></a> **U-CAT-021** The media details page should resemble Zangetsu's in relevant functionality and layout while retaining Mantra's identity.

When the Read button is pressed for the first time:

- <a id="u-cat-008"></a> **U-CAT-008** Display every compatible source containing the title.
- <a id="u-cat-009"></a> **U-CAT-009** Rank sources by available unique chapter count.
- <a id="u-cat-010"></a> **U-CAT-010** Place the highest-coverage source first with a star beside it.
- <a id="u-cat-011"></a> **U-CAT-011** Display relative chapter deficits beside remaining sources, such as -1 or -2, following Kotatsu-Redo's approach.
- <a id="u-cat-012"></a> **U-CAT-012** Persist the user's selection as the preferred reading source for that specific title.

<a id="u-cat-013"></a> **U-CAT-013** Keep metadata source preference independent from reading source preference.

<a id="u-cat-014"></a> **U-CAT-014** During continuous reading and scrolling, detect missing intermediate chapters rather than silently skipping them.

<a id="u-cat-015"></a> **U-CAT-015** For example, if Chapters 21, 22 and 23 are absent from the preferred source, present an inline prompt at the relevant chapter boundary:

"Chapter 21 is missing. Load from another source?"

<a id="u-cat-016"></a> **U-CAT-016** Allow the user to choose an alternative compatible source and continue reading with minimal disruption.

A temporary chapter-level substitution must not automatically overwrite the title's permanent preferred source.

<a id="u-cat-017"></a> **U-CAT-017** Preserve reading continuity and progress while handling volumes, decimals, special chapters, translations, editions and inconsistent chapter numbering.

<a id="u-cat-022"></a> **U-CAT-022** Apply equivalent functionality to Comics and Novels.

### 2.7 Extension Architecture

<a id="u-cat-018"></a> **U-CAT-018** Provide secure and extensible extension installation, configuration, management, enabling, disabling, updating and removal.

<a id="u-cat-019"></a> **U-CAT-019** Support compatibility with established extension ecosystems wherever technically and legally feasible.

<a id="u-cat-023"></a> **U-CAT-023** Define appropriate isolation, permissions, resource limits, versioning, credential protection and failure recovery.

<a id="u-cat-024"></a> **U-CAT-024** Extensions must not compromise unrelated application data, official provider accounts or application integrity.

### 2.8 Official Sources

<a id="u-off-001"></a> **U-OFF-001** Provide a dedicated searchable Official Sources section where users can discover legitimate free and paid content providers and authenticate with their existing accounts wherever supported.

Support manga, manhwa, manhua, comics, webtoons, novels, web novels, books and ebooks.

<a id="u-off-002"></a> **U-OFF-002** **Coverage of the 50 most widely used official providers is a mandatory launch objective. Treat it as a non-negotiable product priority within legitimate technical and legal constraints.**

<a id="u-off-003"></a> **U-OFF-003** Identify these providers using credible popularity, readership, regional availability and market relevance information.

<a id="u-off-009"></a> **U-OFF-009** Do not arbitrarily replace major providers with easier but less relevant alternatives.

<a id="u-off-004"></a> **U-OFF-004** The broader product objective is a searchable directory of hundreds of verified official providers, including paid platforms, with an extensible architecture supporting additional integrations.

Distinguish the mandatory Top 50 launch coverage from the broader catalog and integration rollout. Do not reduce the broader objective to an empty provider framework.

<a id="u-off-005"></a> **U-OFF-005** Support legitimate authentication, subscriptions, purchased content, catalog browsing, search, reading and permitted downloading.

<a id="u-off-006"></a> **U-OFF-006** Prioritize authorized native integrations through official APIs and SDKs.

Where native integration is unavailable, provide the closest permitted alternative, such as supported official reader access or deep linking.

<a id="u-off-007"></a> **U-OFF-007** Do not silently omit providers, fabricate integrations, bypass DRM, circumvent paywalls or violate access controls.

<a id="u-off-008"></a> **U-OFF-008** Maintain a provider compatibility matrix distinguishing full native integration, partial integration and external access.

Do not represent external access as native reading functionality.

### 2.9 Readers and Local Content

<a id="u-rdr-001"></a> **U-RDR-001** Achieve or exceed the combined relevant reader functionality of Zangetsu and Kotatsu Reader.

<a id="u-rdr-002"></a> **U-RDR-002** Include all relevant:

- Comic and novel reading modes.
- Gestures and navigation.
- Reader customization.
- <a id="u-rdr-006"></a> **U-RDR-006** Typography controls.
- Accessibility features.
- Bookmarks.
- Reading progress restoration.
- Preloading.
- Offline reading.
- Smaller settings and quality-of-life functionality identified during research.

<a id="u-rdr-003"></a> **U-RDR-003** Support imported local content and relevant formats, including:

CBZ, CBR, CB7, EPUB, PDF, TXT, MOBI and AZW3, wherever technically feasible and legally accessible.

<a id="u-rdr-004"></a> **U-RDR-004** Reader engines must efficiently handle large chapters, lengthy novels and high-resolution images on weak hardware.

<a id="u-rdr-005"></a> **U-RDR-005** Do not display publication dates beneath chapter names.

### 2.10 Downloads

<a id="u-dld-001"></a> **U-DLD-001** Investigate Kotatsu-Redo's actual downloading implementation.

Reproduce its downloading logic, functional behavior, architecture and reliability as closely as technically and legally possible.

<a id="u-dld-002"></a> **U-DLD-002** Do not substitute a simplistic generic downloader.

Support:

- <a id="u-dld-003"></a> **U-DLD-003** Long-pressing chapter names or numbers to download.
- <a id="u-dld-004"></a> **U-DLD-004** Individual chapter downloads.
- Multiple chapter downloads.
- <a id="u-dld-005"></a> **U-DLD-005** Entire-title downloads.
- <a id="u-dld-006"></a> **U-DLD-006** Persistent queues.
- Resumability.
- Retries and cancellation.
- <a id="u-dld-012"></a> **U-DLD-012** Failure and interruption recovery.
- <a id="u-dld-007"></a> **U-DLD-007** Recovery after application termination or device restart.
- <a id="u-dld-008"></a> **U-DLD-008** Efficient download concurrency.
- Duplicate prevention.
- Storage validation and management.
- <a id="u-dld-010"></a> **U-DLD-010** Reliable offline reading.
- <a id="u-dld-009"></a> **U-DLD-009** A dedicated Downloads page.

<a id="u-dld-011"></a> **U-DLD-011** Downloads must work for both Comics and Novels wherever applicable.

### 2.11 Library, Tracking and Favorites

<a id="u-lib-001"></a> **U-LIB-001** Mantra itself is intended to be the complete tracker-cum-reader.

Do not integrate external tracking services.

Provide five reading categories:

- <a id="u-lib-002"></a> **U-LIB-002** Plan to Read.
- <a id="u-lib-003"></a> **U-LIB-003** Reading.
- <a id="u-lib-004"></a> **U-LIB-004** On Hold.
- <a id="u-lib-005"></a> **U-LIB-005** Completed.
- <a id="u-lib-006"></a> **U-LIB-006** Dropped.

<a id="u-lib-007"></a> **U-LIB-007** A canonical title may belong to only one category at a time.

<a id="u-lib-008"></a> **U-LIB-008** When a user begins reading a title, ask whether they want to add it to Reading. Respect their choice and define sensible prompt persistence without repeatedly harassing users.

<a id="u-lib-009"></a> **U-LIB-009** Long-pressing any title must provide:

- Category assignment.
- Category reassignment.
- Removal from a category.
- Favoriting.
- Unfavoriting.

<a id="u-lib-010"></a> **U-LIB-010** Favorites are independent of category assignment and appear in a separate dedicated tab.

### 2.12 Updates and Notifications

Check titles in Reading and Completed:

- <a id="u-upd-001"></a> **U-UPD-001** Whenever the application is opened or started.
- <a id="u-upd-002"></a> **U-UPD-002** Approximately every three hours through OS-compliant background scheduling, including when the visible application window is closed.

Respect actual Android scheduling, process lifecycle and battery restrictions. Do not falsely guarantee exact execution intervals.

<a id="u-upd-003"></a> **U-UPD-003** Notify users of newly available chapter counts per title.

<a id="u-upd-004"></a> **U-UPD-004** Completed titles receive priority notifications when new chapters appear.

Do not send automatic chapter-update notifications for titles in other categories.

<a id="u-upd-005"></a> **U-UPD-005** Deduplicate notifications and minimize network, battery and processing overhead.

### 2.13 Statistics

<a id="u-sta-001"></a> **U-STA-001** Provide a dedicated Statistics page showing actual reading time:

- Per individual title.
- Per primary media category.
- <a id="u-sta-002"></a> **U-STA-002** Relevant aggregate reading activity and history.

Exclude inactive time.

<a id="u-sta-003"></a> **U-STA-003** Prevent inflated or duplicated statistics, including during cross-device synchronization.

### 2.14 Incognito

Provide two selectable incognito modes:

1. <a id="u-inc-001"></a> **U-INC-001** Persistent but isolated incognito data.
2. <a id="u-inc-002"></a> **U-INC-002** Entirely ephemeral sessions with no retained application browsing or reading activity.

<a id="u-inc-003"></a> **U-INC-003** Prevent unintended leakage into ordinary reading history, library state, statistics, notifications, caches or synchronization.

<a id="u-inc-004"></a> **U-INC-004** Define clear storage, cleanup and isolation behavior.

### 2.15 Cloud Synchronization

<a id="u-syn-001"></a> **U-SYN-001** Provide optional synchronization through users' existing free cloud storage accounts.

<a id="u-syn-002"></a> **U-SYN-002** Initially support Google Drive and OneDrive, with an extensible provider interface for additional popular services.

Do not require a dedicated synchronization server, proprietary backend or user-hosted infrastructure.

Synchronize:

- <a id="u-syn-003"></a> **U-SYN-003** Library categories.
- Favorites.
- <a id="u-syn-004"></a> **U-SYN-004** Reading progress and history.
- <a id="u-syn-005"></a> **U-SYN-005** Statistics.
- <a id="u-syn-006"></a> **U-SYN-006** Preferences and settings.
- <a id="u-syn-007"></a> **U-SYN-007** Extension manifests, versions and supported configurations.
- Safely restorable extension installation state.
- <a id="u-syn-008"></a> **U-SYN-008** Preferred reading sources.
- Canonical source mappings.
- <a id="u-syn-009"></a> **U-SYN-009** Other necessary persistent application data.

<a id="u-syn-010"></a> **U-SYN-010** Also provide an explicit optional mechanism for synchronizing supported downloaded and imported content files.

Define file selection, quotas, incremental transfers, deduplication, conflict handling and cross-device restoration.

<a id="u-syn-011"></a> **U-SYN-011** Use hidden application-specific storage wherever supported, including Google Drive's appDataFolder.

<a id="u-syn-012"></a> **U-SYN-012** Where supported, users must not directly access or manipulate the internal synchronization folder. They should manage or delete Mantra's cloud data through the provider's supported storage-management interface or Mantra itself, similar to WhatsApp backups.

<a id="u-syn-013"></a> **U-SYN-013** Where equivalent hidden storage is unavailable, use the closest secure app-specific alternative and document the limitation accurately.

<a id="u-syn-014"></a> **U-SYN-014** Check pending local and remote changes whenever Mantra starts.

<a id="u-syn-015"></a> **U-SYN-015** Define extremely storage-efficient, compressed, incremental and bidirectional synchronization.

Include:

- Minimal cloud storage usage.
- Minimal transferred data and requests.
- <a id="u-syn-016"></a> **U-SYN-016** Conflict resolution.
- Multi-device consistency.
- Offline change queues.
- Deletion propagation.
- Version and schema compatibility.
- <a id="u-syn-019"></a> **U-SYN-019** Atomic operations.
- Interruption recovery.
- Corruption detection and recovery.
- <a id="u-syn-020"></a> **U-SYN-020** Secure authentication and credential handling.

<a id="u-syn-018"></a> **U-SYN-018** Do not unnecessarily upload complete databases.

<a id="u-syn-017"></a> **U-SYN-017** Never synchronize plaintext credentials, unnecessary caches or ephemeral incognito activity.

Respect official provider content restrictions.

### 2.16 Backup Import and Migration

<a id="u-mig-001"></a> **U-MIG-001** Support importing backups from Mangayomi, Zangetsu, Kotatsu, Kotatsu-Redo and other widely used compatible reading applications.

<a id="u-mig-002"></a> **U-MIG-002** Investigate their actual backup formats and identify additional commonly used applications worth supporting.

Required import flow:

1. <a id="u-mig-003"></a> **U-MIG-003** Recover available metadata, reading progress and source information.
2. <a id="u-mig-004"></a> **U-MIG-004** Match imported titles against enabled sources.
3. <a id="u-mig-005"></a> **U-MIG-005** Present matched titles individually for user classification.
4. <a id="u-mig-006"></a> **U-MIG-006** Display the cover on the left, title on the right and color-coded reading categories below the title.
5. <a id="u-mig-007"></a> **U-MIG-007** Allow the user to assign each title to a category.
6. <a id="u-mig-008"></a> **U-MIG-008** Present unmatched titles in a separate list at the end.
7. <a id="u-mig-009"></a> **U-MIG-009** Preserve recoverable information and allow later resolution.

<a id="u-mig-010"></a> **U-MIG-010** Handle duplicates, incorrect matches, malformed backups, interrupted imports and partial migrations safely.

### 2.17 Visual Identity

<a id="u-vis-001"></a> **U-VIS-001** Use Exquisive's verified fonts, typography and color schemes.

Use Zangetsu-inspired UI components, animations, menus, layouts and interaction patterns.

<a id="u-vis-002"></a> **U-VIS-002** Create a distinctive original Mantra identity rather than a clone.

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

<a id="u-whl-001"></a> **U-WHL-001** During first-launch onboarding, ask whether the user primarily operates their phone with their left or right hand.

<a id="u-whl-002"></a> **U-WHL-002** Place a vertically oriented media navigation wheel at the middle of the corresponding screen edge.

<a id="u-whl-003"></a> **U-WHL-003** The wheel switches between Comics and Novels.

It must:

- <a id="u-whl-004"></a> **U-WHL-004** Rotate infinitely in either direction.
- <a id="u-whl-005"></a> **U-WHL-005** Feel physically weighted while spinning.
- <a id="u-whl-006"></a> **U-WHL-006** Use believable rotational inertia, momentum, friction and snapping.
- <a id="u-whl-007"></a> **U-WHL-007** Provide synchronized sound and haptic feedback.
- <a id="u-whl-008"></a> **U-WHL-008** Have smooth, dynamic, responsive animations.
- <a id="u-whl-009"></a> **U-WHL-009** Handle interrupted gestures and repeated interactions naturally.

<a id="u-whl-010"></a> **U-WHL-010** When the user finishes rotating it and it settles on a selection, the wheel must visually retract into the application's surface, as though fading into the screen itself.

<a id="u-whl-011"></a> **U-WHL-011** **It must NOT fall, slide or translate downwards.**

<a id="u-whl-013"></a> **U-WHL-013** Use suitable opacity, scale and subtle depth-like effects.

<a id="u-whl-012"></a> **U-WHL-012** The wheel itself disappears completely while the selected media category label remains visible until reactivation.

Define activation, reactivation, gesture thresholds, physical behavior, timings, feedback configuration and reduced-motion alternatives.

### 2.19 Library Navigation Wheel

<a id="u-lwh-001"></a> **U-LWH-001** Place a similar horizontally oriented category wheel at the top center of the Library.

<a id="u-lwh-002"></a> **U-LWH-002** It navigates between the five reading categories.

Displayed title cards must rotate or undergo synchronized rotational transitions with the wheel rather than changing abruptly after selection.

<a id="u-lwh-004"></a> **U-LWH-004** Define consistent physics, snapping, transitions and interaction behavior.

<a id="u-lwh-003"></a> **U-LWH-003** Favorites remain independently accessible.

### 2.20 General Navigation

- <a id="u-nav-001"></a> **U-NAV-001** Library is the default landing page whenever switching media categories.
- <a id="u-nav-002"></a> **U-NAV-002** Provide a compact bottom control for switching between Library and Discovery.
- <a id="u-nav-003"></a> **U-NAV-003** Discovery follows Zangetsu's general Home layout while using Mantra's unified source-powered catalog.
- <a id="u-nav-004"></a> **U-NAV-004** Provide a handedness-aware hamburger menu near the top.
- Include Statistics, Extensions, Settings, Downloads and incognito controls.
- <a id="u-nav-005"></a> **U-NAV-005** Define hamburger placement relative to handedness and the media wheel.
- <a id="u-nav-006"></a> **U-NAV-006** Provide an option to disable wheel-style navigation entirely and use conventional Zangetsu-inspired navigation.
- <a id="u-nav-007"></a> **U-NAV-007** Include meaningful settings directly relevant to Mantra.
- Include accessibility, reduced-motion and adaptive performance options.

### 2.21 Cover Images

<a id="u-cov-001"></a> **U-COV-001** Ordinary title cards must use extremely compact compressed thumbnails matched to the actual rendered card resolution and device density.

<a id="u-cov-002"></a> **U-COV-002** Avoid downloading, decoding and storing unnecessarily large images.

<a id="u-cov-003"></a> **U-COV-003** Load suitable cover imagery on media details pages.

Only fetch and render the higher-resolution original for enlargement when the user explicitly enlarges the cover, except where a source's limitations require fetching an original to generate a thumbnail.

<a id="u-cov-004"></a> **U-COV-004** Define efficient compression, caching, eviction, placeholders and offline behavior.

### 2.22 Onboarding

<a id="u-onb-001"></a> **U-ONB-001** Provide a concise, interactive first-launch tutorial covering:

- Handedness selection.
- Media navigation wheel.
- Library category wheel.
- Library/Discovery switching.
- Source selection.
- Reading.
- Downloading.
- Essential controls.

<a id="u-onb-002"></a> **U-ONB-002** Use preloaded demonstration content to teach downloading chapters.

<a id="u-onb-003"></a> **U-ONB-003** The tutorial must work without external network availability and be skippable and replayable.
