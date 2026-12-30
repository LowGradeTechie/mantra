# MANTRA — Planning Stage 06: Tracking, Synchronization and Migration

## 1. Role and Background Verification

You are GPT-6.2 Sol operating at Max reasoning effort, responsible exclusively for Mantra's system architecture and planning.

Stages 01–05 established canonical requirements, reference research, official providers, core architecture, canonical identities, extension interfaces, performance budgets, readers, local-content formats and downloading systems.

Read AGENTS.md, USER_REQUIREMENTS.md, relevant requirements, planning state, architecture, reader/download specifications, backup research, provider constraints and model recommendations.

Verify previous deliverables and established contracts.

Preserve this complete prompt before substantial work.

Reuse completed research and avoid unnecessary redesign. Correct genuine architectural conflicts through documented changes.

## 2. Library and Tracking Architecture

Mantra is the complete tracker-cum-reader.

Do not integrate external tracking services.

Provide five mutually exclusive library categories:

- Plan to Read.
    
- Reading.
    
- On Hold.
    
- Completed.
    
- Dropped.
    

Each canonical title may belong to only one category.

When users begin reading a title, ask whether they want to add it to Reading.

Respect their decision and define sensible prompting behavior.

Long-pressing any title must support:

- Category assignment.
    
- Category reassignment.
    
- Category removal.
    
- Favoriting.
    
- Unfavoriting.
    

Favorites are independent of reading categories and appear in a separate dedicated tab.

Define:

- State transitions.
    
- Persistence.
    
- Progress semantics.
    
- Completion behavior.
    
- Duplicate prevention.
    
- Concurrent updates.
    
- User corrections.
    
- Cross-device consistency.
    
- Relevant exceptional states.
    

Evaluate alternatives where architectural choices affect performance, reliability or future synchronization.

## 3. Updates and Notifications

Check Reading and Completed titles:

- Whenever Mantra is opened or started.
    
- Approximately every three hours through OS-compliant background scheduling, including when the application's visible window is closed.
    

Research current Android background-execution capabilities and restrictions using authoritative documentation.

Distinguish application process state, scheduling guarantees, battery optimization and force-stop behavior.

Do not falsely promise exact execution intervals.

Notify users of newly available chapter counts per title.

Completed titles receive priority notifications.

Do not send automatic chapter-update notifications for other categories.

Define:

- Efficient polling.
    
- Canonical chapter comparison.
    
- Scheduling.
    
- Retry policies.
    
- Source failure handling.
    
- Notification deduplication.
    
- Battery-aware concurrency.
    
- Notification permissions and priority.
    
- Recovery after missed checks.
    
- Minimal network overhead.
    

Evaluate competing scheduling approaches based on compatibility, battery consumption and reliability.

## 4. Statistics

Provide a dedicated Statistics page displaying actual reading time:

- Per title.
    
- Per primary media category.
    
- Relevant aggregate reading activity and history.
    

Exclude inactive time.

Define reading-session tracking, inactivity detection, interrupted sessions, aggregation, retention and synchronization semantics.

Prevent inflated or duplicated statistics when multiple devices synchronize.

Consider process termination, clock changes, concurrent sessions and offline activity.

## 5. Incognito

Support:

1. Persistent but isolated incognito data.
    
2. Entirely ephemeral sessions with no retained application browsing or reading activity.
    

Define isolation boundaries for:

- Reading history.
    
- Library state.
    
- Statistics.
    
- Notifications.
    
- Caches.
    
- Extension interactions.
    
- Synchronization.
    

Specify storage behavior, session cleanup, process termination and recovery.

Prevent unintended leakage into ordinary application data.

Distinguish application-controlled privacy from unavoidable operating-system or remote-provider behavior.

## 6. Cloud Synchronization Research and Architecture

Provide optional synchronization through users' existing free cloud storage accounts without a proprietary backend, dedicated synchronization server or user-hosted infrastructure.

Initially support Google Drive and OneDrive, with an extensible provider interface for additional popular services.

Research current official provider documentation for:

- App-specific storage.
    
- OAuth and authentication.
    
- Available permissions.
    
- Storage quotas.
    
- Request limits.
    
- Incremental change detection.
    
- Upload and download APIs.
    
- Conflict and version handling.
    
- Recovery behavior.
    
- Supported storage-management interfaces.
    

Evaluate competing synchronization strategies, including relevant snapshot, operation-log, incremental-state and conflict-resolution approaches.

Compare their storage overhead, network efficiency, correctness, portability, complexity and failure characteristics.

Select an approach based on technical merit.

Challenge assumptions about concurrent devices, interrupted uploads, stale state, deletion propagation and long-term compaction.

## 7. Application-State Synchronization

Synchronize:

- Library categories.
    
- Favorites.
    
- Reading progress and history.
    
- Statistics.
    
- Preferences and settings.
    
- Extension manifests and versions.
    
- Supported extension configurations.
    
- Safely restorable extension installation state.
    
- Preferred reading sources.
    
- Canonical source mappings.
    
- Other necessary persistent application data.
    

Restore extensions across devices wherever permitted and safe.

Verify extension provenance, integrity, compatibility and permissions rather than blindly restoring executable content.

Do not indiscriminately synchronize authentication tokens or plaintext credentials.

Use hidden application-specific storage wherever supported, including Google Drive's appDataFolder.

Where supported, users must not directly access or manipulate the internal synchronization folder. They should manage or delete Mantra's cloud data through the provider's supported storage-management interface or Mantra itself, similar to WhatsApp backups.

Where equivalent hidden storage is unavailable, provide the closest secure app-specific alternative and accurately document the limitation.

Check pending local and remote changes whenever Mantra starts.

Define extremely storage-efficient, compressed, incremental and bidirectional synchronization.

Specify exact:

- Portable synchronization schemas.
    
- Data serialization.
    
- Change tracking.
    
- Conflict-resolution algorithms.
    
- Multi-device consistency.
    
- Offline change queues.
    
- Deletion propagation and tombstones.
    
- Schema and version compatibility.
    
- Atomicity.
    
- Interrupted-sync recovery.
    
- Idempotency where applicable.
    
- Corruption detection and recovery.
    
- Authentication.
    
- Encryption and key handling where appropriate.
    
- Credential protection.
    
- Compaction.
    
- Storage cleanup.
    
- Request minimization.
    

Avoid repeatedly uploading complete databases.

Ensure future Mantra platforms can interoperate with existing synchronized data.

## 8. Content-File Synchronization

Provide a separate explicit optional mechanism for synchronizing supported downloaded and imported files.

Define:

- User file selection.
    
- Storage quotas.
    
- Content identification.
    
- Deduplication.
    
- Incremental transfers.
    
- Cross-device restoration.
    
- Integrity verification.
    
- Conflict handling.
    
- Cancellation.
    
- Interrupted-transfer recovery.
    
- Storage cleanup.
    

Respect official provider content restrictions.

Do not automatically consume excessive cloud storage by synchronizing every downloaded file.

Do not synchronize unnecessary caches or ephemeral incognito activity.

## 9. Backup Import and Migration

Support importing backups from Mangayomi, Zangetsu, Kotatsu, Kotatsu-Redo and other widely used compatible readers identified through research.

Use Stage 02 findings and additional targeted research where actual format details remain unresolved.

Define adapter interfaces, format versions, security restrictions and migration capabilities.

Required import flow:

1. Recover available metadata, reading progress and source information.
    
2. Match imported titles against enabled sources.
    
3. Present matched titles individually for classification.
    
4. Display cover on the left, title on the right and color-coded reading categories below.
    
5. Allow the user to assign each title to a category.
    
6. Present unmatched titles in a separate list at the end.
    
7. Preserve recoverable information and allow later resolution.
    

Define:

- Duplicate handling.
    
- Matching confidence.
    
- Incorrect-match prevention.
    
- User corrections.
    
- Malformed backup handling.
    
- Interrupted imports.
    
- Transactional behavior and rollback.
    
- Partial migration.
    
- Data integrity.
    
- Existing-library conflicts.
    
- Unsupported backup fields.
    

Do not silently discard recoverable progress or metadata.

## 10. Deliverables and Validation

Create implementation-ready specifications for:

- Library tracking.
    
- Favorites.
    
- Notifications.
    
- Statistics.
    
- Incognito.
    
- Application-state synchronization.
    
- Content-file synchronization.
    
- Cloud provider adapters.
    
- Backup migration.
    

Define actual algorithms, schemas, interfaces, state machines, dependencies, security requirements, failure scenarios, performance budgets and acceptance tests.

Record significant alternatives and technical reasons for chosen approaches.

Perform a separate failure-mode and data-integrity review covering concurrency, device loss, interruption, conflicting updates, corruption, credential exposure and resource exhaustion.

Validate existing core architecture against these requirements.

Resolve confirmed conflicts through documented changes instead of creating incompatible parallel systems.

Update architecture, decision records, PRODUCT_SPEC.md and REQUIREMENTS_MATRIX.md.

## 11. Implementation Model Recommendation

Conclude with an **Implementation Model Recommendation** covering every identified development area and sufficiently complex individual task.

Distinguish routine category management and statistics UI from complex synchronization, conflict resolution, migrations, credential handling, data integrity and interruption recovery.

For each task, specify:

- GPT-6.2 Sol or GPT-6.2 Astra.
    
- Recommended reasoning effort.
    
- Technical justification.
    
- Whether a less resource-intensive configuration can reliably complete it.
    
- Whether independent Astra architectural or code review is warranted.
    
- Concrete escalation conditions.
    

Evaluate technical complexity, architectural significance, cross-module dependencies, reasoning depth, security and data-integrity risks, performance sensitivity, difficulty of detecting mistakes, rework costs and ChatGPT Plus usage.

Prefer Sol wherever sufficient.

Reserve Astra or independent Astra review for tasks where a meaningful engineering benefit is justified, particularly where subtle errors could cause expensive rework or data loss.

Do not make unsupported model capability claims or assign a uniform model across heterogeneous tasks.

Persist recommendations for mapping into actual development phases.

## 12. Resource Management and Completion

Persist separate checkpoints for:

1. Library tracking and notifications.
    
2. Statistics and incognito.
    
3. Synchronization strategy and shared contracts.
    
4. Cloud provider adapters and content-file synchronization.
    
5. Backup migration.
    
6. Data-integrity and failure-mode validation.
    

Perform extensive necessary research, but reuse recorded evidence and avoid redundant reasoning.

Stop at a completed checkpoint if further continuation is necessary.

Preserve exact resumption instructions.

Do not implement application code or generate final development phases.

Update planning progress and state.

Report decisions, performance requirements, remaining limitations and readiness for Stage 07.

Stop without beginning Stage 07.