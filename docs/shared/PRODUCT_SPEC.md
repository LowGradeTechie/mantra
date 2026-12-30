# Mantra product specification

## Foundation baseline

Mantra brings discovery, reading and personal tracking together around a canonical title. The launch scope and longer-term objectives below follow the [authoritative requirements](../planning/USER_REQUIREMENTS.md). The [requirements matrix](REQUIREMENTS_MATRIX.md) gives each requirement a planning owner and an acceptance target. Scenarios are planned checks. Implementation and runtime evidence will be recorded as those checks run.

The Stage 07 presentation contract binds shared behavior to [Android navigation](../platforms/android/UI_NAVIGATION.md), [catalog, Library and settings](../platforms/android/UI_SCREENS.md), [readers and offline content](../platforms/android/UI_READING_SCREENS.md), [accounts and recovery](../platforms/android/UI_ACCOUNT_SCREENS.md), and [accessibility and acceptance](../platforms/android/UI_ACCEPTANCE.md). See the [canonical and inherited UI trace](REQUIREMENTS_MATRIX.md#stage-07-android-ui-coverage) for individual design and verification coverage.

## Product identity

Use Mantra and the tagline “Stories without boundaries.” throughout the reader, library and tracker. Distribute Mantra publicly as an open-source application.

Check release identity, distribution terms and the three product roles.

[Requirements U-IDN-001 through U-IDN-004](REQUIREMENTS_MATRIX.md#product-identity)

## Reference Applications

Build the parity inventory from actual source, deployed behavior and assets across all five references. Cover smaller interactions and account for intellectual property, license and asset permissions. Carry relevant behavior into Mantra's own identity.

The [Stage 02 evidence index](../planning/research/REFERENCE_HANDOFF.md) maps observed behavior to acceptance or an explicit scope boundary. Provisional architecture and physical device validation follow the owning stages.

[Requirements U-REF-001 through U-REF-008](REQUIREMENTS_MATRIX.md#reference-applications)

## Platforms and Performance

Deliver arm64-v8a, armeabi-v7a and universal APKs. The Android 6.0 (API 23) design floor retains older 32-bit devices while using platform-protected credentials. Core offline and reading workflows work without Play Services, with account and format availability evaluated per service and device. Portable contracts and domain rules support interoperability with future Windows, Linux, macOS, iOS and iPadOS installations. [Android architecture](../platforms/android/ARCHITECTURE.md) · [Portable contracts](ARCHITECTURE.md)

Make severely resource-constrained devices the primary performance targets throughout development. Measure cold and warm startup, memory, CPU and GPU, package and installed size, frame timing and input response, image work, large queries, reader loads and transitions, background downloads, battery, cache and storage, requests and bytes, sync, and process recovery. Keep work bounded and incremental, cache and initialize lazily where appropriate, virtualize large views, and adapt expensive rendering under load. Preserve secure storage, modularity and offline recovery without a dedicated backend.

Exercise all three APK variants, offline recovery and benchmark profiles, including a device without Play Services. The named weak-device budgets include p90 2.8 s cold local readiness, 900 ms warm readiness, 50 MiB stabilized idle PSS and 90 MiB p95 reader PSS. Physical acceptance follows the [mandatory budgets](PERFORMANCE.md#mandatory-release-budgets) and [Android protocol](../platforms/android/PERFORMANCE.md).

[Requirements U-PLT-001–015 and U-PER-001–014](REQUIREMENTS_MATRIX.md#platforms-and-performance)

## Media Categories

Apply shared flows to Comics and Novels. Record a reason for each media-specific exception.

Run each applicable acceptance scenario with both media categories.

[Requirements U-MED-001 through U-MED-003](REQUIREMENTS_MATRIX.md#media-categories)

## Discovery, Extensions and Canonical Titles

Discovery uses enabled extensions and official providers exclusively. Resolve each listing to a work and compatible edition using source mappings, normalized titles and aliases, metadata evidence and distinctions for language and translation. Provide a correction path for wrong merges. Discovery, search, Library, tracking, progress, statistics and sync share the canonical identity. A title found on only one source remains discoverable.

Put the global default metadata source in Extensions settings. In details, show the selected source's synopsis, cover and supported metadata with fallback and attribution. Place Read or Resume prominently below a cover-led title header with a compact row of relevant title actions. Use Overview and Chapters destinations with preserved navigation and an accessible expandable synopsis, metadata and related works where available. A loading, empty or failed source inventory leaves available details and other reading options visible. If all reading options are unavailable, show the reason and an available retry or source action. On the first Read action, look for every compatible source and show confirmed matches as they arrive, with scope and remaining search status. Rank by distinct available units, distinguish incomplete lower bounds and star the strongest observed coverage provisionally until the leader is proven. Show exact deficits only where comparable. Save an explicitly chosen reading source for that title independently of the metadata selection.

In continuous reading, a verified gap in the preferred inventory interrupts navigation at the correct boundary. With Chapters 21–23 absent, show “Chapter 21 is missing. Load from another source?” inline. A compatible substitute continues the reading session and records progress while retaining the title's permanent preference. Check volumes, decimals, specials, translations, editions and inconsistent numbering in both Comics and Novels.

Extension management spans install, configuration, enablement, updating and removal. Show origin, version, update provenance and requested permissions. Installation and restore require explicit trust and scope review. Recover an eligible prior version after a failed update. Use signed declarative recipes, an isolated evaluator and a bounded rights broker. Recognize documented source and backup hints, and support individually verified and permitted ports. [Identity and score rules](contracts/MEDIA_IDENTITY.md) · [Extension compatibility, isolation and restoration](contracts/SOURCES.md#declarative-extensions)

[Requirements U-CAT-001 through U-CAT-024](REQUIREMENTS_MATRIX.md#discovery-extensions-and-canonical-titles)

## Official Sources

Offer a dedicated searchable directory of legitimate free and paid manga, manhwa, manhua, comics, webtoons, novels, web novels, books and ebooks. All 50 of the most widely used official providers must have launch coverage under their legitimate access constraints. Select at the level of distinct reader-facing catalogs using credible readership, popularity, region and market relevance. A major provider stays in scope when permission or technical limitations constrain its integration. A consolidated service retains a searchable migration record and reopens its slot when its successor already occupies one. The broader rollout plans verified directory milestones of 100, 200 and 300 active providers, including paid platforms. Native and partial adapter work follows documented rights and acceptance. [Selection and lifecycle](../planning/research/OFFICIAL_PROVIDERS.md) · [Directory rollout](../planning/research/OFFICIAL_CATALOG_ROLLOUT.md)

Offer existing-account authentication, subscription and purchase access, browsing, search, reading and downloads where authorized. Prefer authorized native APIs and SDKs, followed by scoped partial operations such as permitted catalog search. Select an authorized official reader handoff when available, then a provider-published title, storefront, app listing or support route as appropriate. Treat official handoffs as user-initiated actions. Audit the roster, evidence, restrictions and path per provider. Record full native, partial and external access distinctly in the compatibility matrix and show the same classification in the app.

The current assessments include scoped catalog paths for Google Books volumes, Rakuten Kobo's Japanese catalog and Litres under its documented partner approval process. Store, Comics and serial-fiction providers without documented Mantra integration rights have official external routes. Batch 3 verifies text and comic scope in LINE Manga, Piccoma, Mecha Comic and Zebrack, with current prose coverage still pending for Shonen Jump+ and the Japanese Manga UP! app. Follow the matrix for scope, permission gates, lifecycle and acceptance status. [Compatibility matrix](../planning/research/OFFICIAL_PROVIDER_MATRIX.md) · [Batch 3 cases](../planning/research/OFFICIAL_PROVIDER_BATCH_03.md)

OFF-P-026–035 use official handoffs for ebookjapan, BOOK☆WALKER Japan, Comic Cmoa, Kakuyomu, Fanqie Novel, Qimao Free Novel, Shuqi Novel, iReader, WeRead and QQ Reading. Keep ebookjapan and LINE Manga identities distinct, and resolve the BOOK☆WALKER and iReader domestic scopes before offering an edition or changing a saved route. For a returning service such as Comic Cmoa, publish dated availability per action, including sign-in method, purchase, reader and automatic purchase where applicable. Preserve official support for unresolved actions. [Batch 4 compatibility](../planning/research/OFFICIAL_PROVIDER_MATRIX.md#batch-4) · [Batch 4 acceptance](../planning/research/OFFICIAL_PROVIDER_BATCH_04.md#shared-acceptance-and-open-evidence)

Potential provider upgrades require an operation-specific and deployable grant. BOOK☆WALKER's consumer feeds require scoped display and refresh rights and bounded ingest. Gate Fanqie's partner SDK on accepted permissions, data handling and isolation. For a permitted WeRead API path, obtain user authorization for the least privileged operation and delete scoped private results on disconnect or revocation as required. Yuewen's contract-controlled literature and comics interfaces need separate rights and a supported host or partner boundary. Preserve preview and purchased states, online content retention rules and image-link expiry independently. The core app and configured sync work without required custom infrastructure. [DEC-011](DECISIONS.md#dec-011--provider-authorization-and-recovery)

OFF-P-036–045 use official handoffs. Verify the current domestic catalog and exact title scope for mainland services. Tencent Animation & Comics keeps its ID under Yuewen and scopes QQ and WeChat entitlements independently. Use separate retail and serial routes for meb and readAwrite, including purchase and expiry labels, even where one account and wallet serve both. Apply Wattpad's reported paid-product changes after operator or eligible client confirmation of each operation. Use the provider's current age, market and client conditions for each title or paid action. [Batch 5 compatibility](../planning/research/OFFICIAL_PROVIDER_MATRIX.md#batch-5) · [Batch 5 acceptance](../planning/research/OFFICIAL_PROVIDER_BATCH_05.md#shared-acceptance-and-open-evidence)

Litres has a conditional catalog display path. Require partner approval and a supported deployment for each field, market and refresh or withdrawal rule. Enable only that approved scope and keep operator account, subscription, lending and reader actions on verified external routes until separately authorized. Treat eligible user-exported books as local files subject to the existing format and rights checks. [DEC-012](DECISIONS.md#dec-012--provider-catalog-and-entitlement-scope) · [Litres test cases](../planning/research/OFFICIAL_PROVIDER_BATCH_05.md#off-p-045)

The Stage 03 roster assesses 50 active launch catalogs and preserves the Korean Kakao Webtoon legacy record OFF-P-014 for migration into KakaoPage OFF-P-012. Lezhin Comics Korea fills the vacated slot under OFF-P-051. Show its Korean catalog under Comics with independent title links and wallet scope. Use Kakao's owned-shelf or support route for legacy users. Resolve any successor title through the corresponding KakaoPage edition and preserve saved local progress. [Cutoff and lineage](../planning/research/OFFICIAL_PROVIDERS.md#cutoff-review) · [Launch counts](../planning/research/OFFICIAL_PROVIDER_MATRIX.md#coverage-checkpoint)

The external paths for OFF-P-046–051 use the appropriate official market and reader. Distinguish Yandex Plus/family and Russian individual purchases, Storytel ebook and audio editions, and Skeelo's retail, partner, Premium and points entitlements. For YouScribe, verify the local offer and use the supported app fallback when the catalog is unavailable. For eBiblio, select the participating library network, grant term and supported reader using the edition's license, with separate LCP and Adobe paths. Resolve Lezhin's timed-free, rental and paid episode entitlements by Korean title, account and client. Show official offline only where established for that scope. [Batch 6 matrix](../planning/research/OFFICIAL_PROVIDER_MATRIX.md#batch-6) · [Batch 6 acceptance](../planning/research/OFFICIAL_PROVIDER_BATCH_06.md#shared-acceptance-and-open-evidence)

- **OFF-S-001 · Directory.** Search names and native-script aliases offline and filter by media, title language, region and access class. Mixed catalogs appear under both applicable categories. An empty result offers to clear filters. Show applicable region and device requirements without asking for precise location.
- **OFF-S-002 · Account access.** Offer Connect only for documented delegation. Start a provider-controlled consent session scoped to a provider, product, selected account and permitted operations. Validate callback, issuer, correlation, age/eligibility rules and granted scopes where applicable. Match reconnect and refresh to the active account. Use separate secure storage per provider and account. Disconnect revokes where supported and clears local tokens and private entitlements. Expiry prompts reconnection when needed. Keep provider passwords, passcodes, cookies and billing data within their official interfaces. Exclude secrets and restricted data from logs, backups and sync. A confidential client requirement stays blocked until an approved deployment satisfies U-PLT-011.
- **OFF-S-003 · Capability disclosure.** Resolve search, account, entitlements, reading, download and official handoff per operation for the selected edition, language, territory, account, device and license. Record documented, permission pending, denied, expired and unknown states with evidence scope. An unavailable action provides a reason and the best permitted official alternative. Display platform or age eligibility from provider evidence and delegate actual eligibility checks to the provider. Scope wallet credit, timed unlocks, billing renewals and purchase rights to the surfaces the operator confirms. Track current operating status separately from legal permission and summarize a phased recovery by confirmed operation.
- **OFF-S-004 · Extensibility.** Provider-specific implementations own sign-in, external identifiers, rights checks and response handling. Shared logic owns directory search, capability display, canonical mappings and preferences. Add a storefront as a verified directory record and exercise filtering with 500 provider records. The fixture demonstrates the storage contract. Device timing and any separately approved adapter remain release checks. [Provider architecture](contracts/SOURCES.md#official-directory-and-integration-reconciliation)
- **OFF-S-005 · Discovery.** Directory presence, sign-in and Discovery opt-in are independent. With all providers disabled, Discovery issues zero provider requests and contributes zero provider results. After opt-in, match authorized metadata by edition, media, language and identifiers while preserving provenance. Disablement stops polling and removes that contribution while retaining titles from other enabled sources. Keep restricted results in provider search if their display terms preclude merging.
- **OFF-S-006 · Source selection.** Rank readable, compatible chapter inventories only. Unknown coverage never becomes zero or a deficit. Show external actions with their destination and device, territory or account requirements. Separate preview, purchase, loan, subscription, native reading, provider offline access and local file import. Provider downloads may still require a connection. Label disconnected reading only for the verified title class, account and reader. Validate titles across episode, volume, magazine, text, comic adaptation and localized edition records before offering exact-title actions. Expired loans cease to authorize reading or re-download. Temporary substitutions preserve the title preference.
- **OFF-S-007 · Requests and isolation.** Scope calls and caches to the allowed operation, provider, product, territory and account where applicable. Keep provider credentials and storage inaccessible to extensions, other adapters and cloud clients. Each failed provider leaves local reading and all other sources available. Test independent quota/cancellation, bounded response parsing, auth expiry, malformed data and cross-account denial on the dated [provider performance and failure targets](../planning/research/OFFICIAL_CATALOG_ROLLOUT.md#provider-performance-and-failure-targets).
- **OFF-S-008 · Directory publication.** Load the bundled directory offline, validate each update and commit the snapshot atomically. Retain the previous valid version on interrupted or invalid updates. A catalog record carries no execution or credential grant. Count verified distinct active directory entries and actual integrated paths independently. Test 50 active launch records, phased expansion and controlled retirement at the [directory release gates](../planning/research/OFFICIAL_CATALOG_ROLLOUT.md#directory-release-gates-and-integration-queue).
- **OFF-S-009 · Operator transitions.** Preserve an ID for documented continuity, with verified successor and legacy aliases. When two records resolve to one reader-facing catalog, count one launch provider and keep affected user mappings traceable. Verify distinct store, account and language boundaries for same-brand regional services before combining destinations or counting additional coverage. Offer current publisher support for a legacy migration. Require edition evidence before offering a successor title. Account linking, subscription renewal and eligible hosted transfers remain in the provider UI unless separately delegated. Exercise changed or missing titles, expired access, failed migration and unlinked external accounts while preserving locally recorded progress. [Storefront and license scope](DECISIONS.md#dec-010--provider-storefront-and-license-scope)

[Requirements U-OFF-001 through U-OFF-009](REQUIREMENTS_MATRIX.md#official-sources) · [Shared provider acceptance](REQUIREMENTS_MATRIX.md#stage-03-provider-requirements)

## Readers and Local Content

Restore reading positions for local and source content. Both media get appropriate modes, gestures, navigation, customization, accessibility, bookmarks, preloading and offline reading. Comic modes include paged in both directions, spreads, vertical pages and continuous webtoons. Keep zoom, row stepping, crop, page preview, fit and color adjustment configurable, with retry and labeled equivalents for gesture actions. Provide local page masking and restoration where appropriate. Novels get scrolling and paged text, relative position anchors, bidi direction, font and spacing controls, tap/volume navigation, optional page turns and available read-aloud. Preserve system brightness, configurable keep-awake and orientation, and user control over auto-scroll. Offer chapter jumps, group/bookmark filters and a reversible order. Chapter-name rows omit publication dates beneath the name.

Use source-qualified, viewport-size comic sampling and native novel reflow with fixed pages for applicable EPUB/PDF. Import CBZ, CBR, CB7, EPUB, PDF, TXT, MOBI and AZW3 through their qualified format profiles, with clear unsupported, corrupt, protected and storage-recovery outcomes. Use exact revisioned locators for bookmarks and position. At a proven intermediate gap, offer a compatible available chapter inline and preserve the title's selected source. Accessible controls and failure handling apply equally to Comics and Novels. [Reader and source continuity](contracts/READERS.md) · [Local formats and manifest](contracts/LOCAL_CONTENT.md)

[Requirements U-RDR-001 through U-RDR-006](REQUIREMENTS_MATRIX.md#readers-and-local-content)

## Downloads

Long-press a chapter name or number to reach downloading. Provide a labeled equivalent and support individual, multi-select, ranged, next-N, branch and whole-title requests where applicable. Show queued, active, paused, waiting, failed, skipped/incomplete and completed work in Downloads, with usable retry, resume and cancellation. The durable queue derives from Kotatsu-Redo's bounded chapter/page pipeline, fault actions and incremental local publication. Use a validated per-chapter manifest, byte-range recovery only for the same verified representation and an indexed local read before eligible live sources. Preserve the prior ready revision through a failed replacement. Let users manage storage, clear queue history and explicitly select eligible offline content for optional cloud file synchronization. [Queue, controls and recovery](contracts/DOWNLOADS.md) · [Portable files](contracts/LOCAL_CONTENT.md#portable-content-manifest-v1)

Interrupt individual, batch and whole-title downloads in Comics and Novels, exercise app termination and device restart, and verify retry and offline reading. Validate failed and interrupted transfers and finalization with integrity of existing content.

[Requirements U-DLD-001 through U-DLD-012](REQUIREMENTS_MATRIX.md#downloads)

## Library, Tracking and Favorites

Mantra owns tracking for Comics and Novels without an external tracker. Each canonical title has at most one of Plan to Read, Reading, On Hold, Completed and Dropped. Favorites has a dedicated tab and independent membership. Long press or use the accessible action menu to assign, reassign or remove a category, and to favorite or unfavorite. Ask on first visible reading unless already in Reading. Preserve the response across later sessions and offer manual changes at any time. Chapters have independent read markers and edition-level positions. Title completion and reopening Reading are explicit choices. Provide list search, sort and counts and privacy-safe Recent/category shortcuts where supported. Keep Discover recommendation filtering and dismissal/Undo local to the allowed catalog. [Tracking behavior and corrections](contracts/TRACKING_AND_UPDATES.md#library-facts-and-commands)

Decline and revisit a title after restart, favorite it while uncategorized, assign and reassign it, and remove the category while retaining Favorites membership.

[Requirements U-LIB-001 through U-LIB-010](REQUIREMENTS_MATRIX.md#library-tracking-and-favorites)

## Updates and Notifications

Check Reading and Completed on open and start and approximately every three hours through Android's scheduler, including with the visible window closed. Startup coalesces fresh checks and recovers due work. System constraints can defer execution, and a force-stopped app waits for user reactivation. Report counts from verified new chapter availability, with a silent initial baseline and a durable in-app record. Completed gets priority; automatic alerts apply only to Reading and Completed. Respect device-level notification settings and provider access. [Updates and delivery](contracts/TRACKING_AND_UPDATES.md#eligible-update-work)

Exercise foreground reopen and OS deferral, then verify counts, eligible categories, deduplication and network, battery and processing costs.

[Requirements U-UPD-001 through U-UPD-005](REQUIREMENTS_MATRIX.md#updates-and-notifications)

## Statistics

Show active reading time in Statistics by canonical title, Comics and Novels, with aggregate activity and history. Use monotonic duration for visible eligible reading and stop at focus loss, inactivity or unavailable content. Combine reliably placed cross-device spans once, with separately visible device time when clocks cannot support a safe placement. Users can clear history and statistics independently. [Time accounting](contracts/STATISTICS_AND_INCOGNITO.md#counted-activity-and-retention)

Compare sessions containing idle and active intervals to title and category totals. Reconcile overlapping activity and retries from multiple devices.

[Requirements U-STA-001 through U-STA-003](REQUIREMENTS_MATRIX.md#statistics)

## Incognito

Offer persistent incognito in a separate private vault and ephemeral incognito with session-only memory. Keep private activity, credentials and extension/cache state scoped. Both modes are excluded from ordinary history, Library, Statistics, notices, backups and sync. Explain remote provider, external app and OS boundaries. [Isolation and cleanup](contracts/STATISTICS_AND_INCOGNITO.md#isolation-and-cleanup)

Exit and restart after reading in each mode and simulate process death. Inspect ordinary state, caches, retained private state and outbound changes.

[Requirements U-INC-001 through U-INC-004](REQUIREMENTS_MATRIX.md#incognito)

## Cloud Synchronization

Use optional existing free Google Drive and OneDrive accounts with extensible provider bindings. Sync categories, Favorites, positions and history, statistics, portable preferences, safe extension desires/configuration, preferred sources, canonical mappings and other allowlisted persistent records. Install or re-enable extension candidates only after registry, signer, integrity, compatibility and grant checks. Reconcile both directions at startup via durable offline queues, encrypted compressed changes and occasional portable checkpoints. Mantra keeps local operation independent of provider pairing. [Wire and data ownership](contracts/SYNC_PROTOCOL.md#record-serialization)

Use Google Drive's hidden appDataFolder and OneDrive's user-visible dedicated App Folder. Manage or delete Mantra data in Mantra or through the provider's supported management surface. OneDrive files can be changed directly by users, and scoped operations require personal-account qualification. Drive uses Google Play services on its documented Android path. Eligible downloads/imports are separately selected for sync, with estimates, caps, deduplication and verified restoration. [Provider and file behavior](contracts/CLOUD_STORAGE.md)

Reconcile two offline devices after conflicts, deletion, interruption and corruption. Check atomicity, schema versions, requests and bytes, account security and restore behavior. Provider content rights, plaintext credentials, unnecessary caches and ephemeral data constrain payload eligibility.

[Requirements U-SYN-001 through U-SYN-020](REQUIREMENTS_MATRIX.md#cloud-synchronization)

## Backup Import and Migration

Support version-qualified Mangayomi, Zangetsu, Kotatsu and Kotatsu-Redo, plus common Mihon/Tachiyomi comic records and LNReader novel backups. Recover metadata, progress and source information into isolated staging and match against enabled sources. Present matches one at a time, with cover left, title right and named color-coded category choices below. Commit each explicit classification independently. Preserve live progress by default and let users confirm corrections. Show recoverable unmatched records in a separate list at the end. [Adapters, matching and rollback](contracts/BACKUP_IMPORT.md)

Import versioned fixtures with duplicates, malformed data and ambiguous matches. Interrupt and resume classification.

[Requirements U-MIG-001 through U-MIG-010](REQUIREMENTS_MATRIX.md#backup-import-and-migration)

## Visual Identity

The original two-part Mantra mark is an M formed from angled pages. The design uses verified Exquisive warm light and near-black grounds, cranberry base accents, Inter Tight 3.004 Bold display and system sans body/fallback. Surface and text aliases ensure accessible contrast. Zangetsu informs the shared hierarchy for poster shelves, anchored Details, source-aware chapters and labeled navigation. Mantra uses solid surfaces, original styling and the two signature wheels. [Design system](DESIGN_SYSTEM.md) · [Drawn mark, lockups and production asset construction](BRANDING.md)

Review asset variants, typography, palette provenance and redistribution terms.

[Requirements U-VIS-001 through U-VIS-002](REQUIREMENTS_MATRIX.md#visual-identity)

## Signature Media Navigation Wheel

Use first-launch handedness to center a vertical control on the corresponding screen edge. It switches Comics and Novels with indefinite rotation in both directions, weighted inertia, friction, snapping and synchronized sound and haptics. Once settled, the wheel fades and scales into the surface in place with subtle depth. It becomes fully hidden and leaves the category label available for reactivation.

The label press/drag activates a fixed safe rail. The two detents use 64 dp finger pitch, exponential friction and a critically damped snap with one committed command. Retraction uses alpha and pivot-fixed scale with zero translation. Default haptic follows the system and sound is independently opt-in. Direct named choices, system-reduced motion and Conventional mode remain equivalent. [Media geometry, physics, feedback and retraction](../platforms/android/UI_WHEELS.md) · [Acceptance](../platforms/android/UI_ACCEPTANCE.md#wheels-and-motion)

[Requirements U-WHL-001 through U-WHL-013](REQUIREMENTS_MATRIX.md#signature-media-navigation-wheel)

## Library Navigation Wheel

Keep the horizontally oriented Library wheel at the top center. Display card rotation or a synchronized rotational transition while switching categories. Use consistent physics, snapping and interruption behavior with the media control.

The five category detents share the motion clock with the two visible card planes. Depth, tilt and clipping track the fractional position throughout drag, coast and snap. Favorites stays on a dedicated tab and title membership is a separate edit. [Card transition and optional direct controls](../platforms/android/UI_WHEELS.md#continuous-library-card-rotation)

[Requirements U-LWH-001 through U-LWH-004](REQUIREMENTS_MATRIX.md#library-navigation-wheel)

## General Navigation

Land in Library after a media switch. Use a compact bottom Library/Discovery switch and a top menu positioned for the selected hand and wheel. The menu reaches Statistics, Extensions, Settings, Downloads and incognito. Offer a setting that disables both wheels and uses conventional navigation, with controls for accessibility, reduced motion and adaptive performance.

Mirror the top menu and center rail to the same physical side without changing locale direction. On a media change restore the target Library anchor or configured category, with a Reading fallback. The bottom dock has two labeled destinations. One setting replaces both wheels with conventional named selectors. Structural navigation protects system Back and reader ownership, stable identity, authorization and independent private scope. [Shell, Back and deep links](../platforms/android/UI_NAVIGATION.md)

[Requirements U-NAV-001 through U-NAV-007](REQUIREMENTS_MATRIX.md#general-navigation)

## Cover Images

Use compressed card thumbnails at the rendered size and density, and size details imagery for that surface. Fetch and render the high-resolution original for explicit enlargement. When a source requires an original fetch to produce a thumbnail, decode for the target card and apply the documented compression, caching and eviction rules.

Use fixed 2:3 slots sized by actual measured pixels, tier-specific byte/pixel budgets, scoped cancellation and permitted fallback. Enlargement is explicit, fetches an authorized original within bounds, and samples the viewport or tiles. [Cover variants and enlargement](../platforms/android/UI_COVERS_AND_ONBOARDING.md#cover-pipeline)

[Requirements U-COV-001 through U-COV-004](REQUIREMENTS_MATRIX.md#cover-images)

## Onboarding

Teach handedness, both wheels, Library/Discovery switching, source choice, reading, downloading and essential controls interactively during first launch. Use preloaded demonstration content to teach chapter downloading, including the offline completion path.

Seven resumable steps use original two-media fixtures in a separate bounded demo scope. Paired source examples, reader and downloaded bundled bytes use the teaching surfaces without ordinary reading state. Skip is immediate, manual replay is in Help and direct choices cover reduced or Conventional navigation. [Offline onboarding](../platforms/android/UI_COVERS_AND_ONBOARDING.md#offline-onboarding)

[Requirements U-ONB-001 through U-ONB-003](REQUIREMENTS_MATRIX.md#onboarding)

## Reference parity inherited in Stage 02

The following IDs extend the baseline. Each linked inventory defines the detailed behaviors within each ID. Apply shared interactions to both media. Image operations apply to comic pages and text layout/read-aloud controls to prose. All entries are planning targets.

| Surface | Product behavior and acceptance | Inventory |
| --- | --- | --- |
| Discovery, details and navigation | Compose a featured header, lazy poster rows, Continue, See All and an actionable empty state from enabled catalogs. Preserve scroll anchors across tabs. Keep details staged by metadata and chapter availability. Preserve Library as the media-switch landing screen and make long-press and motion-dependent actions accessible. | [REF-F-ZAN-001–003, 006, 009–012](../planning/research/Zangetsu.md) |
| Visual system | Use the verified Inter Tight display hierarchy, light/dark palette and foreground-led controls. Test scalable typography, opaque navigation, readable color pairings and reduced effects. | [REF-F-EXQ-001–003](../planning/research/Exquisive.md) |
| Reading and library | Restore exact chapter position and bookmarks in both media. Verify tap/hardware controls, webtoon zoom, scrolling/paged text, brightness, reversible page masking and adjustable auto-scroll. Offer configured e-ink feedback, allowed title sharing and media-specific export, privacy-safe shelf/recents, pinned sources and authorized mirror replacement. | [Zangetsu 005–007, 011, 013–014](../planning/research/Zangetsu.md), [Kotatsu 001–003, 005–006](../planning/research/Kotatsu.md), [Redo 008, 011](../planning/research/Kotatsu-Redo.md), [Mangayomi 005, 008–009](../planning/research/Mangayomi.md) |
| Downloads and source gaps | Show constraints, progress, pause, actionable errors and offline-ready units. Preserve committed data and user preference across failures. Rank compatible unique chapter inventories and resolve a verified intermediate gap inline without permanently changing the preferred source. | [Zangetsu 004](../planning/research/Zangetsu.md), [Redo 001–006, 008–010, 012](../planning/research/Kotatsu-Redo.md), [Mangayomi 008–009](../planning/research/Mangayomi.md) |
| Extensions and migration | Keep source identity, provenance, dialect/version, preferences and media methods distinct. Preview safe records and conflicts, classify each canonical title and retain unmatched data. Verify supported external archive families from contents and selected variants. | [Mangayomi 001–004, 006–007](../planning/research/Mangayomi.md), [Zangetsu 008](../planning/research/Zangetsu.md), [Kotatsu 004](../planning/research/Kotatsu.md), [Redo 007, 013](../planning/research/Kotatsu-Redo.md), [REF-F-MIG-001–002](../planning/research/BACKUP_MIGRATION.md) |

The [Stage 02 handoff](../planning/research/REFERENCE_HANDOFF.md) identifies scope boundaries, fixture cases and validation owners. Each inherited ID has a [Stage 07 implementation and UI case trace](REQUIREMENTS_MATRIX.md#stage-07-inherited-ui-and-contract-exits). The [optional register](../planning/research/COMPARATIVE_ENGINEERING.md#optional-improvements-and-scope) records proposed work that needs approval to enter implementation scope.

### Reference dock scope

[DEC-041](DECISIONS.md#dec-041--dock-and-profile-scope) retains independent tabs and labeled direct alternatives for dock actions. Mantra has no live user switcher. A source profile is selected only within the relevant backup import.
