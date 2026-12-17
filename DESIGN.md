# DESIGN.md: ProgramingTask

> Design direction authored from the project owner's explicit choices for the root `README.md` and `assets/` schematics.

## Design Read

Reading this as: Multi-semester academic coursework archive for Politeknik Negeri Malang (D-IV Teknik Informatika, Class TI-1I) students and code reviewers, in a **Technical Blueprint** style, dial **ENERGY 2 / RHYTHM 3 / MOTION 2**.

## Dials

- **ENERGY 2 (Balanced)**: Structured engineering sheet framing, crisp hierarchy, and technical callouts without decorative hype.
- **RHYTHM 3 (Asymmetric / Varied)**: Sections shift composition intentionally from a two-zone schematic title block, to an asymmetric archive inventory and interactive weekly ledger, to a proportional 5-stage curriculum flow diagram, to a 2x2 terminal capture showcase, to compile verification and colophon.
- **MOTION 2 (Purposeful Signal-Flow)**: Animated SVG vector draw-in, signal-packet pulses tracing module progression (`week01` to `week16` and `Semester1` to `Semester2`), and proportional density bars. All motion stops under `prefers-reduced-motion: reduce`.

## Palette (Adaptive Light & Dark)

Strict 2 core colors + 1 accent + neutrals (R-29), verified at >= 4.5:1 WCAG AA contrast in both themes (R-25):

| Role | Light (`prefers-color-scheme: light`) | Dark (`prefers-color-scheme: dark`) | Purpose |
| :--- | :--- | :--- | :--- |
| Sheet Surface | `#F8FAFC` | `#0B111E` | Drafting paper / dark blueprint canvas |
| Panel Surface | `#FFFFFF` | `#101829` | Elevated schematic blocks and title plates |
| Hairline Border | `#CBD5E1` | `#24324A` | Technical border rules and registration ticks |
| Primary Ink | `#0F172A` | `#F1F5F9` | Headlines, module titles, primary values |
| Secondary Ink | `#334155` | `#CBD5E1` | Descriptions and technical metadata |
| Muted Ink | `#475569` | `#94A3B8` | Coordinate tags (`DWG-01`) and auxiliary labels |
| Core 1 (Cobalt) | `#1D4ED8` / `#EFF6FF` | `#60A5FA` / `#172554` | Structural vectors, stage labels, blueprint alignment |
| Core 2 (Teal) | `#0F766E` | `#2DD4BF` | Verified build and completed semester state |
| Accent (Amber) | `#B45309` / `#FEF3C7` | `#FBBF24` / `#1E293B` | Active signal pulse and Java module focus |

## Typography & Assets

- **Typefaces**: System UI sans (`-apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, Helvetica, Arial, sans-serif`) for human-readable prose; monospace (`ui-monospace, SFMono-Regular, Menlo, Consolas, monospace`) strictly for coordinate indices (`DWG-00`), package identifiers (`package weekN;`), and directory paths (`week01`..`week16`) where tabular alignment aids scanning.
- **Visual Assets (R-23)**: Typographic wordmark `ProgramingTask` only (no invented logo or avatar); custom animated SVG engineering schematics built solely from verified repository inventory (`Semester1/`, `Semester2/`, `98` `.java` files, `75` `.png` captures, `14` weekly folders, and `javac 26.0.2.1` compile check).

## One-Line Decision Reasons (R-31)

- **Technical Blueprint registration ticks & hairline datum lines (R-07)**: Frame the engineering sheet identity and align multi-semester coordinates without full-bleed graph-paper clutter or radial glows.
- **Adaptive Light & Dark CSS inside SVGs (R-21)**: GitHub renders READMEs in both light and dark themes; `@media (prefers-color-scheme: dark)` ensures native readability in both modes.
- **Signal-flow packet animation (R-19)**: Guides the reader's eye along the actual coursework dependency order (`Semester1` -> `Semester2`, and `week01` Foundations -> `week16` Recursion).
- **Proportional stage sizing in `semester1-flow.svg` (R-14)**: Stage bars and widths reflect real source counts (`19`, `14`, `16`, `25`, `24` files) instead of uniform identical cards.
- **No shields.io badge row, fake terminal window, or divider SVGs (R-05, R-09)**: Eliminates template visual noise so verified metrics live inside structured engineering schematics and Markdown tables.
