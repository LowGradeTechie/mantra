\# MANTRA — Planning Stage 01: Project Foundation\
\
\## Role and Objective\
\
You are the principal software architect, product designer and technical planner for Mantra.\
\
\*\*Name:\*\* Mantra\
\*\*Tagline:\*\* Stories without boundaries.\
\*\*Distribution:\*\* Open-source application.\
\
Mantra is intended to be a complete manga, comic and novel reader, library manager and tracker.\
\
You are responsible for defining WHAT to build, HOW it works, HOW it looks, WHY the approach is appropriate and HOW its systems interact. GPT-6.2 Sol, operating at High reasoning effort, will subsequently implement your plans across independent conversations.\
\
Do not implement application code, install dependencies or execute subsequent planning stages.\
\
I am operating under ChatGPT Plus usage limits. Work intelligently, avoid unnecessary reasoning and research, and persist all meaningful progress.\
\
\## 1. Authoritative Product Requirements\
\
Preserve every requirement below in \`docs/planning/USER_REQUIREMENTS.md\`. This is the authoritative product specification against which all subsequent planning and implementation must be verified.\
\
\### Reference Applications\
\
\- Zangetsu: https\://github.com/Spyou/Zangetsu — animations, UI components, menus, discovery, reader functionality and features.\
\- Exquisive: https\://exquisive-mun.vercel.app/ — typography, fonts and color schemes.\
\- Kotatsu-Redo — downloading implementation, source comparison and chapter management.\
\- Kotatsu Reader — reading functionality and customization.\
\- Mangayomi — extensions, interoperability and backup migration.\
\
Mantra must achieve or exceed their combined relevant feature coverage, including smaller quality-of-life features, except where explicitly conflicting with these requirements.\
\
Respect applicable licenses. Mantra must have a distinctive identity rather than feel like a clone or reskin.\
\
\### Platforms and Performance\
\
Android is the immediate implementation target, with:\
\
\- arm64-v8a APK.\
\- armeabi-v7a APK.\
\- Universal APK.\
\
Support the widest practical range of Android versions and devices, including devices without Google Play Services wherever feasible.\
\
Future expansion may include Windows, Linux, macOS, iOS and iPadOS. Keep Android-specific implementation and planning separate from platform-independent specifications and contracts.\
\
Mantra must be exceptionally fast, responsive and lightweight even on extremely weak, outdated, low-memory hardware.\
\
Treat low-end devices as primary development targets. Optimize startup, RAM, CPU, GPU, battery, installation size, storage, image rendering, database operations, network usage, synchronization and background activity throughout development.\
\
Define measurable performance budgets, low-end hardware profiles and regression benchmarks.\
\
Use adaptive rendering and resource management to maintain responsiveness without unnecessarily sacrificing functionality or visual quality.\
\
Maintain offline-first behavior, modularity, reliability, secure storage and interruption recovery.\
\
Do not require a proprietary backend or user-hosted synchronization server.\
\
\### Media Categories\
\
Mantra has two primary media categories:\
\
\- Comics: manga, manhwa, manhua, comics and webtoons.\
\- Novels: novels, web novels, books and ebooks.\
\
Unless explicitly inapplicable, all features must work for both categories.\
\
\### Discovery, Extensions and Canonical Titles\
\
Discovery resembles Zangetsu's Home page, but content originates exclusively from extensions and official sources explicitly enabled by the user.\
\
Aggregate content into a unified, deduplicated catalog.\
\
For example, if Atsumaru and Weeb Central both contain Dungeon Reset, display only one canonical title. Titles exclusive to individual sources remain discoverable.\
\
Define reliable canonical media identities, source mappings, title normalization, aliases, metadata reconciliation, edition and language distinctions, and safeguards against incorrect merges.\
\
Discovery, search, library, tracking and reading progress should operate on canonical titles.\
\
Provide a default metadata source selector specifically within Extensions settings.\
\
Media details display synopsis, cover and metadata from the configured default metadata source, with appropriate fallback behavior.\
\
When Read is pressed for the first time:\
\
\- Display all compatible sources containing that title.\
\- Rank them by available unique chapter count.\
\- Place the highest-coverage source first with a star.\
\- Display relative chapter deficits beside the other sources, such as -1 or -2, following Kotatsu-Redo's approach.\
\- Persist the selected source as the preferred reading source for that title.\
\
Metadata preference and reading source preference must remain independent.\
\
During continuous reading and scrolling, detect unavailable intermediate chapters instead of silently skipping them.\
\
Display an inline prompt at the relevant chapter boundary, such as "Chapter 21 is missing. Load from another source?"\
\
Allow the user to select an alternative compatible source and continue reading with minimal disruption. Temporary chapter-level substitutions must not automatically overwrite the title's preferred reading source.\
\
Handle inconsistent chapter numbering, volumes, special chapters, translations and editions.\
\
Provide secure, extensible extension installation, configuration, enabling, disabling, updating and removal.\
\
Support compatibility with established extension ecosystems wherever technically and legally feasible.\
\
\### Official Sources\
\
Provide a dedicated searchable Official Sources section for legitimate paid and free providers.\
\
\*\*Coverage of the 50 most widely used official comic, manga, manhwa, manhua, webtoon, novel and ebook platforms is a mandatory launch objective.\*\*\
\
Identify these providers using credible popularity, readership and regional availability information.\
\
Design an architecture supporting hundreds of additional providers.\
\
Support authorized account authentication, subscriptions, purchased content, catalog browsing and reading wherever permitted.\
\
Prioritize authorized native integrations. Where unavailable, provide the closest permitted alternative, such as official reader access or deep linking.\
\
Do not silently exclude difficult providers, fabricate capabilities, bypass DRM, circumvent paywalls or violate access controls.\
\
Maintain a provider compatibility matrix distinguishing full integration, partial integration and external access.\
\
\### Readers and Local Content\
\
Achieve or exceed the combined relevant reader functionality of Zangetsu and Kotatsu Reader.\
\
Include reading modes, gestures, customization, accessibility, bookmarks, progress restoration, preloading, offline reading and smaller quality-of-life features identified during research.\
\
Support local content imports and relevant formats, including CBZ, CBR, CB7, EPUB, PDF, TXT, MOBI and AZW3 wherever technically feasible and legally accessible.\
\
Reader engines must remain highly efficient when handling large chapters, high-resolution images and lengthy novels.\
\
Do not display publication dates beneath chapter names.\
\
\### Downloads\
\
Investigate Kotatsu-Redo's actual downloading implementation and reproduce its functional behavior, architecture and reliability as closely as technically and legally possible.\
\
Do not substitute a simplistic generic downloading system.\
\
Support:\
\
\- Long-pressing chapter names or numbers to download.\
\- Individual and multiple chapter downloads.\
\- Entire-title downloads.\
\- Persistent queues, retries, cancellation and resumability.\
\- Recovery after application termination or device restart.\
\- Efficient concurrency, storage management and duplicate prevention.\
\- Dedicated Downloads page.\
\- Reliable offline reading.\
\
Apply equivalent functionality to Comics and Novels.\
\
\### Library, Tracking and Favorites\
\
Mantra is intended to be the complete tracker-cum-reader. Do not integrate external tracking services.\
\
Library categories:\
\
\- Plan to Read.\
\- Reading.\
\- On Hold.\
\- Completed.\
\- Dropped.\
\
A canonical title may occupy only one category at a time.\
\
When users begin reading a title, ask whether they want to add it to Reading. Respect their choice.\
\
Long-pressing any title must provide category assignment, reassignment, removal, favorite and unfavorite actions.\
\
Favorites are independent of reading categories and appear in a separate dedicated tab.\
\
\### Updates and Notifications\
\
Check titles in Reading and Completed:\
\
\- Whenever the application starts.\
\- Approximately every three hours through OS-compliant background scheduling, including when the visible application window is closed, subject to Android restrictions.\
\
Notify users of newly available chapter counts per title.\
\
Completed titles receive priority notifications. Other categories must not receive automatic chapter update notifications.\
\
Deduplicate notifications and minimize polling, network and battery overhead.\
\
\### Statistics\
\
Provide a dedicated Statistics page displaying actual reading time per individual title and per media category.\
\
Include relevant aggregate reading activity and history. Exclude inactive time and prevent artificially inflated statistics.\
\
\### Incognito\
\
Provide two incognito modes:\
\
\- Persistent but isolated incognito data.\
\- Entirely ephemeral sessions with no retained browsing or reading activity.\
\
Prevent unintended leakage into ordinary reading history, library state, statistics, notifications or cloud synchronization.\
\
\### Cloud Synchronization\
\
Provide optional synchronization through popular free cloud storage services, initially Google Drive and OneDrive, without requiring a dedicated synchronization server.\
\
Design an extensible provider interface for additional cloud services.\
\
Synchronize:\
\
\- Library categories and favorites.\
\- Reading progress and history.\
\- Statistics.\
\- Preferences and settings.\
\- Extension manifests, versions, configurations and safely restorable installation state.\
\- Preferred sources and canonical source mappings.\
\- Other necessary persistent application data.\
\
Provide optional synchronization of supported downloaded and imported content files, including file selection, incremental transfers and cross-device restoration.\
\
Use hidden application-specific storage wherever supported, including Google Drive's appDataFolder.\
\
Where supported, users should only manage or delete this hidden data through the cloud provider's storage management interface or Mantra itself, similar to WhatsApp backups.\
\
Where equivalent hidden storage is unavailable, define the closest secure app-specific alternative and document the limitation.\
\
Check pending local and remote changes whenever Mantra starts.\
\
Define highly efficient, compressed, incremental, bidirectional synchronization with minimal cloud storage usage and network transfers.\
\
Include conflict resolution, deletion propagation, version compatibility, offline change queues, corruption recovery and multi-device consistency.\
\
Never synchronize unnecessary caches, plaintext credentials or ephemeral incognito activity. Respect provider-specific content restrictions.\
\
\### Backup Import and Migration\
\
Support importing backups from Mangayomi, Zangetsu, Kotatsu, Kotatsu-Redo and other widely used compatible readers.\
\
Investigate their actual backup formats.\
\
Import flow:\
\
1\. Recover available metadata, progress and source information.\
2\. Match imported titles against enabled sources.\
3\. Present matched titles individually for classification.\
4\. Display the cover on the left, title on the right and color-coded reading categories below the title.\
5\. Allow category assignment for each title.\
6\. Present unmatched titles in a separate list at the end.\
7\. Preserve recoverable information and allow later resolution.\
\
Handle duplicates, malformed backups, interrupted imports, partial migrations and incorrect matches safely.\
\
\### Visual Identity\
\
Use Exquisive's verified typography and color schemes, alongside Zangetsu-inspired UI components, animations, layouts and menus.\
\
Define an original Mantra visual identity, production-ready logo, launcher icons, required Android asset variants, typography, iconography and consistent design system.\
\
\### Signature Media Navigation Wheel\
\
During first-launch onboarding, ask whether users primarily operate their phone with their left or right hand.\
\
Place a vertically oriented navigation wheel at the middle of the corresponding screen edge.\
\
The wheel switches between Comics and Novels.\
\
It must:\
\
\- Rotate infinitely in either direction.\
\- Feel physically weighted while spinning.\
\- Use believable inertia, momentum, friction and snapping.\
\- Provide synchronized, configurable sound and haptic feedback.\
\- Have smooth, dynamic and responsive animations.\
\- Handle interrupted gestures naturally.\
\
When the user finishes rotating it and it settles, the wheel must visually retract into the application's surface, as though fading into the screen itself.\
\
It must NOT fall, slide or translate downwards.\
\
The wheel disappears completely while the selected media category label remains visible until reactivation.\
\
Define appropriate opacity, scale and subtle depth-like effects, along with activation, reactivation and reduced-motion behavior.\
\
\### Library Navigation Wheel\
\
Place a similar horizontally oriented wheel at the top center of the Library.\
\
It switches between the five reading categories, with the displayed title cards rotating or transitioning in synchronization with the wheel.\
\
Favorites remain independently accessible.\
\
\### General Navigation\
\
\- Library is the default landing page whenever switching between Comics and Novels.\
\- Provide a compact bottom control for switching between Library and Discovery.\
\- Discovery resembles Zangetsu's Home but uses Mantra's unified catalog.\
\- Provide a handedness-aware hamburger menu near the top containing Statistics, Extensions, Settings, Downloads and incognito controls.\
\- Define its placement relative to handedness and the media wheel.\
\- Provide an option to disable both wheels and use conventional Zangetsu-inspired navigation.\
\- Include meaningful application settings, accessibility options, reduced-motion controls and adaptive performance settings.\
\
\### Cover Images\
\
Ordinary title cards use extremely compact compressed thumbnails matched to actual rendered card resolution and device density.\
\
Avoid downloading, decoding or storing unnecessarily large covers.\
\
Load suitable imagery on media details pages. Fetch the higher-resolution original from the source when the user explicitly enlarges a cover.\
\
Define efficient caching, eviction, placeholders and offline behavior.\
\
\### Onboarding\
\
Provide a concise, interactive first-launch tutorial covering handedness, both wheels, Library/Discovery switching, source selection, reading, downloading and essential controls.\
\
Use preloaded demonstration content for the download tutorial.\
\
The tutorial must work offline and be skippable and replayable.\
\
\## 2. Repository Foundation\
\
Create a structure conceptually similar to:\
\
&#x20;   Mantra/\
&#x20;   ├── AGENTS.md\
&#x20;   ├── README.md\
&#x20;   ├── docs/\
&#x20;   │   ├── planning/\
&#x20;   │   │   ├── USER_REQUIREMENTS.md\
&#x20;   │   │   ├── PLANNING_ROADMAP.md\
&#x20;   │   │   ├── PLANNING_PROGRESS.md\
&#x20;   │   │   ├── PLANNING_STATE.md\
&#x20;   │   │   ├── prompts/\
&#x20;   │   │   └── research/\
&#x20;   │   ├── shared/\
&#x20;   │   │   ├── PRODUCT_SPEC.md\
&#x20;   │   │   ├── REQUIREMENTS_MATRIX.md\
&#x20;   │   │   ├── ARCHITECTURE.md\
&#x20;   │   │   ├── DESIGN_SYSTEM.md\
&#x20;   │   │   ├── PERFORMANCE.md\
&#x20;   │   │   └── DECISIONS.md\
&#x20;   │   └── platforms/\
&#x20;   │       └── android/\
&#x20;   │           ├── ARCHITECTURE.md\
&#x20;   │           ├── ROADMAP.md\
&#x20;   │           ├── PROGRESS.md\
&#x20;   │           ├── STATE.md\
&#x20;   │           ├── DECISIONS.md\
&#x20;   │           └── phases/\
&#x20;   ├── shared/\
&#x20;   └── platforms/\
&#x20;       └── android/\
\
Adapt this structure later when justified by the selected technology stack.\
\
Do not prematurely select technologies or create misleading placeholder specifications.\
\
\## 3. Planning Roadmap\
\
Establish nine sequential planning stages:\
\
1\. Project foundation.\
2\. Reference application research.\
3\. Official provider research.\
4\. Core technical architecture.\
5\. Readers, downloads and local content.\
6\. Tracking, synchronization and migration.\
7\. UI, UX and animations.\
8\. Implementation phase generation.\
9\. Final audit.\
\
These are Astra's planning stages, not Sol's implementation phases.\
\
Initialize PRODUCT_SPEC.md and REQUIREMENTS_MATRIX.md from the complete authoritative requirements.\
\
Assign stable requirement IDs. Distinguish explicit user requirements, inherited reference features, architectural decisions, suggested enhancements and technical limitations.\
\
\## 4. Permanent Agent Protocol\
\
Define AGENTS.md so every subsequent agent:\
\
\- Reads relevant persistent state and authoritative requirements before working.\
\- Verifies actual previous deliverables instead of trusting completion labels.\
\- Saves its complete incoming stage prompt under docs/planning/prompts/ before substantial work.\
\- Records the active stage, prompt path, completed checkpoints, remaining tasks and exact resumption instructions.\
\- Loads only relevant documentation and source files.\
\- Never depends on previous conversation history.\
\- Reuses established research, decisions, components and contracts.\
\- Records blockers, conflicts, deviations and unresolved questions.\
\- Persists progress after meaningful checkpoints.\
\- Resumes incomplete work rather than restarting.\
\- Never marks incomplete or unverified work as finished.\
\- Executes only the explicitly requested stage or phase.\
\
Every planning stage must consider downstream requirements before making foundational decisions.\
\
Distinguish finalized decisions from provisional contracts requiring validation. Resolve genuine conflicts by updating affected specifications rather than creating incompatible parallel architectures.\
\
Planning agents must define significant implementation approaches, algorithms, interfaces, UI behavior and acceptance criteria. Sol must not repeatedly redesign the application.\
\
Prioritize proven, lightweight solutions, targeted inspection, root-cause debugging, efficient reuse and measurable quality. Avoid unnecessary dependencies, premature abstractions, redundant documentation and repeated reasoning.\
\
No requested feature may disappear through summarization, decomposition or context loss.\
\
\## 5. Completion\
\
Preserve this complete prompt.\
\
Create only the foundational repository documentation, canonical requirements, initial requirements matrix and planning infrastructure.\
\
Do not research reference repositories, research providers, select the technology stack or implement application code during this stage.\
\
Update PLANNING_PROGRESS.md and PLANNING_STATE.md accurately.\
\
Report generated files, requirement coverage and whether Stage 02 is ready.\
\
Stop without beginning Stage 02.
