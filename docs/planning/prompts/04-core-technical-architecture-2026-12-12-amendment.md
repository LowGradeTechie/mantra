
Use official documentation, verified compatibility information, relevant benchmark evidence and actual reference implementations.

Do not select technologies merely because they are familiar, popular or convenient for an AI to implement.

Challenge the leading candidate against credible alternatives. Identify assumptions, potential bottlenecks and circumstances under which the choice would become unsuitable.

Finalize:

- Languages, frameworks and libraries.
    
- Compatible dependency versions.
    
- Android build system.
    
- Minimum supported Android version.
    
- ABI and distribution configuration.
    
- Module boundaries.
    
- Dependency directions.
    
- Database architecture.
    
- State management.
    
- Networking and caching.
    
- Security and credential storage.
    
- Background execution.
    
- Testing and benchmarking infrastructure.
    

Required distributions:

- arm64-v8a APK.
    
- armeabi-v7a APK.
    
- Universal APK.
    

Support older devices, constrained 32-bit environments and devices without Google Play Services wherever feasible.

Document genuine compatibility limitations rather than making unrealistic universal-support guarantees.

## 3. Future Multiplatform Architecture

Android is the only immediate implementation target.

Future platforms may include Windows, Linux, macOS, iOS and iPadOS.

Define portable contracts for:

- Canonical media identities.
    
- Source and chapter mappings.
    
- Library and tracking data.
    
- Reader progress.
    
- Extension interfaces.
    
- Synchronization protocols.
    
- Backup formats.
    
- Provider capabilities.
    
- Design tokens and behavioral standards.
    

Separate shared specifications and reusable domain logic from Android-specific implementation.

Ensure future Mantra installations can interoperate with existing Android data.

Do not introduce heavyweight cross-platform frameworks, unnecessary abstraction layers or speculative dependencies solely for hypothetical future expansion.

Android performance, reliability and compatibility take priority.

## 4. Non-Negotiable Performance Architecture

Mantra must remain exceptionally fast, lightweight and responsive even on extremely weak, outdated and low-memory hardware.

Treat low-end hardware as a primary engineering target.

Define representative device profiles, including realistic older 32-bit devices where supported.

Establish quantitative targets, measurement procedures, benchmark workloads and regression thresholds for:

- Cold and warm startup.
    
- APK and installed application size.
    
- Idle and active RAM.
    
- CPU and GPU utilization.
    
- Frame timing and jank.
    
- Scrolling and interaction responsiveness.
    
- Database operation latency.
    
- Libraries containing thousands of titles.
    
- Large chapter lists.
    
- Image decoding and rendering.
    
- Reader memory usage.
    
- Download throughput and overhead.
    
- Battery consumption.
    
- Storage and cache usage.
    
- Network requests and transferred data.
    
- Background scheduling.
    
- Cloud synchronization.
    

Evaluate targets against realistic hardware capabilities. Distinguish mandatory minimum targets from aspirational improvements.

Define architecture for:

- Lazy initialization.
    
- Virtualized lists.
    
- Efficient database pagination and indexing.
    
- Resolution-aware image loading.
    
- Compact thumbnail generation.
    
- Bounded allocations.
    
- Controlled concurrency.
    
- Backpressure and cancellation.
    
- Incremental processing.
    
- Nonblocking UI operations.
    
- Efficient memory and disk caching.
    
- Reduced redundant network activity.
    
- Graceful low-memory and process-death recovery.
    

Define adaptive performance behavior that reduces unnecessary animation complexity, expensive effects, prefetching and cache sizes on weaker devices without unnecessarily sacrificing functionality.

Reject excessive background services, heavyweight runtimes, unnecessary dependencies and redundant processing.

Specify performance regression checks throughout implementation rather than postponing optimization.

## 5. Unified Media and Discovery Architecture

Use Comics and Novels as defined in USER_REQUIREMENTS.md.

Discovery resembles Zangetsu's Home but aggregates content exclusively from user-enabled extensions and official sources.

Evaluate competing approaches to canonical media identification and entity resolution.

Define exact algorithms and data structures for:

- Canonical title identities.
    
- Source-specific mappings.
    
- Title and alias normalization.
    
- Metadata reconciliation.
    
- Deduplication.
    
- Matching confidence.
    
- Language, edition and translation distinctions.
    
- Incorrect-merge prevention.
    
- User corrections.
    
- Efficient cross-source search.
    
- Pagination and caching.
    
- Partial results.
    
- Source failure isolation.
    

If Atsumaru and Weeb Central both contain Dungeon Reset, display one canonical title while retaining both source mappings.

Titles exclusive to one source remain discoverable.

Ensure Discovery, search, library, tracking, reading progress, statistics and synchronization share consistent identities.

Consider ambiguous matches and false positives. Do not merge unrelated editions or titles solely because names are similar.

## 6. Metadata and Reading Source Architecture

Provide a default metadata source selector specifically within Extensions settings.

Media details use synopsis, cover and metadata from the selected source, with defined fallback behavior.

On the first Read action:

- Identify all compatible sources containing the title.
    
- Rank them by available unique chapter count.
    
- Place the highest-coverage source first with a star.
    
- Display relative chapter deficits beside remaining sources.
    
- Persist the user's chosen reading source per title.
    

Define deterministic behavior for ties, incomplete chapter counts, source unavailability and partial search results.

Keep metadata preferences independent of reading source preferences.

Design canonical chapter identities accommodating volumes, decimals, specials, translations, editions and inconsistent numbering.

Define detection of missing intermediate chapters during continuous reading.

Support inline alternative-source selection at the relevant chapter boundary without losing progress.

Temporary chapter-level substitutions must not automatically change the title's preferred source.

## 7. Extension and Official Provider Architecture

Evaluate legitimate compatibility with existing extension ecosystems using Stage 02 research.

Define secure contracts for:

- Extension installation and provenance.
    
- Configuration.
    
- Enabling and disabling.
    
- Updates and removal.
    
- Discovery, search and metadata retrieval.
    
- Chapter and content retrieval.
    
- Reader integration.
    
- Compatibility and versioning.
    
- Permissions and isolation.
    
- Resource restrictions.
    
- Failure handling.
    
- Cancellation.
    
- Safe extension restoration across devices.
    

Define threat boundaries and security requirements for untrusted extensions.

Extensions must not access unrelated Mantra data, official provider credentials or unrestricted privileged functionality.

Integrate all official provider requirements and actual capability constraints established in Stage 03.

Support the mandatory Top 50 coverage and broader searchable catalog without requiring architectural redesign for each new provider.

Do not bypass provider access controls.

## 8. Foundational Data and System Contracts

Define actual:

- Data structures.
    
- Database tables and relationships.
    
- Indexes and constraints.
    
- Schema migrations.
    
- Repository interfaces.
    
- State ownership.
    
- Algorithms.
    
- Dependency boundaries.
    
- Concurrency policies.
    
- Networking and caching contracts.
    
- Security boundaries.
    
- Error representations.
    
- Failure and recovery strategies.
    

Anticipate:

- Comic and novel readers.
    
- Download queues and offline files.
    
- Library categories and favorites.
    
- Statistics.
    
- Background notifications.
    
- Incognito isolation.
    
- Cloud synchronization.
    
- Backup migration.
    
- Cross-device interoperability.
    
- Future platforms.
    

Evaluate alternative data and synchronization-compatible representations before committing to foundational schemas.

Identify architectural decisions that must remain provisional until validated by subsequent stages.

## 9. Deliverables and Validation

Produce or update:

- Shared ARCHITECTURE.md.
    
- Android-specific ARCHITECTURE.md.
    
- PERFORMANCE.md.
    
- Shared and Android DECISIONS.md.
    
- Relevant system contracts.
    
- PRODUCT_SPEC.md.
    
- REQUIREMENTS_MATRIX.md.
    

Every significant decision must include the selected approach, considered alternatives, technical rationale, evidence, dependencies, risks and failure-handling behavior.

Define implementation-ready interfaces, algorithms, acceptance criteria, tests and performance requirements.

Perform a separate internal architecture challenge: identify overlooked requirements, incompatible assumptions, security vulnerabilities, resource bottlenecks and high-cost rework risks.

Resolve confirmed defects before marking the stage complete.

## 10. Implementation Model Recommendation

Conclude with an **Implementation Model Recommendation** covering every identified architectural development area and sufficiently complex task.

Persist task-level recommendations in the planning recommendation register.

For each, specify:

- GPT-6.2 Sol or GPT-6.2 Astra.
    
- Recommended reasoning effort.
    
- Technical justification.
    
- Whether a less resource-intensive configuration can reliably achieve the same outcome.
    
- Whether independent Astra architectural or code review is warranted.
    
- Concrete escalation conditions.
    

Assess complexity, architectural significance, cross-module dependencies, reasoning depth, security, data integrity, performance sensitivity, mistake detectability, rework costs and ChatGPT Plus usage.

Pay particular attention to canonical identity algorithms, database migrations, extension isolation, architectural foundations and performance-critical components.

Prefer Sol wherever sufficient. Reserve Astra for meaningful technical advantages or justified independent review.

Distinguish routine implementation from high-risk architectural tasks rather than assigning a uniform model to a future phase.

Base recommendations on evidence or clearly identified engineering judgment.

## 11. Resource Management and Completion

Persist checkpoints for technology selection, performance architecture, data architecture, canonical identities, extension architecture and architectural validation.

Avoid repeated research and unnecessary speculative design.

If resource constraints arise, stop at a completed checkpoint and record exact continuation instructions.

Do not sacrifice architectural quality to finish in one invocation.

Do not implement application code or generate final development phases.

Update planning progress and state.

Report selected architecture, performance targets, outstanding constraints and readiness for Stage 05.

Stop without beginning Stage 05.