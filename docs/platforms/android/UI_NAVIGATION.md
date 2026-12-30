# Android navigation and screen state

U-MED-001–003, U-WHL-001–003, U-LWH-001–003 and U-NAV-001–007. This is Mantra's Android destination/layout contract. [Design system](../../shared/DESIGN_SYSTEM.md) · [Wheel geometry and physics](UI_WHEELS.md) · [Screen contracts](UI_SCREENS.md)

## Shell and handedness

The root opens **Library** on a clean install, initially Comics with the Reading category. A new media switch always chooses Library for the target medium. Restore its last ordinary Library category/tab and anchor if they exist, otherwise configured default category, otherwise Reading. The target can restore Favorites if viewed previously. Restore the target category on an explicit Categories selection. Open settings changes to the default on future entries without a remembered category unless the user explicitly navigates there. Independently remember Library and Discovery anchors per medium. Opening Discovery never also changes medium.

Content surface, type and dock follow [geometry](../../shared/DESIGN_SYSTEM.md#geometry-and-adaptive-layout). Header 56 dp minimum. Left-hand mode places the menu at the physical top left and the media rail at the physical middle left. Right-hand mirrors these placements. Behind status/system bars only fill surfaces. The Search or screen action is at the opposite top edge. Heading starts after the menu in physical placement while its text follows locale. At 200% allow a second measured header line and keep both controls available. Menu opens a solid side sheet from the same physical side, max 360 dp, min 280 when it fits, full-screen under 320 dp or at constrained height or label density. It opens via the hamburger button, with no edge-swipe dependency. Label it “Open menu.” Focus starts on the sheet heading, Escape/Back or Close restores the menu button. Its row height is ≥56 dp. Show Media (current, opens direct selector), Library, Discovery (quick access uses same root commands), Official Sources, Updates, Downloads, Statistics, Extensions, Local files, Settings and Incognito (mode label when active). Ordinary-only actions are hidden in the ephemeral shell. Persistent incognito uses the scoped menu [described here](UI_ACCOUNT_SCREENS.md#incognito).

Dock has only Library and Discovery destinations. The centered solid panel is at most 328 dp, at least 224 dp when available, min height 56 dp, radius 28, crossing neither cutout/caption nor home gesture area. Use two equal-width ≥48 dp controls with icons, text and a selected state. A root toolbar action and the menu reach Search and other destinations. Bottom list padding includes dock height, 8 dp gap and bottom inset. Tap active root once keeps current anchors. On width-limited windows size the dock to remaining width and wrap labels; let it grow in height with text. When the IME overlays Search, show Search's own top Back and expose no dock focus behind the IME. Width ≥840 dp keeps the same dock, with centered content panes and a bounded optional list/detail split for settings or local/system screens; detail pane activation is navigation state, so Back collapses the detail first. Remove the dock and both wheels from nested Details, Covers, Search, Reader, system and settings routes. Return restores the original screen/control.

With Wheels off, replace the media rail with two text segments under the root heading and the Library wheel with a horizontally scrollable row of the five labeled status chips, checked selected. Handed menu, dock, Categories and separate Favorites tab stay in place. At large type or a short split, replace either strip if required with its labeled list/radio selector. Left/right keyboard/tab traversal and native taps run the same commit commands. Do not treat rail visibility, motion setting or conventional mode as a domain preference flip. [Zangetsu conventional navigation evidence](../../planning/research/Zangetsu.md#conventional-navigation)

```text
Compact Library, left-hand mode. Right-hand mode mirrors the rail and menu.

┌────────────────────────────────────────────┐
│ Menu           Library              Search │
│         Categories  │  Favorites          │
│             [ Library wheel ]              │
│          filters / sort / view             │
│ ┌─────────┐  [poster]  [poster]            │
│ │ Comics  │  title      title              │
│ └─────────┘  [poster]  [poster]            │
│                      ...                   │
│        ( Library   │   Discovery )         │
└────────────────────────────────────────────┘
```

## Destinations and entry points

| Route | Entries and visible exits |
| --- | --- |
| Library → Categories / Favorites | Launch, dock or a committed new media. Category selector or Favorites changes only its layer. Card → Details; card Actions can edit Category and Favorite directly. Library header opens library search/sort controls; empty can open Discovery or Local files. |
| Discovery → shelf / Search | Dock and menu; “See all” pages an actual shelf. Global Search starts with current medium, switches both or one inside Search without changing the shell. Result → Details. Official Sources opens its index from menu or empty. |
| Details → Overview / Chapters → Reader | Open by stable entity. Tab and reading choice remain scoped to work/edition and route. Covers opens enlargement. Chapters opens exact release, picker and Download selection. A local detail action can open committed files offline. |
| Official Sources → Provider → account and official handoff | Directory is reachable offline. Details may link to exact provider/product record and its eligible action where reviewed. Auth and external handoff are initiated on user action with scope and return context. |
| Downloads / Local files | Menu, completion notice when appropriate, Details → Manage downloads and eligible import. Storage, cancellation, export and reader open are separate actions. |
| Updates / Statistics / History | Menu, in-app discovery count, or validated ordinary alert. Work item resolves into current authorized entity. Filter and paging state restored by stable key. |
| Extensions / Settings | Menu, approved empty/error entry points and Reader settings. Extensions owns install/update/review and default metadata selector. Settings has linked configuration leaves and search. |
| Sync / Backup import / Incognito | Settings → Synchronization, Backup & import and Privacy. Incognito also available in menu. These are scoped paths, described in [account and data screens](UI_ACCOUNT_SCREENS.md). |
| Tutorial | Automatic first launch, replay via Settings → Help → Replay tutorial. Demo destinations run inside a separate scoped route stack. |

```mermaid
flowchart TD
  Start[Start or restore scope] --> Gate{First launch tutorial due?}
  Gate -->|Yes| Demo[Offline tutorial]
  Gate -->|No| L[Library]
  Demo --> L
  L <--> D[Discovery]
  L --> S[Search]
  D --> S
  S --> W[Details]
  L --> W
  D --> W
  W --> R[Native Reader]
  W --> O[Provider details]
  M[Root menu] --> L
  M --> A[Downloads / Local files]
  M --> F[Statistics / Updates]
  M --> E[Extensions / Settings]
  M --> O
  E --> B[Cloud / Backup / Privacy]
```

## State, Back and deep links

- Keep one bounded active shell stack of typed route keys, with separate lightweight per-media root/Library selection, filter/sort, first visible stable key and pixel offset records. Scope all keys to profile/session. Reader restore uses its exact typed locator and edition/revision rather than dp offsets. A regular screen anchor is a best-effort stable ID + local row offset; if removed, choose the next surviving item at the old ordering key or previous if final, then the screen heading. Do not bind to recycled view references or array indices. Keep anchor state for at most the two media root/primary tab projections and the active stack, with at most ten in-stack entries and no whole result sets, covers, credentials or terms from remote results in the saved bundle. Exceeding stack depth replaces repeated entity routes logically with most recent and gives a parent route.
- Durable ordinary intent uses the existing `ui.media`, `ui.handedness`, `ui.motion` and `library.default_category.<media>` sender/validator keys. Initial handedness “System default” resolves to physical right unless an explicit local choice is applied. Default motion is `system`; support `standard` and `reduced` under OS/device precedence. Store `navigation mode`, wheel feedback, profile render constraints and tutorial progress locally; they do not extend the portable allowlist. Automatic restoration or an inbound deep link does not emit a portable media preference. A durable inbound preference change is eligible next safe root entry or explicit preference screen refresh. It does not move a live reader or interrupt a local gesture. Profile changes cancel active gestures, session work and pending results before binding the new scope. Persistent-private and ephemeral behavior follow prior scope contracts.
- First restrict command handling to the current top route, presentation and accessible focus. Android Back closes current popover, local item actions, active wheel, discard sheet or cover, then selection mode or IME as appropriate, then the visible child route. Back in Reader acknowledges the scoped checkpoint via the existing command and restores entry route/focus. Back from Search closes IME first when shown; next cancels the query generation and returns to its origin. Back on root Discovery returns to Library for that medium, preserving Discovery. Back on root Library hands off to OS; explicit ordinary deferred work survives. Switching a root does not accumulate back entries. A handedness/layout resize keeps a logical anchor, cancels preview only and places controls using new insets. Private exit requires the mode/lifecycle rule even at private root. Android Back, toolbar Back, keyboard Escape and assistive dismissal use the same precedence. API 33+ register supported predictive Back with matching pop target/overlays, API 23–32 ordinary Back handling. Preview has no side effect; cancel restores content and focus.
- Entry supports internal work, chapter, update and Downloads routes keyed by opaque stable IDs and version and established provider handoffs. Released verified App Links, if enabled with a controlled associated domain, map only to trusted route kinds; absent that infrastructure use internal intents, safe official outbound links and the existing approved OAuth return mechanism. Validate inbound work/edition/chapter relations, origin and grant on resolve; a link never carries secrets, permissions or executable data. A notification link is immutable, normal-scope and verified against its discovery and eligible category; clicking opens Updates or exact entitled Details/Chapters, with resumed focus on relevant row. Deleted, corrected, withdrawn or unknown target → honest “Title unavailable” or Updates with return to the appropriate Library. No protected body fetch or source enablement on link arrival. If current scope is private, offer “Return to regular mode and open” (exit confirmation where required) and “Stay incognito.” Use the ordinary target only after explicit scope exit. During tutorial defer ordinary external routes behind a neutral Continue tutorial/Leave tutorial choice. Profile/account authorization callback is a validated state transition, not an inbound content deep link. [Android App Links](https://developer.android.com/training/app-links) · [Android Back](https://developer.android.com/guide/navigation/custom-back/predictive-back-gesture)
- After root change announce committed destination and current medium once. On opening a media selector retain return focus when choice is unchanged. On a change via modal/keyboard keep focus on the equivalent active medium control if it exists, otherwise heading. On entry/exit of an item view keep an anchor for its originating action. Snapshot and focus require current generations; previews, skeletons and recycled rows never announce as newly selected. [Accessibility](UI_ACCEPTANCE.md#input-focus-and-announcements)

## System gesture and window rules

Measure safe spans from system bars, caption/letterbox, visible IME, cutout and hinge. Draw only backdrop behind these. At API 29+ also respect both physical system gesture insets for rail hits, with an extra 8 dp guard. The rail exclusion list is empty and no full-height gesture catcher is installed. If the surface cannot fit, the top Media selector retains the same commands. Reader owns gestures only in its disjoint viewport and allows system Back. At API 23–28 use compatibility window insets and safe bar space, with legacy three-button contrast. Recompute on display/window/size, joystick and accessibility changes as appropriate. [Android gesture navigation](https://developer.android.com/develop/ui/views/touch-and-input/gestures/gesturenav) · [Edge to edge](https://developer.android.com/develop/ui/views/layout/edge-to-edge)
