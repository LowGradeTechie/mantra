# **Prompt 5 — Readers, Downloads and Local Content Architecture**

**Planning model: GPT-6.2 Sol | Reasoning: Max**

# MANTRA — Planning Stage 05: Readers, Downloads and Local Content

## 1. Role and Background Verification

You are GPT-6.2 Sol operating at Max reasoning effort.

Your responsibility is to research and specify Mantra's reader engines, downloading systems and local-content architecture. Do not implement application code.

Stages 01–04 established canonical requirements, reference inventories, official provider coverage, technology selection, database architecture, canonical media identities, extension contracts and performance budgets.

Read:

- AGENTS.md.
    
- USER_REQUIREMENTS.md.
    
- Relevant product requirements and requirement IDs.
    
- Planning progress and state.
    
- Shared and Android architecture.
    
- PERFORMANCE.md.
    
- Reader and downloading research.
    
- Relevant provider constraints.
    
- Existing model recommendations.
    

Verify actual deliverables and established contracts.

Preserve this complete prompt before substantial work.

Reuse validated research. Modify foundational decisions only when a genuine conflict is discovered and documented.

## 2. Reader Technology Research

Evaluate competing reader architectures, rendering engines, document parsers, image-loading strategies and text-layout approaches.

Use authoritative, current documentation and verified implementation evidence.

Compare:

- Rendering performance.
    
- Memory consumption.
    
- Startup and chapter-loading latency.
    
- Format compatibility.
    
- Native integration.
    
- Accessibility.
    
- Reliability.
    
- Security.
    
- Dependency size.
    
- Licensing.
    
- Maintainability.
    
- Behavior on older 32-bit and low-memory devices.
    

Challenge assumptions about reader performance, especially for large archives, continuous webtoon scrolling, lengthy novels and high-resolution images.

Select approaches according to technical merit rather than convenience.

## 3. Complete Reader Specifications

Define implementation-ready reader architectures for Comics and Novels.

Achieve or exceed the combined relevant reader functionality of Zangetsu and Kotatsu Reader.

Include all applicable major and smaller features identified in Stage 02.

Specify:

- Reading modes.
    
- Chapter navigation.
    
- Gestures and configurable controls.
    
- Comic image scaling and rendering.
    
- Continuous and webtoon scrolling.
    
- Paginated reading.
    
- Novel typography and presentation.
    
- Reader customization.
    
- Bookmarks.
    
- Progress restoration.
    
- Efficient preloading.
    
- Accessibility.
    
- Offline reading.
    
- Chapter transitions.
    
- Loading and error states.
    
- Interruption and failure recovery.
    

Map every relevant reference feature to an explicit requirement and acceptance criterion.

Do not display publication dates beneath chapter names.

## 4. Local Content and File Formats

Support local imports and relevant formats wherever technically feasible and legally accessible:

CBZ, CBR, CB7, EPUB, PDF, TXT, MOBI and AZW3.

Investigate actual format support rather than relying on library marketing claims.

Define:

- Parsing and rendering libraries.
    
- Supported format capabilities.
    
- Import and content-indexing behavior.
    
- Android storage access.
    
- Permissions.
    
- File and archive security.
    
- Malformed-file handling.
    
- Large-file behavior.
    
- Memory management.
    
- Unsupported-feature handling.
    
- Offline accessibility.
    
- Portable content representations.
    

Identify format-specific limitations and appropriate alternatives without silently removing requested support.

Respect DRM and provider restrictions.

## 5. Source Continuity

Use the established canonical media and chapter contracts.

During continuous reading and scrolling, detect unavailable intermediate chapters rather than silently skipping them.

At the relevant chapter boundary, display an inline prompt such as:

"Chapter 21 is missing. Load from another source?"

Allow users to select a compatible alternative and continue reading with minimal interruption.

Preserve reading progress.

A temporary chapter-level substitution must not automatically overwrite the permanent preferred source for that title.

Define behavior for:

- Multiple consecutive missing chapters.
    
- Inconsistent numbering.
    
- Volume distinctions.
    
- Decimal and special chapters.
    
- Different translations or editions.
    
- Different image or text segmentation.
    
- Reading-position mapping.
    
- Alternative sources becoming unavailable.
    
- Offline and partially downloaded content.
    

Apply equivalent functionality to Comics and Novels.

## 6. Download Architecture

Investigate the relevant actual Kotatsu-Redo implementation using Stage 02 evidence and targeted additional research where necessary.

Reproduce its downloading logic, functional behavior and reliability as closely as technically and legally possible.

Do not substitute a simplistic generic download system.

Evaluate alternative approaches where differences in Mantra's architecture require adaptation.

Support:

- Long-pressing chapter names or numbers to download.
    
- Individual and multiple chapter downloads.
    
- Entire-title downloads.
    
- Persistent queues.
    
- Resumability.
    
- Cancellation.
    
- Retries.
    
- Failure recovery.
    
- Configurable and adaptive concurrency.
    
- Duplicate prevention.
    
- Storage validation.
    
- Storage management.
    
- Reliable offline reading.
    
- Recovery after application termination or device restart.
    
- Dedicated Downloads page.
    

Specify exact:

- Queue states and transitions.
    
- Scheduling algorithms.
    
- Work ownership and concurrency.
    
- Storage layouts.
    
- Content metadata.
    
- Atomic writes.
    
- Integrity verification.
    
- Resume and retry policies.
    
- Cancellation and cleanup.
    
- Download and offline-content indexing.
    
- Failure states.
    
- User-visible behavior.
    
- Recovery after partial writes.
    
- Resource exhaustion behavior.
    

Respect official provider download restrictions.

Define portable downloaded/imported content representations to support optional content-file synchronization in Stage 06.

## 7. Extreme Low-End Optimization

Both reader engines and download systems must prioritize severely constrained hardware.

Define:

- Resolution-aware image decoding.
    
- Efficient scaling.
    
- Bounded allocations.
    
- Adaptive prefetching.
    
- Cache eviction.
    
- Efficient archive and large-file access.
    
- Controlled concurrency and backpressure.
    
- Cancellation of obsolete work.
    
- Efficient text layout.
    
- Low-memory recovery.
    
- Appropriate disk usage.
    
- Nonblocking reader interactions.
    

Downloads must not unnecessarily block reading, cause excessive allocation or overwhelm device resources.

Establish measurable reader-specific and download-specific performance budgets, benchmarks and regression tests.

Evaluate worst-case workloads and challenge assumptions about memory, CPU, GPU, network and storage behavior.

## 8. Deliverables

Create detailed reader, local-content and download specifications in the appropriate shared and Android documentation directories.

Define:

- Actual algorithms and implementation approaches.
    
- Interfaces and data structures.
    
- State machines.
    
- Required dependencies.
    
- Component and reader behavior.
    
- Settings.
    
- Security constraints.
    
- Exceptional states.
    
- Failure recovery.
    
- Resource budgets.
    
- Acceptance tests and benchmark procedures.
    

Record considered alternatives and technical reasons for major choices.

Update architecture, decision records, PRODUCT_SPEC.md and REQUIREMENTS_MATRIX.md.

Define dependencies required by tracking, statistics, cloud synchronization and UI planning.

Perform an internal consistency and failure-mode review before marking the stage complete.

## 9. Implementation Model Recommendation

Conclude with an **Implementation Model Recommendation** for all identified development areas and sufficiently complex individual tasks.

Cover routine reader features separately from complex rendering, archive parsing, memory-sensitive processing, download persistence, source continuity and failure recovery.

For each task, specify:

- GPT-6.2 Sol or GPT-6.2 Astra.
    
- Recommended reasoning effort.
    
- Technical justification.
    
- A reliable less resource-intensive alternative, if one exists.
    
- Whether independent Astra architectural or code review is warranted.
    
- Specific escalation conditions.
    

Consider technical complexity, architectural significance, cross-module dependencies, reasoning depth, security, data integrity, performance sensitivity, mistake detectability, rework costs and ChatGPT Plus usage.

Prefer Sol where sufficient. Reserve Astra for meaningful, justified advantages.

Do not apply one configuration indiscriminately to an entire reader or download phase.

Distinguish verified model information from engineering judgment.

Persist recommendations for later mapping into actual phases.

## 10. Completion and Resource Management

Persist checkpoints for reader engines, local formats, source continuity, download architecture and performance validation.

Reuse completed research and avoid redundant analysis.

Stop at a completed checkpoint if continuation is necessary, recording exact resumption instructions.

Do not implement application code or generate final development phases.

Update planning progress and state.

Report decisions, technical limitations, performance targets and readiness for Stage 06.

Stop without beginning Stage 06.