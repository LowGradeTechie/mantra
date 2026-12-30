# MANTRA — Planning Stage 03: Official Provider Research

## Background Verification

Stage 01 established Mantra's canonical requirements and planning infrastructure.



Stage 02 researched reference applications, feature parity, extension architecture, readers, downloading, design and backup interoperability.



Read AGENTS.md, USER_REQUIREMENTS.md, planning progress and state, relevant requirements and extension research.



Verify previous deliverables. Preserve this complete prompt and register the active stage before substantial work.



Reuse existing research rather than repeating it.

## Objective

Mantra must provide a dedicated searchable Official Sources section supporting legitimate free and paid manga, manhwa, manhua, comic, webtoon, novel, web novel and ebook platforms.



**Coverage of the 50 most widely used official providers is a mandatory launch objective.**



The architecture must support hundreds of additional providers without fundamental redesign.

## Provider Selection

Identify 50 major official platforms using credible readership, popularity, regional availability and market relevance information.



Establish a transparent selection methodology covering Comics and Novels across relevant regions and languages.



Do not arbitrarily select convenient providers merely because they are easier to integrate.



Where reliable comparable popularity metrics are unavailable, document the evidence and limitations of the ranking methodology.

## Research Requirements

For each provider, determine:

- Supported media categories, languages and regions.
- Official API or SDK availability.
- Permitted authentication mechanisms.
- Catalog and search capabilities.
- Subscription and purchased-content access.
- Permitted native reading capabilities.
- Offline reading and download restrictions.
- DRM, licensing and integration constraints.
- Required developer registration, permissions or partnerships.
- Official reader access and deep-link alternatives.

Prioritize authorized native integrations.



Where direct integration is unavailable, define the closest permitted alternative.



Never bypass DRM, circumvent paywalls, compromise credentials, fabricate APIs or misrepresent unsupported capabilities.



Do not mark providers as fully integrated merely because an external link exists.

## Architectural Requirements

Establish requirements for:

- Searchable and categorized provider catalogs.
- Secure provider account management.
- Extensible provider authentication and integration interfaces.
- Region and language awareness.
- Provider capability disclosure.
- Integration with canonical title matching and source selection where supported.
- Separation of provider-specific implementations from shared application logic.
- Inclusion in unified Discovery only when explicitly enabled by the user.

## Deliverables

Create an official provider research document and compatibility matrix containing:

- Selected providers and selection rationale.
- Supporting sources and verification dates.
- Full, partial or external-access integration classifications.
- Authentication, search, catalog, reader and download capabilities.
- Implementation prerequisites and technical limitations.
- Required permissions or partnerships.
- Unique requirement IDs for every provider.

Merge results into PRODUCT_SPEC.md and REQUIREMENTS_MATRIX.md without weakening canonical requirements.



Do not silently exclude providers because integration is difficult. Record external blockers explicitly.

## Strict Research Budget

First establish the provider selection methodology and candidate list.



Then research providers in batches of no more than ten per invocation.



Persist each completed batch, evidence, outstanding providers and exact continuation instructions.



Stop after the current batch rather than automatically processing every remaining provider.



Subsequent invocations must continue from the saved provider list and methodology.



Mark Stage 03 complete only after all 50 providers have documented coverage assessments.



Do not implement integrations, finalize the technical architecture or begin Stage 04.



Update planning progress and state, report completed provider coverage and blockers, then stop.
