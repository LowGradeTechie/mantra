\# MANTRA — Planning Stage 02: Reference Application and Feature Research\
\
\## 1. Role and Background Verification\
\
You are GPT-6.2 Sol operating at Max reasoning effort, responsible exclusively for Mantra's research, architecture and development planning.\
\
Mantra is an open-source Android-first comic and novel reader with the tagline "Stories without boundaries."\
\
Stage 01 established the complete canonical product requirements, repository infrastructure, requirements matrix, planning roadmap, persistent state and permanent engineering protocol.\
\
Read:\
\
\- AGENTS.md.\
&#x20;   \
\- docs/planning/USER_REQUIREMENTS.md.\
&#x20;   \
\- PLANNING_ROADMAP.md, PLANNING_PROGRESS.md and PLANNING_STATE.md.\
&#x20;   \
\- PRODUCT_SPEC.md.\
&#x20;   \
\- REQUIREMENTS_MATRIX.md.\
&#x20;   \
\- Existing research and model-recommendation records.\
&#x20;   \
\
Verify actual Stage 01 deliverables and completion criteria.\
\
Preserve this complete prompt under docs/planning/prompts/ before substantial work.\
\
Resolve confirmed documentation inconsistencies without unnecessarily repeating completed work or overturning valid decisions.\
\
Record essential missing prerequisites as blockers rather than inventing them.\
\
\## 2. Research Objectives\
\
Conduct comprehensive, evidence-based research into:\
\
\- Zangetsu: [https\://github.com/Spyou/Zangetsu]\(https://github.com/Spyou/Zangetsu)\
&#x20;   \
\- Exquisive: [https://exquisive-mun.vercel.app/]\(https://exquisive-mun.vercel.app/)\
&#x20;   \
\- Kotatsu Reader.\
&#x20;   \
\- Kotatsu-Redo.\
&#x20;   \
\- Mangayomi.\
&#x20;   \
\
Locate authoritative repositories, documentation and relevant releases for references without supplied URLs.\
\
Verify project identities, maintenance status, inspected revisions and applicable licenses.\
\
Prefer original source code, official documentation, release notes, configuration files and reproducible observations.\
\
Use additional authoritative sources where necessary to resolve architectural uncertainties.\
\
Research deeply enough to produce implementation-ready findings. Avoid indiscriminate repository exploration that does not improve the eventual specification.\
\
\## 3. Application-Specific Research\
\
\### Zangetsu\
\
Inventory its actual:\
\
\- Navigation and menus.\
&#x20;   \
\- Discovery/Home layout and behavior.\
&#x20;   \
\- Media details pages.\
&#x20;   \
\- UI components.\
&#x20;   \
\- Animations, gestures and transitions.\
&#x20;   \
\- Comic and novel reader functionality where applicable.\
&#x20;   \
\- Library and content-management features.\
&#x20;   \
\- Settings.\
&#x20;   \
\- Accessibility.\
&#x20;   \
\- Loading and exceptional states.\
&#x20;   \
\- Smaller quality-of-life features.\
&#x20;   \
\
Identify relevant implementation files, dependencies, architectural patterns and performance implications.\
\
Determine which behaviors Mantra should reproduce, adapt or supersede.\
\
\### Exquisive\
\
Inspect actual stylesheets, assets, font declarations and design configuration.\
\
Identify:\
\
\- Font families and variants.\
&#x20;   \
\- Typography hierarchy.\
&#x20;   \
\- Exact color values.\
&#x20;   \
\- Semantic color usage.\
&#x20;   \
\- Design tokens.\
&#x20;   \
\- Component styling.\
&#x20;   \
\- Spacing, shapes and visual hierarchy.\
&#x20;   \
\
Verify asset and font licensing.\
\
Where exact reuse is unavailable, document the restriction and closest legitimate alternative.\
\
Do not infer exact values solely from visual appearance.\
\
\### Kotatsu Reader and Kotatsu-Redo\
\
Investigate actual reader functionality, gestures, chapter navigation, reader customization, settings, accessibility and quality-of-life features.\
\
Inspect Kotatsu-Redo's actual download implementation, including:\
\
\- Queue architecture and state transitions.\
&#x20;   \
\- Download concurrency.\
&#x20;   \
\- Scheduling.\
&#x20;   \
\- Storage organization.\
&#x20;   \
\- Download metadata.\
&#x20;   \
\- Atomicity and integrity.\
&#x20;   \
\- Resumability.\
&#x20;   \
\- Retries.\
&#x20;   \
\- Cancellation.\
&#x20;   \
\- Duplicate prevention.\
&#x20;   \
\- Failure and interruption recovery.\
&#x20;   \
\- Offline content indexing.\
&#x20;   \
\- Offline reading.\
&#x20;   \
\- Source comparison and relative chapter-count presentation.\
&#x20;   \
\
Identify the implementation details responsible for its reliability and efficiency.\
\
Mantra should reproduce its relevant downloading behavior and logic as closely as technically and legally possible, rather than replacing it with a generic downloader.\
\
\### Mangayomi\
\
Investigate:\
\
\- Extension architecture.\
&#x20;   \
\- Extension discovery and management.\
&#x20;   \
\- Supported media types.\
&#x20;   \
\- Source interfaces.\
&#x20;   \
\- Interoperability.\
&#x20;   \
\- Reader features.\
&#x20;   \
\- Backup formats.\
&#x20;   \
\- Migration opportunities.\
&#x20;   \
\- Relevant performance and security characteristics.\
&#x20;   \
\
\### Cross-Application Research\
\
Investigate actual backup formats and identify other widely used reading applications worth supporting.\
\
Document:\
\
\- Recoverable metadata and progress.\
&#x20;   \
\- Category and favorite representations.\
&#x20;   \
\- Source identifiers.\
&#x20;   \
\- Version differences.\
&#x20;   \
\- Compatibility issues.\
&#x20;   \
\- Migration constraints.\
&#x20;   \
\- Relevant dependencies.\
&#x20;   \
\- Licensing and code-reuse obligations.\
&#x20;   \
\
Inventory smaller features as carefully as prominent functionality.\
\
Mantra must achieve or exceed the combined relevant feature coverage of these references, except where explicitly conflicting with canonical requirements.\
\
Do not inherit external tracking integrations or other explicitly excluded functionality.\
\
\## 4. Comparative Engineering Analysis\
\
Evaluate competing reference implementations and patterns rather than automatically selecting the first familiar approach.\
\
Compare their:\
\
\- Performance and memory characteristics.\
&#x20;   \
\- Reliability and interruption handling.\
&#x20;   \
\- Maintainability.\
&#x20;   \
\- Security.\
&#x20;   \
\- Platform compatibility.\
&#x20;   \
\- User experience.\
&#x20;   \
\- Architectural complexity.\
&#x20;   \
\- Dependency and licensing implications.\
&#x20;   \
\
Identify reference behaviors that would perform poorly on extremely weak hardware and define research-backed improvement opportunities.\
\
Challenge assumptions, identify hidden edge cases, and distinguish observed behavior from inferred implementation intent.\
\
Do not prematurely select Mantra's complete technology stack.\
\
\## 5. Research Deliverables\
\
Create structured research documents under docs/planning/research/ containing:\
\
\- Verified feature inventories with stable requirement IDs.\
&#x20;   \
\- Application-specific design findings.\
&#x20;   \
\- Actual animation and interaction findings.\
&#x20;   \
\- Reader and download architecture findings.\
&#x20;   \
\- Extension and interoperability findings.\
&#x20;   \
\- Backup-format and migration findings.\
&#x20;   \
\- Comparative implementation assessments.\
&#x20;   \
\- Licensing and asset constraints.\
&#x20;   \
\- Source URLs, relevant files, revisions and verification dates.\
&#x20;   \
\- Explicitly unverified findings.\
&#x20;   \
\- Assumptions and outstanding research gaps.\
&#x20;   \
\
Merge inherited relevant features into PRODUCT_SPEC.md and REQUIREMENTS_MATRIX.md.\
\
Distinguish reference-derived requirements from explicit user requirements and optional improvements.\
\
Do not weaken or overwrite USER_REQUIREMENTS.md.\
\
For significant findings, provide sufficient technical detail, dependencies, failure behavior, preliminary acceptance criteria and performance implications to support later architecture.\
\
Do not present inaccessible or uninspected functionality as verified.\
\
\## 6. Research and Usage Management\
\
Research one reference application or coherent subsystem at a time.\
\
Persist findings immediately after meaningful checkpoints.\
\
Perform extensive research where it improves engineering decisions, but do not repeatedly retrieve evidence already recorded.\
\
If necessary, stop at a completed application-specific checkpoint and provide exact continuation instructions.\
\
Preserve all relevant context for continuation in a completely separate conversation.\
\
Do not implement application code or begin Stage 03.\
\
\## 7. Completion and Implementation Model Recommendation\
\
Verify feature coverage against the canonical requirements and actual inspected reference functionality.\
\
Update planning progress, planning state, research indexes and decision records.\
\
Conclude with an \*\*Implementation Model Recommendation\*\* covering every prospective development area and sufficiently complex task identified during this research.\
\
Persist the recommendations in docs/planning/MODEL_RECOMMENDATIONS.md.\
\
For each entry, specify:\
\
\- GPT-6.2 Sol or GPT-6.2 Astra.\
&#x20;   \
\- Recommended reasoning effort.\
&#x20;   \
\- Technical justification.\
&#x20;   \
\- Whether a less resource-intensive configuration would reliably suffice.\
&#x20;   \
\- Whether independent Astra architectural or code review is warranted.\
&#x20;   \
\- Concrete escalation conditions.\
&#x20;   \
\
Consider technical complexity, architectural significance, cross-module dependencies, reasoning depth, security, data integrity, performance sensitivity, detectability of mistakes, rework costs and ChatGPT Plus usage.\
\
Prefer Sol when technically sufficient. Reserve Astra for meaningful, evidence-based engineering advantages.\
\
Allow different tasks within the same future phase to receive different recommendations.\
\
Label preliminary recommendations as provisional until Stage 08 establishes actual development phases. Do not invent unsupported model capabilities or reasoning settings.\
\
Report completed research, coverage, remaining gaps and readiness for Stage 03.\
\
Stop without beginning Stage 03.
