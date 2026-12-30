# Mantra design system

Stage 07 design contract for Comics and Novels. Use the display hierarchy and neutral/cranberry palette observed in [Exquisive](../planning/research/Exquisive.md), with Mantra's own mark, typography roles, solid surfaces and reading controls. [Brand and production assets](BRANDING.md) · [Android navigation](../platforms/android/UI_NAVIGATION.md) · [Screen catalog](../platforms/android/UI_SCREENS.md) · [Accessibility and acceptance](../platforms/android/UI_ACCEPTANCE.md)

## Color tokens

Values are opaque sRGB except the named decorative seam. System, Light and Dark are appearance options. System is the initial choice. Persist the choice independently of reader presets. Themed app icons follow the launcher. Mantra UI color tokens stay stable across wallpapers. Only the selected reading theme changes the reader canvas and text. Legacy status/nav bars use an opaque surface with system glyph contrast.

| Token | Light | Dark | Use |
| --- | --- | --- | --- |
| `surface.page` | #F9F8F5 | #0A0A0C | App background, static backdrop |
| `surface.panel` | #FFFDFB | #15151A | Sheet, dock, shelf card information |
| `surface.raised` | #EEEAE5 | #202029 | Pressed neutral surfaces, placeholder, active-queue background |
| `text.primary` | #12121A | #FDFDFD | Body, names and icons requiring strongest contrast |
| `text.secondary` | #4A4857 | #BBB8C4 | Provenance, group, metadata and unselected labels |
| `text.quiet` | #575464 | #A4A0AD | Optional metadata, hints and readable unavailable labels |
| `outline.control` | #706B79 | #777382 | Meaningful 1 dp edge for controls and unselected outlines |
| `seam.decorative` | #12121A at 9% | #FDFDFD at 12% | Optional grouping separator |
| `accent.fill` | #B91C3A | #C41E3A | Filled affirmative brand surface |
| `accent.pressed` | #9F1731 | #A71831 | Pressed filled affirmative |
| `accent.onFill` | #FFFDFB | #FDFDFD | Label and icon inside either accent fill |
| `accent.ink` | #9F1731 | #FF8294 | Underlined links, selected indicators |
| `selection.bg` | #F8DCE1 | #3B1C26 | Selected controls, with checkmark/indicator and strong label |
| `focus.ring` | #842035 | #FFACB7 | 2 dp outer focus stroke with 2 dp gap in the actual surrounding surface color |
| `scrim.modal` | #000000 at 48% | #000000 at 64% | Modal mask outside the solid panel |
| `scrim.art` | #0A0A0C at 80% | #0A0A0C at 80% | Reserved image overlay, with #FDFDFD label; use a solid #0A0A0C plate when overlay layering or rights are unknown |

| Label or state | Light fill / ink | Dark fill / ink | Redundant cue |
| --- | --- | --- | --- |
| Plan to Read / informational | #E4EEFB / #244774 | #203047 / #BDD9FF | Bookmark outline / info icon |
| Reading / success | #E3F1E7 / #20513B | #243C32 / #A9E1C4 | Open book / check |
| On Hold / warning | #F7EDD7 / #664509 | #3B3020 / #FFDA9F | Pause / warning triangle |
| Completed | #ECE5F8 / #4E386D | #2F2943 / #DCCBFF | Circle check |
| Dropped | #F5E5E8 / #723446 | #39262B / #F3BAC6 | Minus circle |
| Error / destructive | #F9DFE4 / #84132B | #421D27 / #FFC2CB | Error icon, action-specific verb |
| Private | Completed pair | Completed pair | Persistent “Incognito” and mode text plus shield |

Contrast floors for implementation are 4.5:1 for all operational text and 3:1 for actionable outlines, icons, focus and selected indicators against adjacent surfaces. Normal surface pairs measure at least 14.48:1 primary, 6.93:1 secondary and 5.71:1 quiet. The lowest selected ink and control edge pairs round to 6.18:1 and 3.30:1 respectively. Accent button text reaches 6.29:1 light and 5.74:1 dark. Category text reaches at least 7.46:1. The dark raw accent reaches 3.39:1 on the dark page and is reserved for fill. Keep action/scrim text on the specified backing. Use quieter labels and an explicit reason for unavailable operations, with full contrast where the reason is visible. Selection, urgency, membership and unavailable states always have text and/or a distinct shape. [W3C contrast method](https://www.w3.org/WAI/WCAG22/Understanding/contrast-minimum.html) · [Non-text contrast](https://www.w3.org/WAI/WCAG22/Understanding/non-text-contrast.html)

Reader themes (paper / ink) are Day #F9F8F5 / #12121A, Night #111116 / #E2DFD9, Warm #F3E6CB / #302419 and E-ink #FFFFFF / #000000. E-ink UI uses black ink and keylines on white, with text/checks/outlines for category and state. User comic color transforms apply inside content boundaries. Reader chrome, notices, HUD and modal use accessible pairs independent of those transforms.

## Typography

Sizes and minimum line heights are sp. Android measure and baseline from actual font metrics and system font scaling. Allow line growth for combined marks and fallback scripts. Use Inter Tight 3.004 weight 700 on display roles with supported glyphs. Use the platform `sans-serif` family for general UI, matching the reference body's use of a system stack. Weight 500 is system medium, 700 is system bold when the display face is unavailable. Use OpenType tabular numbers when available for duration, counts and chapter deficits, aligned to a stable edge regardless. [Font source, fallback and package budget](BRANDING.md#typeface-provenance-and-production)

| Role | Size / min line | Weight and tracking | Placement |
| --- | --- | --- | --- |
| Display | 32 / 36 | 700 −0.03 em | Onboarding welcome, one major detail title only |
| H1 | 26 / 32 | 700 −0.025 em | Root screen and wide-detail titles |
| H2 | 20 / 26 | 700 −0.01 em | Shelf and modal section |
| H3 | 17 / 24 | 700 0 | Prominent subject row and reader chapter heading |
| Body | 16 / 24 | 400 0 | Standard prose, notices and input |
| Long body | 16 / 28 | 400 0.01 em | Synopsis and extended help |
| Label | 14 / 20 | 500 0.01 em | Buttons, tabs and primary control |
| Meta | 13 / 18 | 400 0 | Source, status, group and optional counts |
| Caption | 12 / 16 | 500 0.04 em | Short optional visual context with no critical data |

Display and reader setting sizes are distinct. Use sentence case and native scripts. Prominent names and actionable labels remain legible at 200% system type. Truncation is limited to compact, independently labeled poster cards with a discoverable complete title in details and accessibility. Active selection, explicit errors, prices, operation labels and forms wrap fully. Scaled tab rows may scroll or switch to a radio list. Buttons grow vertically before truncating. Handle mixed script title and number spans with platform bidi wrapping.

## Geometry and adaptive layout

| Token | Value | Application |
| --- | --- | --- |
| Spacing scale | 2, 4, 8, 12, 16, 20, 24, 32, 40, 48, 64 dp | 4 dp baseline; 2 dp optical adjust; 8–12 between related controls; 20–24 between sections |
| Page margins | 12 dp below 360 width, 16 at 360–599, 24 at 600–839, 32 at 840+ | After insets and safe panel partition; centered content envelope up to 1,200 dp |
| Shape | 4 dp inset corner, 8 dp cover/row, 12 dp panel, 20 dp sheet top, half-height pill | Stroke snaps to physical pixels; selected outline 2 dp |
| Touch | Min 48 × 48 dp, typically 8 dp gap; icon drawing 24 × 24 with ~2 dp stroke | Native hit bounds are disjoint. Adjacent rows may touch boundaries. Decorative icons and pictures have no focus stop. |
| Row minimums | 56 dp single line, 72 dp two-line, 88 dp for cover-led rows | Content may grow freely. Align row actions at top for multi-line items. |
| Bar and sheet | Top bar 56 dp minimum; brand dock 56 dp; form footer ≥64 dp including 8 dp vertical gap; modal pane max 560 dp | Add system insets separately. Small/short or IME-crowded dialog uses full-screen bounded scroll. |
| Elevation | 0 dp page/panel, 2 dp dock, 4 dp active wheel, 8 dp sheet | Keep depth through outlines/surface steps. Drop shadows in constrained/pressure and e-ink. Use no persistent blur. |
| Cover tile | 2:3 image, 8 dp radius, 8 dp to title, 4 dp to subtitle, three-state cover | [Density and budgets](../platforms/android/UI_COVERS_AND_ONBOARDING.md#cover-pipeline) |

Compact width is below 600 dp, medium 600–839 dp, expanded 840 dp and above, based on current usable window, never device model. Treat height below 480 dp as short. Details and two-pane settings use wide variants only at 840 dp+ and when both panes meet minima. Hinge/cutout boundaries participate in measured span. Keep Library/Discovery dock below content for all window classes, except when root controls are intentionally absent. [Android window size classes](https://developer.android.com/develop/ui/views/layout/use-window-size-classes)

## Components and states

| Component | Anatomy, focus and normal/selected states | Loading, pressed, failure and unavailable |
| --- | --- | --- |
| Button | Primary accent pill min height 48 dp (Read 52), padding 16 dp x 12 dp, 8 dp icon gap. Secondary uses solid panel and control edge. Tertiary is underlined when a link, with a 48 dp true target. Use visible action verbs. | Press swaps fill immediately. Progress keeps same width, shows action in progress and blocks duplicates. On failure offer Retry to fresh consent as required. Unavailable control uses quiet text plus visible reason. |
| Tab / segmented control | 48 dp minimum per item, label and optional icon/count. Selected text plus underline (2 dp) or selected background and check. Layout may scroll with stable left/right or start/end label without motion on focus. | Use same location through data refresh. A real empty tab remains selectable. Focus and checked/selected are independent. |
| Poster and title row | 2:3 cover with solid text space below or beside. Name, one useful source/progress/status line, full labeled action button when card is a multi-action row. One open-details target plus distinct Actions when interactive. | Initial fallback has reserved shape. During refresh retain safe content and focus. Missing image keeps readable name. Press uses surface change. Read/queued/favorite markers have name/action equivalents. |
| List row and checkbox/radio | Stable key, optional 24 dp leading icon, one item label and secondary text if needed. Use explicit selected control and count when rows are checked. Mixed selection says which subset is selected. | Disabled role gives reason. Pending staged choice is labeled and distinct from a saved state. Avoid multiple focus stops for a single actionable row unless it has a separate operation. |
| Chapter row | Stable release ID, chapter name plus release group or status if present, read/bookmark/local indicators, named Actions target. Include selected state when in batch mode. | Keep place under failure. Queued/retry/stale states are readable. Apply the publication-date exclusion to name, subtitle and chapter-browser snippets. |
| Status strip / banner | Title, one or two actionable sentences, icon, optional 48 dp action. Progress uses a determinate bar and textual value when total is known, otherwise steady “Preparing…” plus Cancel when supported. | Inline within responsible region. Throttle announcements while preserving terminal changes. Keep stale locally legal results behind clearly labeled errors. |
| Search / field | Min 48 dp, persistent label, input value, clear action and explicit filter button. Search accepts IME Search and keyboard Enter. | Cancel obsolete request generations. Show inline field error/instructions. Retain actual text across safe restoration. Secret fields never enter saved UI state. |
| Context menu / sheet / dialog | Modal surface panel and 20 dp top corners, headings followed by short labels and dividers. Keyboard and screen-reader focus contained. Explicit Close and predictable Back. | Default focus safe, with confirm separate for destructive operations. Drag dismissal supplements a labeled path. Reflow to full screen at large type if needed. Return focus to originating stable key or visible heading. |
| Confirmation / Undo | Explain target and consequence next to the commit action. Sync/deletion, publisher changes, file replacement and category conflicts use explicit review. Snackbar min 56 dp with single Undo and an accessible equivalent where outcome can be reversed. | Use OS recommended timeout where available, base Undo 8 s. Acknowledgement follows authoritative commit; Undo issues a new version-checked command. If the revision advanced, refresh and offer a new choice. |
| Cover placeholder | Equal image geometry with raised surface, a 24 dp media icon at center and no extra focus target. Use a distinct offline status only when it informs the next action. | Static first render, decoded image can fade once, preserve shape. Integrated thumbnail plus adjacent title announces once. Enlargement button has a separate label. |

Use native button, radio, check and list semantics, not pictograms alone. Icon set is Mantra-authored geometric line artwork on a 24 dp viewBox with extrema inside 2..22 and rounded 2 dp strokes. Active favorite uses a filled heart plus state, not star. The star is reserved for highest chapter coverage. Include book-open (Comics), book-spine (Novels), bookmark, menu, back, filter, search, download, source, sort, check, status, clock, shield, more and storage glyphs. Directional navigation icons mirror by locale; the brand mark and physical handedness do not.

The [Android interaction contract](../platforms/android/UI_WHEELS.md#shared-motion-tokens) supplies timing, easing and global cancellation. The [screen profiles](../platforms/android/UI_SCREENS.md) add feature-specific layouts, actions and recovery. [Adaptive and access tests](../platforms/android/UI_ACCEPTANCE.md) qualify all components.
