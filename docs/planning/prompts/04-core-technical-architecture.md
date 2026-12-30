\# MANTRA — Planning Stage 04: Core Technical Architecture\
\
\## Background Verification\
\
Stages 01–03 established Mantra's complete canonical requirements, reference feature inventories, design research, extension research, backup findings and Top 50 official provider feasibility assessments.\
\
Read AGENTS.md, USER_REQUIREMENTS.md, PRODUCT_SPEC.md, REQUIREMENTS_MATRIX.md, planning progress and state, decision records and relevant research.\
\
Verify actual previous deliverables and distinguish confirmed findings from unresolved constraints.\
\
Preserve this complete prompt and register the active stage.\
\
Do not repeat completed research.\
\
Consider downstream reader, tracking, synchronization, migration and UI requirements before finalizing foundational architecture.\
\
\## Technology and Platform Architecture\
\
Finalize the optimal:\
\
\- Programming languages, frameworks and libraries.\
\- Android build system, dependencies and compatible versions.\
\- Minimum Android version and device compatibility strategy.\
\- Module boundaries and dependency directions.\
\- Database engine, schemas, indexes and migrations.\
\- State management and persistence.\
\- Networking, caching and background execution.\
\- Security, authentication and credential storage.\
\- Testing and benchmarking infrastructure.\
\
Required distributions:\
\
\- arm64-v8a APK.\
\- armeabi-v7a APK.\
\- Universal APK.\
\
Support older devices, constrained 32-bit environments and devices without Google Play Services wherever feasible.\
\
Select technologies based on verified capabilities and practical performance, not popularity alone.\
\
\## Future Multiplatform Architecture\
\
Android is the immediate implementation target. Future versions may include Windows, Linux, macOS, iOS and iPadOS.\
\
Separate portable specifications, data contracts, reusable domain logic, synchronization protocols, extension interfaces and design standards from Android-specific implementation.\
\
Define portable contracts for canonical identities, source mappings, reading progress, library tracking, backup formats and synchronization.\
\
Do not implement other platforms now.\
\
Do not introduce heavyweight cross-platform frameworks or excessive abstractions solely for hypothetical future expansion.\
\
Android performance, reliability and compatibility remain the priorities.\
\
\## Non-Negotiable Performance Requirements\
\
Mantra must remain exceptionally fast and lightweight even on severely resource-constrained, outdated devices.\
\
Treat extremely weak hardware as a primary development and testing target.\
\
Define measurable budgets and benchmarks for:\
\
\- Cold and warm startup.\
\- APK and installation size.\
\- Idle and active RAM consumption.\
\- CPU and GPU utilization.\
\- Frame timing, jank and interaction responsiveness.\
\- Database latency.\
\- Large libraries and chapter lists.\
\- Image decoding and rendering.\
\- Reader memory consumption.\
\- Battery, storage and network usage.\
\- Downloads, background tasks and synchronization.\
\
Define representative low-end device profiles, including realistic 32-bit devices where supported.\
\
Prefer:\
\
\- Lightweight dependencies and lazy initialization.\
\- Virtualized lists and efficient database pagination.\
\- Resolution-aware image decoding and compact thumbnails.\
\- Controlled concurrency, backpressure and cancellation.\
\- Incremental operations instead of full recomputation.\
\- Nonblocking UI operations.\
\- Appropriate memory and disk caching.\
\- Efficient network requests.\
\- Graceful recovery under memory pressure and process termination.\
\
Define adaptive performance strategies that reduce expensive effects, prefetching, cache sizes and animation complexity on weaker devices without unnecessarily sacrificing functionality.\
\
Avoid excessive background services, heavyweight runtimes, bloated dependencies and unnecessary abstractions.\
\
Performance optimization and regression verification must occur throughout implementation.\
\
\## Unified Media Architecture\
\
Define Comics and Novels as established in USER_REQUIREMENTS.md.\
\
Discovery resembles Zangetsu's Home, but only aggregates content from explicitly enabled extensions and official providers.\
\
Define exact approaches for:\
\
\- Canonical title identities.\
\- Cross-source mappings.\
\- Title normalization and aliases.\
\- Metadata reconciliation.\
\- Deduplication and matching confidence.\
\- Language, edition and translation distinctions.\
\- Incorrect-merge prevention and user corrections.\
\- Partial results, source failures and pagination.\
\- Efficient cross-source search and discovery.\
\
A title available from multiple sources must appear only once. Titles exclusive to a source remain discoverable.\
\
Ensure Discovery, library, tracking, progress, statistics and synchronization use consistent canonical identities.\
\
\## Metadata and Source Selection\
\
Provide a default metadata source selector within Extensions settings.\
\
Media details use the selected source's synopsis, cover and metadata, with appropriate fallbacks.\
\
On the first Read action:\
\
\- Discover all compatible sources containing the title.\
\- Rank them by unique available chapter count.\
\- Place the highest-coverage source first with a star.\
\- Display relative deficits beside other sources.\
\- Persist the user's chosen preferred reading source per title.\
\
Keep metadata and reading source preferences independent.\
\
Define normalized chapter identities covering volumes, decimals, special chapters, inconsistent numbering, editions and translations.\
\
During continuous reading, detect missing intermediate chapters and support inline alternative-source selection without losing progress.\
\
Temporary chapter substitutions must not overwrite permanent source preferences automatically.\
\
\## Extensions and Official Providers\
\
Define secure, extensible contracts for:\
\
\- Extension installation, configuration, enabling, disabling, updates and removal.\
\- Metadata, discovery, search and chapter retrieval.\
\- Content retrieval and reader integration.\
\- Permissions and isolation.\
\- Compatibility, versioning and migration.\
\- Resource limits, failure isolation and cancellation.\
\- Secure handling of credentials.\
\- Safe extension restoration across devices.\
\
Investigate compatibility with existing extension ecosystems using prior research.\
\
Integrate the official provider requirements established in Stage 03, including each provider's actual capabilities and restrictions.\
\
Prevent arbitrary extensions from accessing unrelated application data or provider credentials.\
\
\## Implementation-Ready Deliverables\
\
Define actual algorithms, schemas, indexes, interfaces, dependency versions, module boundaries, state machines, security constraints, failure behavior and acceptance tests.\
\
Establish foundational contracts anticipating:\
\
\- Comic and novel readers.\
\- Downloaded and imported content.\
\- Library tracking and statistics.\
\- Background updates.\
\- Incognito isolation.\
\- Cloud synchronization.\
\- Backup migration.\
\- Future platform interoperability.\
\
Distinguish finalized decisions from provisional contracts requiring validation in subsequent stages.\
\
Produce or update:\
\
\- Shared ARCHITECTURE.md.\
\- Android-specific ARCHITECTURE.md.\
\- PERFORMANCE.md.\
\- Shared and Android DECISIONS.md.\
\- Relevant product specifications and requirements matrix entries.\
\
Explain significant trade-offs concisely and resolve major ambiguities instead of delegating them to Sol.\
\
\## Resource Management and Completion\
\
Use targeted research only where previous findings are insufficient.\
\
Persist progress after technology selection, performance architecture, data architecture and extension architecture checkpoints.\
\
If resource constraints arise, stop at a completed checkpoint and provide exact continuation instructions.\
\
Do not implement application code or generate final implementation phases.\
\
Update planning progress and state, report architectural decisions, performance budgets and unresolved constraints, then stop.\
\
Do not begin Stage 05.
