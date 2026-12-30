# Mantra user requirements

The product wording below is authoritative. Stable IDs identify each statement or list item. List introductions apply to every item that follows. The complete incoming request, including process instructions, is archived in [the Stage 01 prompt](prompts/01-project-foundation.md).

## Product identity

<a id="u-idn-001"></a>

**U-IDN-001** **Name:** Mantra

<a id="u-idn-002"></a>

**U-IDN-002** **Tagline:** Stories without boundaries.

<a id="u-idn-003"></a>

**U-IDN-003** **Distribution:** Open-source application.

<a id="u-idn-004"></a>

**U-IDN-004** Mantra is intended to be a complete manga, comic and novel reader, library manager and tracker.

## Reference Applications

<a id="u-ref-001"></a>

**U-REF-001** - Zangetsu: https://github.com/Spyou/Zangetsu — animations, UI components, menus, discovery, reader functionality and features.

<a id="u-ref-002"></a>

**U-REF-002** - Exquisive: https://exquisive-mun.vercel.app/ — typography, fonts and color schemes.

<a id="u-ref-003"></a>

**U-REF-003** - Kotatsu-Redo — downloading implementation, source comparison and chapter management.

<a id="u-ref-004"></a>

**U-REF-004** - Kotatsu Reader — reading functionality and customization.

<a id="u-ref-005"></a>

**U-REF-005** - Mangayomi — extensions, interoperability and backup migration.

<a id="u-ref-006"></a>

**U-REF-006** Mantra must achieve or exceed their combined relevant feature coverage, including smaller quality-of-life features, except where explicitly conflicting with these requirements.

<a id="u-ref-007"></a>

**U-REF-007** Respect applicable licenses. Mantra must have a distinctive identity rather than feel like a clone or reskin.

## Platforms and Performance

Android is the immediate implementation target, with:

<a id="u-plt-001"></a>

**U-PLT-001** - arm64-v8a APK.

<a id="u-plt-002"></a>

**U-PLT-002** - armeabi-v7a APK.

<a id="u-plt-003"></a>

**U-PLT-003** - Universal APK.

<a id="u-plt-004"></a>

**U-PLT-004** Support the widest practical range of Android versions and devices, including devices without Google Play Services wherever feasible.

<a id="u-plt-005"></a>

**U-PLT-005** Future expansion may include Windows, Linux, macOS, iOS and iPadOS. Keep Android-specific implementation and planning separate from platform-independent specifications and contracts.

<a id="u-plt-006"></a>

**U-PLT-006** Mantra must be exceptionally fast, responsive and lightweight even on extremely weak, outdated, low-memory hardware.

<a id="u-plt-007"></a>

**U-PLT-007** Treat low-end devices as primary development targets. Optimize startup, RAM, CPU, GPU, battery, installation size, storage, image rendering, database operations, network usage, synchronization and background activity throughout development.

<a id="u-plt-008"></a>

**U-PLT-008** Define measurable performance budgets, low-end hardware profiles and regression benchmarks.

<a id="u-plt-009"></a>

**U-PLT-009** Use adaptive rendering and resource management to maintain responsiveness without unnecessarily sacrificing functionality or visual quality.

<a id="u-plt-010"></a>

**U-PLT-010** Maintain offline-first behavior, modularity, reliability, secure storage and interruption recovery.

<a id="u-plt-011"></a>

**U-PLT-011** Do not require a proprietary backend or user-hosted synchronization server.

## Media Categories

Mantra has two primary media categories:

<a id="u-med-001"></a>

**U-MED-001** - Comics: manga, manhwa, manhua, comics and webtoons.

<a id="u-med-002"></a>

**U-MED-002** - Novels: novels, web novels, books and ebooks.

<a id="u-med-003"></a>

**U-MED-003** Unless explicitly inapplicable, all features must work for both categories.

## Discovery, Extensions and Canonical Titles

<a id="u-cat-001"></a>

**U-CAT-001** Discovery resembles Zangetsu's Home page, but content originates exclusively from extensions and official sources explicitly enabled by the user.

<a id="u-cat-002"></a>

**U-CAT-002** Aggregate content into a unified, deduplicated catalog.

<a id="u-cat-003"></a>

**U-CAT-003** For example, if Atsumaru and Weeb Central both contain Dungeon Reset, display only one canonical title. Titles exclusive to individual sources remain discoverable.

<a id="u-cat-004"></a>

**U-CAT-004** Define reliable canonical media identities, source mappings, title normalization, aliases, metadata reconciliation, edition and language distinctions, and safeguards against incorrect merges.

<a id="u-cat-005"></a>

**U-CAT-005** Discovery, search, library, tracking and reading progress should operate on canonical titles.

<a id="u-cat-006"></a>

**U-CAT-006** Provide a default metadata source selector specifically within Extensions settings.

<a id="u-cat-007"></a>

**U-CAT-007** Media details display synopsis, cover and metadata from the configured default metadata source, with appropriate fallback behavior.

When Read is pressed for the first time:

<a id="u-cat-008"></a>

**U-CAT-008** - Display all compatible sources containing that title.

<a id="u-cat-009"></a>

**U-CAT-009** - Rank them by available unique chapter count.

<a id="u-cat-010"></a>

**U-CAT-010** - Place the highest-coverage source first with a star.

<a id="u-cat-011"></a>

**U-CAT-011** - Display relative chapter deficits beside the other sources, such as -1 or -2, following Kotatsu-Redo's approach.

<a id="u-cat-012"></a>

**U-CAT-012** - Persist the selected source as the preferred reading source for that title.

<a id="u-cat-013"></a>

**U-CAT-013** Metadata preference and reading source preference must remain independent.

<a id="u-cat-014"></a>

**U-CAT-014** During continuous reading and scrolling, detect unavailable intermediate chapters instead of silently skipping them.

<a id="u-cat-015"></a>

**U-CAT-015** Display an inline prompt at the relevant chapter boundary, such as "Chapter 21 is missing. Load from another source?"

<a id="u-cat-016"></a>

**U-CAT-016** Allow the user to select an alternative compatible source and continue reading with minimal disruption. Temporary chapter-level substitutions must not automatically overwrite the title's preferred reading source.

<a id="u-cat-017"></a>

**U-CAT-017** Handle inconsistent chapter numbering, volumes, special chapters, translations and editions.

<a id="u-cat-018"></a>

**U-CAT-018** Provide secure, extensible extension installation, configuration, enabling, disabling, updating and removal.

<a id="u-cat-019"></a>

**U-CAT-019** Support compatibility with established extension ecosystems wherever technically and legally feasible.

## Official Sources

<a id="u-off-001"></a>

**U-OFF-001** Provide a dedicated searchable Official Sources section for legitimate paid and free providers.

<a id="u-off-002"></a>

**U-OFF-002** **Coverage of the 50 most widely used official comic, manga, manhwa, manhua, webtoon, novel and ebook platforms is a mandatory launch objective.**

<a id="u-off-003"></a>

**U-OFF-003** Identify these providers using credible popularity, readership and regional availability information.

<a id="u-off-004"></a>

**U-OFF-004** Design an architecture supporting hundreds of additional providers.

<a id="u-off-005"></a>

**U-OFF-005** Support authorized account authentication, subscriptions, purchased content, catalog browsing and reading wherever permitted.

<a id="u-off-006"></a>

**U-OFF-006** Prioritize authorized native integrations. Where unavailable, provide the closest permitted alternative, such as official reader access or deep linking.

<a id="u-off-007"></a>

**U-OFF-007** Do not silently exclude difficult providers, fabricate capabilities, bypass DRM, circumvent paywalls or violate access controls.

<a id="u-off-008"></a>

**U-OFF-008** Maintain a provider compatibility matrix distinguishing full integration, partial integration and external access.

## Readers and Local Content

<a id="u-rdr-001"></a>

**U-RDR-001** Achieve or exceed the combined relevant reader functionality of Zangetsu and Kotatsu Reader.

<a id="u-rdr-002"></a>

**U-RDR-002** Include reading modes, gestures, customization, accessibility, bookmarks, progress restoration, preloading, offline reading and smaller quality-of-life features identified during research.

<a id="u-rdr-003"></a>

**U-RDR-003** Support local content imports and relevant formats, including CBZ, CBR, CB7, EPUB, PDF, TXT, MOBI and AZW3 wherever technically feasible and legally accessible.

<a id="u-rdr-004"></a>

**U-RDR-004** Reader engines must remain highly efficient when handling large chapters, high-resolution images and lengthy novels.

<a id="u-rdr-005"></a>

**U-RDR-005** Do not display publication dates beneath chapter names.

## Downloads

<a id="u-dld-001"></a>

**U-DLD-001** Investigate Kotatsu-Redo's actual downloading implementation and reproduce its functional behavior, architecture and reliability as closely as technically and legally possible.

<a id="u-dld-002"></a>

**U-DLD-002** Do not substitute a simplistic generic downloading system.

Support:

<a id="u-dld-003"></a>

**U-DLD-003** - Long-pressing chapter names or numbers to download.

<a id="u-dld-004"></a>

**U-DLD-004** - Individual and multiple chapter downloads.

<a id="u-dld-005"></a>

**U-DLD-005** - Entire-title downloads.

<a id="u-dld-006"></a>

**U-DLD-006** - Persistent queues, retries, cancellation and resumability.

<a id="u-dld-007"></a>

**U-DLD-007** - Recovery after application termination or device restart.

<a id="u-dld-008"></a>

**U-DLD-008** - Efficient concurrency, storage management and duplicate prevention.

<a id="u-dld-009"></a>

**U-DLD-009** - Dedicated Downloads page.

<a id="u-dld-010"></a>

**U-DLD-010** - Reliable offline reading.

<a id="u-dld-011"></a>

**U-DLD-011** Apply equivalent functionality to Comics and Novels.

## Library, Tracking and Favorites

<a id="u-lib-001"></a>

**U-LIB-001** Mantra is intended to be the complete tracker-cum-reader. Do not integrate external tracking services.

Library categories:

<a id="u-lib-002"></a>

**U-LIB-002** - Plan to Read.

<a id="u-lib-003"></a>

**U-LIB-003** - Reading.

<a id="u-lib-004"></a>

**U-LIB-004** - On Hold.

<a id="u-lib-005"></a>

**U-LIB-005** - Completed.

<a id="u-lib-006"></a>

**U-LIB-006** - Dropped.

<a id="u-lib-007"></a>

**U-LIB-007** A canonical title may occupy only one category at a time.

<a id="u-lib-008"></a>

**U-LIB-008** When users begin reading a title, ask whether they want to add it to Reading. Respect their choice.

<a id="u-lib-009"></a>

**U-LIB-009** Long-pressing any title must provide category assignment, reassignment, removal, favorite and unfavorite actions.

<a id="u-lib-010"></a>

**U-LIB-010** Favorites are independent of reading categories and appear in a separate dedicated tab.

## Updates and Notifications

Check titles in Reading and Completed:

<a id="u-upd-001"></a>

**U-UPD-001** - Whenever the application starts.

<a id="u-upd-002"></a>

**U-UPD-002** - Approximately every three hours through OS-compliant background scheduling, including when the visible application window is closed, subject to Android restrictions.

<a id="u-upd-003"></a>

**U-UPD-003** Notify users of newly available chapter counts per title.

<a id="u-upd-004"></a>

**U-UPD-004** Completed titles receive priority notifications. Other categories must not receive automatic chapter update notifications.

<a id="u-upd-005"></a>

**U-UPD-005** Deduplicate notifications and minimize polling, network and battery overhead.

## Statistics

<a id="u-sta-001"></a>

**U-STA-001** Provide a dedicated Statistics page displaying actual reading time per individual title and per media category.

<a id="u-sta-002"></a>

**U-STA-002** Include relevant aggregate reading activity and history. Exclude inactive time and prevent artificially inflated statistics.

## Incognito

Provide two incognito modes:

<a id="u-inc-001"></a>

**U-INC-001** - Persistent but isolated incognito data.

<a id="u-inc-002"></a>

**U-INC-002** - Entirely ephemeral sessions with no retained browsing or reading activity.

<a id="u-inc-003"></a>

**U-INC-003** Prevent unintended leakage into ordinary reading history, library state, statistics, notifications or cloud synchronization.

## Cloud Synchronization

<a id="u-syn-001"></a>

**U-SYN-001** Provide optional synchronization through popular free cloud storage services, initially Google Drive and OneDrive, without requiring a dedicated synchronization server.

<a id="u-syn-002"></a>

**U-SYN-002** Design an extensible provider interface for additional cloud services.

Synchronize:

<a id="u-syn-003"></a>

**U-SYN-003** - Library categories and favorites.

<a id="u-syn-004"></a>

**U-SYN-004** - Reading progress and history.

<a id="u-syn-005"></a>

**U-SYN-005** - Statistics.

<a id="u-syn-006"></a>

**U-SYN-006** - Preferences and settings.

<a id="u-syn-007"></a>

**U-SYN-007** - Extension manifests, versions, configurations and safely restorable installation state.

<a id="u-syn-008"></a>

**U-SYN-008** - Preferred sources and canonical source mappings.

<a id="u-syn-009"></a>

**U-SYN-009** - Other necessary persistent application data.

<a id="u-syn-010"></a>

**U-SYN-010** Provide optional synchronization of supported downloaded and imported content files, including file selection, incremental transfers and cross-device restoration.

<a id="u-syn-011"></a>

**U-SYN-011** Use hidden application-specific storage wherever supported, including Google Drive's appDataFolder.

<a id="u-syn-012"></a>

**U-SYN-012** Where supported, users should only manage or delete this hidden data through the cloud provider's storage management interface or Mantra itself, similar to WhatsApp backups.

<a id="u-syn-013"></a>

**U-SYN-013** Where equivalent hidden storage is unavailable, define the closest secure app-specific alternative and document the limitation.

<a id="u-syn-014"></a>

**U-SYN-014** Check pending local and remote changes whenever Mantra starts.

<a id="u-syn-015"></a>

**U-SYN-015** Define highly efficient, compressed, incremental, bidirectional synchronization with minimal cloud storage usage and network transfers.

<a id="u-syn-016"></a>

**U-SYN-016** Include conflict resolution, deletion propagation, version compatibility, offline change queues, corruption recovery and multi-device consistency.

<a id="u-syn-017"></a>

**U-SYN-017** Never synchronize unnecessary caches, plaintext credentials or ephemeral incognito activity. Respect provider-specific content restrictions.

## Backup Import and Migration

<a id="u-mig-001"></a>

**U-MIG-001** Support importing backups from Mangayomi, Zangetsu, Kotatsu, Kotatsu-Redo and other widely used compatible readers.

<a id="u-mig-002"></a>

**U-MIG-002** Investigate their actual backup formats.

Import flow:

<a id="u-mig-003"></a>

**U-MIG-003** 1. Recover available metadata, progress and source information.

<a id="u-mig-004"></a>

**U-MIG-004** 2. Match imported titles against enabled sources.

<a id="u-mig-005"></a>

**U-MIG-005** 3. Present matched titles individually for classification.

<a id="u-mig-006"></a>

**U-MIG-006** 4. Display the cover on the left, title on the right and color-coded reading categories below the title.

<a id="u-mig-007"></a>

**U-MIG-007** 5. Allow category assignment for each title.

<a id="u-mig-008"></a>

**U-MIG-008** 6. Present unmatched titles in a separate list at the end.

<a id="u-mig-009"></a>

**U-MIG-009** 7. Preserve recoverable information and allow later resolution.

<a id="u-mig-010"></a>

**U-MIG-010** Handle duplicates, malformed backups, interrupted imports, partial migrations and incorrect matches safely.

## Visual Identity

<a id="u-vis-001"></a>

**U-VIS-001** Use Exquisive's verified typography and color schemes, alongside Zangetsu-inspired UI components, animations, layouts and menus.

<a id="u-vis-002"></a>

**U-VIS-002** Define an original Mantra visual identity, production-ready logo, launcher icons, required Android asset variants, typography, iconography and consistent design system.

## Signature Media Navigation Wheel

<a id="u-whl-001"></a>

**U-WHL-001** During first-launch onboarding, ask whether users primarily operate their phone with their left or right hand.

<a id="u-whl-002"></a>

**U-WHL-002** Place a vertically oriented navigation wheel at the middle of the corresponding screen edge.

<a id="u-whl-003"></a>

**U-WHL-003** The wheel switches between Comics and Novels.

It must:

<a id="u-whl-004"></a>

**U-WHL-004** - Rotate infinitely in either direction.

<a id="u-whl-005"></a>

**U-WHL-005** - Feel physically weighted while spinning.

<a id="u-whl-006"></a>

**U-WHL-006** - Use believable inertia, momentum, friction and snapping.

<a id="u-whl-007"></a>

**U-WHL-007** - Provide synchronized, configurable sound and haptic feedback.

<a id="u-whl-008"></a>

**U-WHL-008** - Have smooth, dynamic and responsive animations.

<a id="u-whl-009"></a>

**U-WHL-009** - Handle interrupted gestures naturally.

<a id="u-whl-010"></a>

**U-WHL-010** When the user finishes rotating it and it settles, the wheel must visually retract into the application's surface, as though fading into the screen itself.

<a id="u-whl-011"></a>

**U-WHL-011** It must NOT fall, slide or translate downwards.

<a id="u-whl-012"></a>

**U-WHL-012** The wheel disappears completely while the selected media category label remains visible until reactivation.

<a id="u-whl-013"></a>

**U-WHL-013** Define appropriate opacity, scale and subtle depth-like effects, along with activation, reactivation and reduced-motion behavior.

## Library Navigation Wheel

<a id="u-lwh-001"></a>

**U-LWH-001** Place a similar horizontally oriented wheel at the top center of the Library.

<a id="u-lwh-002"></a>

**U-LWH-002** It switches between the five reading categories, with the displayed title cards rotating or transitioning in synchronization with the wheel.

<a id="u-lwh-003"></a>

**U-LWH-003** Favorites remain independently accessible.

## General Navigation

<a id="u-nav-001"></a>

**U-NAV-001** - Library is the default landing page whenever switching between Comics and Novels.

<a id="u-nav-002"></a>

**U-NAV-002** - Provide a compact bottom control for switching between Library and Discovery.

<a id="u-nav-003"></a>

**U-NAV-003** - Discovery resembles Zangetsu's Home but uses Mantra's unified catalog.

<a id="u-nav-004"></a>

**U-NAV-004** - Provide a handedness-aware hamburger menu near the top containing Statistics, Extensions, Settings, Downloads and incognito controls.

<a id="u-nav-005"></a>

**U-NAV-005** - Define its placement relative to handedness and the media wheel.

<a id="u-nav-006"></a>

**U-NAV-006** - Provide an option to disable both wheels and use conventional Zangetsu-inspired navigation.

<a id="u-nav-007"></a>

**U-NAV-007** - Include meaningful application settings, accessibility options, reduced-motion controls and adaptive performance settings.

## Cover Images

<a id="u-cov-001"></a>

**U-COV-001** Ordinary title cards use extremely compact compressed thumbnails matched to actual rendered card resolution and device density.

<a id="u-cov-002"></a>

**U-COV-002** Avoid downloading, decoding or storing unnecessarily large covers.

<a id="u-cov-003"></a>

**U-COV-003** Load suitable imagery on media details pages. Fetch the higher-resolution original from the source when the user explicitly enlarges a cover.

<a id="u-cov-004"></a>

**U-COV-004** Define efficient caching, eviction, placeholders and offline behavior.

## Onboarding

<a id="u-onb-001"></a>

**U-ONB-001** Provide a concise, interactive first-launch tutorial covering handedness, both wheels, Library/Discovery switching, source selection, reading, downloading and essential controls.

<a id="u-onb-002"></a>

**U-ONB-002** Use preloaded demonstration content for the download tutorial.

<a id="u-onb-003"></a>

**U-ONB-003** The tutorial must work offline and be skippable and replayable.
