# **Prompt 7 — Complete UI, UX, Branding and Animation Design**

**Planning model: GPT-6.2 Sol | Reasoning: Max**

# MANTRA — Planning Stage 07: Complete UI, UX, Branding and Animation Design

## 1. Role and Background Verification

You are GPT-6.2 Sol operating at Max reasoning effort, acting as Mantra's principal product designer and UI architect.

Your responsibility is to create implementation-ready design specifications, not application UI code.

Stages 01–06 established:

- Canonical product requirements.
    
- Reference design and feature inventories.
    
- Official provider capabilities.
    
- Core architecture and technology stack.
    
- Performance budgets.
    
- Reader and download architecture.
    
- Library tracking and statistics.
    
- Notifications and incognito.
    
- Synchronization and backup migration.
    

Read AGENTS.md, USER_REQUIREMENTS.md, PRODUCT_SPEC.md, REQUIREMENTS_MATRIX.md, planning state, architecture, PERFORMANCE.md, design research, relevant system specifications and model recommendations.

Verify actual deliverables and design around established technical contracts.

Preserve this complete prompt before substantial work.

Resolve genuine conflicts without unnecessarily redesigning validated systems.

## 2. Visual Identity

**Name:** Mantra  
**Tagline:** Stories without boundaries.

Use verified fonts, typography and color schemes from:

[https://exquisive-mun.vercel.app/](https://exquisive-mun.vercel.app/)

Use Zangetsu as inspiration for UI elements, menus, navigation, layouts, Discovery, media details, animations and interaction patterns:

[https://github.com/Spyou/Zangetsu](https://github.com/Spyou/Zangetsu)

Mantra must remain visually distinctive and must not feel like a rip-off or reskinned clone.

Evaluate alternative design approaches for usability, visual coherence, accessibility, performance and implementation complexity.

Use current authoritative Android design and accessibility documentation where appropriate.

Define actual implementation-ready:

- Original logo design.
    
- Production branding specifications.
    
- Android launcher and adaptive icons.
    
- Required asset variants.
    
- Typography and font hierarchy.
    
- Exact color values.
    
- Semantic design tokens.
    
- Spacing and dimensions.
    
- Shapes and elevations.
    
- Iconography.
    
- Reusable component styles.
    
- Visual hierarchy.
    
- Component states.
    
- Responsive and adaptive layouts.
    
- Accessibility standards.
    

Respect asset and font licensing.

Do not stop at vague aesthetic descriptions or an abstract logo concept.

Define how production-ready branding assets will subsequently be created, validated and integrated.

## 3. Signature Media Navigation Wheel

During first-launch onboarding, ask whether users primarily operate their phone with their left or right hand.

Place a vertically oriented media navigation wheel at the middle of the corresponding screen edge.

The wheel switches between Comics and Novels.

It must:

- Rotate infinitely in either direction.
    
- Feel physically weighted while spinning.
    
- Use believable rotational inertia, momentum, friction and snapping.
    
- Provide synchronized sound and haptic feedback.
    
- Support configurable feedback.
    
- Respond naturally to interrupted gestures and repeated interactions.
    
- Remain smooth, dynamic and responsive on weak hardware.
    

When rotation finishes and the wheel settles on a selection, it must visually retract into the application's surface, as though fading into the screen itself.

**It must NOT fall, slide or translate downwards.**

Use appropriate opacity, scale and subtle depth-like effects.

The wheel disappears completely while the selected media category label remains visible until reactivation.

Evaluate competing gesture and animation implementations.

Define exact:

- Wheel geometry and placement.
    
- Activation and reactivation.
    
- Touch regions.
    
- Gesture thresholds.
    
- Drag behavior.
    
- Angular motion.
    
- Inertia, friction and momentum.
    
- Infinite wrapping.
    
- Snapping.
    
- Animation timing and easing.
    
- Feedback synchronization.
    
- Selection commitment.
    
- Interruption and cancellation handling.
    
- Retraction behavior.
    
- Accessibility.
    
- Reduced-motion alternatives.
    
- Low-end performance adaptations.
    

Do not use expensive effects merely to simulate depth or weight when lightweight alternatives can achieve the same behavior.

## 4. Library Navigation Wheel

Place a similar horizontally oriented category wheel at the top center of the Library.

It switches between:

- Plan to Read.
    
- Reading.
    
- On Hold.
    
- Completed.
    
- Dropped.
    

Displayed title cards must rotate or undergo synchronized rotational transitions with the wheel's movement.

Do not substitute abrupt content changes that occur only after selection.

Define consistent physics, snapping, synchronized card behavior, selection transitions, accessibility and efficient rendering.

Favorites must remain independently accessible through a separate dedicated tab.

## 5. General Navigation

- Library is the default landing page whenever switching between Comics and Novels.
    
- Provide a compact bottom control switching between Library and Discovery.
    
- Discovery resembles Zangetsu's Home while displaying Mantra's unified enabled-source catalog.
    
- Provide a handedness-aware hamburger menu near the top.
    
- Include Statistics, Extensions, Settings, Downloads and incognito controls.
    
- Define hamburger placement relative to handedness and media wheel positioning.
    
- Provide a setting disabling both wheels and enabling conventional Zangetsu-inspired navigation.
    
- Include meaningful settings directly relevant to Mantra.
    

Specify complete navigation flows, back behavior, state preservation, deep-link behavior where applicable and accessibility.

Ensure navigation is usable on different Android screen sizes.

## 6. Complete Screen and Interaction Specifications

Define implementation-ready interfaces for every applicable product requirement and inherited reference feature, including:

- Library.
    
- Reading categories.
    
- Favorites.
    
- Unified Discovery.
    
- Cross-source search.
    
- Media details, synopsis, metadata and covers.
    
- Default metadata source selection within Extensions settings.
    
- First-time reading source selection.
    
- Highest-coverage source star and relative chapter deficits.
    
- Inline missing-chapter alternative-source prompts during continuous reading.
    
- Comic readers.
    
- Novel readers.
    
- Reader customization.
    
- Long-press category assignment, reassignment and removal.
    
- Favorite and unfavorite actions.
    
- Long-press chapter downloading.
    
- Individual, multiple and complete-title downloads.
    
- Download queues and storage management.
    
- Official Sources.
    
- Searchable provider directory.
    
- Provider accounts, subscriptions and capability disclosures.
    
- Extension installation and management.
    
- Statistics.
    
- Notifications and update settings.
    
- Cloud synchronization.
    
- Content-file selection and synchronization.
    
- Backup import.
    
- Individual imported-title classification.
    
- Unmatched imported titles.
    
- Persistent and ephemeral incognito controls.
    
- Local-file import and management.
    
- Application settings.
    
- Reader settings.
    
- Performance and accessibility settings.
    

Do not display publication dates beneath chapter names.

Backup classification must present imported titles individually, with cover on the left, title on the right and color-coded categories below.

Display unmatched titles separately at the end.

Ensure official-provider interfaces clearly distinguish native integration, partial integration and external access.

## 7. Cover Images

Ordinary title cards must use extremely compact compressed thumbnails matched to actual rendered resolution and device density.

Avoid unnecessarily large downloads, decoding and storage.

Load suitable cover imagery on media details pages.

Fetch the higher-resolution original for enlargement when the user explicitly enlarges the cover, except where a source requires original retrieval for thumbnail generation.

Define:

- Thumbnail dimensions and density behavior.
    
- Compression policies.
    
- Cache behavior.
    
- Placeholders.
    
- Loading transitions.
    
- Image request cancellation.
    
- Eviction.
    
- Offline behavior.
    
- Enlargement behavior.
    
- Resource limits.
    

Align all decisions with the architecture and performance budgets.

## 8. Onboarding

Define a concise, interactive first-launch tutorial covering:

- Handedness selection.
    
- Media navigation wheel.
    
- Library category wheel.
    
- Library/Discovery switching.
    
- Source selection.
    
- Reading.
    
- Downloading chapters.
    
- Essential controls.
    

Use preloaded demonstration content for the download tutorial.

The tutorial must function offline and be skippable and replayable.

Define tutorial state persistence, accessibility and interruption behavior.

## 9. Implementation-Ready Design Requirements

For every significant screen, component and interaction, specify:

- Layout, dimensions and spacing.
    
- Visual hierarchy.
    
- Design tokens.
    
- User flows.
    
- Navigation behavior.
    
- Component states.
    
- Gestures.
    
- Animation durations.
    
- Easing and transitions.
    
- Loading, empty, error and offline states.
    
- Accessibility.
    
- Reduced-motion alternatives.
    
- Screen-size adaptation.
    
- Performance requirements.
    
- Failure handling.
    
- Concrete acceptance criteria.
    

Use structured wireframes, navigation diagrams, state diagrams and detailed screen specifications wherever they improve implementation precision.

Challenge the design for usability problems, excessive rendering cost, gesture conflicts, inaccessible controls and unnecessary complexity.

Define adaptive rendering strategies for extremely weak devices.

Preserve the intended visual identity and interaction quality without excessive CPU, GPU or memory consumption.

## 10. Deliverables

Create or update:

- DESIGN_SYSTEM.md.
    
- Shared branding specifications.
    
- Android-specific screen specifications.
    
- Navigation architecture.
    
- Media-wheel interaction specification.
    
- Library-wheel interaction specification.
    
- Animation and gesture specifications.
    
- Accessibility and adaptive-rendering specifications.
    
- Onboarding specification.
    
- Production branding asset requirements.
    
- Relevant UI acceptance tests.
    

Record significant design alternatives and technical rationale.

Update PRODUCT_SPEC.md, REQUIREMENTS_MATRIX.md and relevant decision records.

Verify every UI requirement and relevant reference feature has an explicit implementation specification.

## 11. Implementation Model Recommendation

Conclude with an **Implementation Model Recommendation** for every identified development area and sufficiently complex UI task.

Distinguish routine component and screen implementation from complex gesture recognition, rotational physics, synchronized animations, reader rendering, accessibility and performance-critical interactions.

For each task, specify:

- GPT-6.2 Sol or GPT-6.2 Astra.
    
- Recommended reasoning effort.
    
- Technical justification.
    
- Whether a less resource-intensive configuration would reliably suffice.
    
- Whether independent Astra architectural or code review is warranted.
    
- Concrete escalation conditions.
    

Evaluate complexity, architectural significance, cross-module dependencies, reasoning depth, security and data-integrity implications, performance sensitivity, mistake detectability, rework costs and ChatGPT Plus usage.

Prefer Sol where sufficient. Reserve Astra for meaningful and justified advantages.

Do not assume complex-looking UI necessarily requires the most expensive model.

Base recommendations on actual implementation difficulty, available evidence and clearly identified engineering judgment.

Persist recommendations for subsequent phase mapping.

## 12. Resource Management and Completion

Persist progress after coherent design-system and screen-group checkpoints.

Reuse reference research and established technical contracts.

Conduct additional authoritative research only where it meaningfully improves design correctness or implementation precision.

Do not implement application UI code or generate final development phases.

Update planning progress and state.

Report completed design specifications, unresolved constraints and readiness for Stage 08.

Stop without beginning Stage 08.
