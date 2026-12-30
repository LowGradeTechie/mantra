# MANTRA — Planning Stage 03: Official Provider Research

## 1. Role and Background Verification

You are GPT-6.2 Sol operating at Max reasoning effort. Your responsibility is exclusively research, technical specification and planning.

Stage 01 established Mantra's complete canonical requirements and planning infrastructure.

Stage 02 researched reference applications, extension architecture, readers, downloading, design, feature parity and backup interoperability.

Read:

- AGENTS.md.
    
- USER_REQUIREMENTS.md.
    
- PRODUCT_SPEC.md.
    
- REQUIREMENTS_MATRIX.md.
    
- PLANNING_PROGRESS.md and PLANNING_STATE.md.
    
- Relevant extension and interoperability research.
    
- Existing model recommendations.
    

Verify previous deliverables and reconcile confirmed inconsistencies.

Preserve this complete prompt and register the active stage before substantial research.

Reuse completed research rather than repeating it.

## 2. Official Sources Objective

Mantra must provide a dedicated searchable Official Sources section for legitimate free and paid providers covering:

- Manga.
    
- Manhwa.
    
- Manhua.
    
- Comics.
    
- Webtoons.
    
- Novels.
    
- Web novels.
    
- Books.
    
- Ebooks.
    

**Coverage of the 50 most widely used official providers is a mandatory launch objective.**

Treat these providers as a non-negotiable product priority within legitimate technical and legal constraints.

The broader product objective is a searchable catalog containing hundreds of verified official providers, including paid platforms.

Define a concrete catalog expansion and integration rollout rather than merely claiming the architecture could theoretically support hundreds.

Users must be able to authenticate with existing legitimate accounts, access supported subscriptions and purchases, browse catalogs and read content wherever providers permit it.

## 3. Provider Selection Methodology

Identify the Top 50 using credible readership, popularity, regional availability, market relevance and other defensible evidence.

Account for both Comics and Novels, including relevant geographic and linguistic markets.

Evaluate alternative selection methodologies.

Do not arbitrarily choose providers because they are familiar or easier to integrate.

Where directly comparable popularity statistics do not exist, explain the limitations and use a transparent, evidence-supported selection methodology.

Record data dates, selection criteria and the rationale for inclusion.

Identify additional major providers for the broader catalog without compromising the mandatory Top 50 research.

## 4. Comprehensive Provider Research

For each Top 50 provider, investigate:

- Supported media categories.
    
- Languages and regions.
    
- Official APIs and SDKs.
    
- Authentication methods.
    
- Developer registration requirements.
    
- Catalog and search accessibility.
    
- Subscription access.
    
- Purchased-content access.
    
- Permitted native reading.
    
- Offline reading and downloading.
    
- Account and session restrictions.
    
- Rate limits where documented.
    
- DRM, licensing and access-control restrictions.
    
- Required partnerships or permissions.
    
- Official reader and deep-link alternatives.
    
- Security and credential-handling considerations.
    

Use current authoritative provider documentation, developer portals, official terms, integration documentation and other credible sources.

Clearly distinguish verified functionality, assumptions, inaccessible information and unresolved permissions.

Do not invent APIs, SDKs, provider capabilities or authentication mechanisms.

## 5. Integration Strategy

Evaluate legitimate integration alternatives for each provider:

1. Authorized native integration.
    
2. Supported partial integration.
    
3. Official reader access.
    
4. External deep linking.
    
5. Other explicitly permitted integration methods.
    

Prioritize the highest-quality feasible integration.

Do not treat external access as equivalent to native reading.

Where full integration is blocked, identify the precise dependency, technical limitation, permission or partnership required.

Do not bypass DRM, circumvent paywalls, compromise credentials or evade access controls.

Do not silently exclude difficult providers.

Define preliminary architecture requirements for:

- Searchable provider catalogs.
    
- Catalog categorization and filtering.
    
- Secure account management.
    
- Extensible authentication interfaces.
    
- Provider-specific capabilities.
    
- Region and language awareness.
    
- Canonical title matching.
    
- Chapter and source selection.
    
- Provider failure isolation.
    
- Efficient networking.
    
- Resource limits.
    
- Safe credential storage.
    
- Official-provider inclusion in Discovery only when explicitly enabled.
    

Ensure provider integrations cannot compromise unrelated Mantra data or credentials.

## 6. Deliverables

Create an official provider research document and compatibility matrix containing:

- Top 50 provider identities and selection rationale.
    
- Supporting sources and verification dates.
    
- Full, partial or external-access integration classification.
    
- Authentication, catalog, search, reader and download capabilities.
    
- Required permissions and prerequisites.
    
- Technical, licensing and regional constraints.
    
- Proposed implementation approach.
    
- Failure-handling requirements.
    
- Security and performance considerations.
    
- Unique requirement IDs.
    
- Preliminary acceptance criteria for each provider.
    

Create a broader catalog strategy defining:

- Additional provider identification methodology.
    
- Searchable catalog representation.
    
- Verification and maintenance procedures.
    
- Integration priority rules.
    
- Expansion batches.
    
- Distinction between discoverable providers and fully integrated providers.
    

Merge relevant requirements into PRODUCT_SPEC.md and REQUIREMENTS_MATRIX.md without weakening canonical requirements.

Challenge assumptions about provider accessibility and identify bottlenecks affecting authentication, security, scalability and maintenance.

Do not finalize the overall technology stack or implement integrations during this stage.

## 7. Strict Research Budget

First establish and persist the provider selection methodology and candidate list.

Research detailed provider integrations in batches of no more than ten providers per invocation.

Use smaller batches if individual providers require unusually substantial research.

Persist each completed batch, evidence, unresolved findings and exact continuation instructions.

Stop after the current batch instead of automatically processing every remaining provider.

Continue subsequent batches using the same verified methodology and candidate list unless a justified correction is documented.

Stage 03 is complete only when all 50 mandatory providers have documented feasibility assessments and the broader catalog strategy is sufficiently defined.

Usage conservation must come from batching and reuse, not shallow research or fabricated conclusions.

## 8. Implementation Model Recommendation

Conclude each batch and the completed stage with an **Implementation Model Recommendation**.

Persist recommendations for each sufficiently complex provider integration and shared provider-system task.

For each entry, specify:

- Recommended model: GPT-6.2 Sol or GPT-6.2 Astra.
    
- Recommended reasoning effort.
    
- Technical justification.
    
- Whether a less resource-intensive configuration could reliably complete the task.
    
- Whether independent Astra architectural or code review is warranted.
    
- Escalation conditions.
    

Account for complexity, architectural significance, cross-module dependencies, reasoning depth, credential security, data integrity, performance sensitivity, mistake detectability, rework costs and ChatGPT Plus usage.

Do not assign Astra indiscriminately to all providers. Distinguish routine authorized adapters from complex authentication, security-sensitive integrations and difficult interoperability tasks.

Prefer Sol wherever sufficient. Base recommendations on evidence or explicitly identified engineering judgment, not unsupported capability assumptions.

Mark recommendations as provisional until mapped to actual implementation phases.

Update planning progress and state, report verified provider coverage and unresolved blockers, then stop.

Do not begin Stage 04.