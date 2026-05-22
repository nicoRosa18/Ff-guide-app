# Free Fire Competitive Redesign Design

## Summary

Redesign the app from a visually noisy rewards-first home into a modern, minimal, professional companion for Free Fire players who want to improve. Keep the existing monetization mechanics around points, rewarded ads, unlocks, daily rewards, ranking, and banner ads, but move them behind the product promise of useful competitive guidance.

The approved direction is:

- Visual style: `Utility Clean`
- Product structure: `Coach Hub`
- Primary product pillar: `Sensi Lab`
- Audience: beginner, intermediate, and competitive Free Fire players
- Monetization posture: mixed value delivery, where the user receives a useful free result before advanced unlocks

## Current-State Audit

The current home screen is a two-column grid of large image cards with heavy scrims, loud promo art, several locked items, bright reward calls to action, and a persistent ad banner. It feels closer to a promotional rewards catalog than a professional improvement tool.

The codebase already contains useful building blocks:

- Sensitivity presets and unlock logic
- Weapon categories and weapon detail views
- Character, pet, vehicle, map, and tips screens
- Daily codes, daily rewards, points, unlocks, and ranking
- Mini-games and practice-like experiences

The problem is not only styling. The information hierarchy currently gives high visibility to accounts, collaboration content, diamonds, macros, cards with promo copy, and unlock states before it gives the player a clear path to improve.

## Product Goals

1. Make the first impression feel modern, clean, credible, and professional.
2. Make sensitivity guidance the strongest reason to install and revisit the app.
3. Help three player levels without mixing all content into an undifferentiated card grid.
4. Convert existing useful content into structured improvement modules.
5. Preserve monetization opportunities without degrading trust or hiding all value behind ads.
6. Create a design system that can scale across screens and future content.

## Non-Goals

- Do not remove the current points, unlocks, rewarded ads, rewards, or ranking systems in the first redesign.
- Do not turn the app into a landing page or a promo feed.
- Do not make collaboration/event art the visual identity of the core app.
- Do not promise live competitive accuracy unless content has a maintenance process and source trail.
- Do not rely on a purchased UI pack as the product architecture.

## Visual Direction

### Utility Clean

The approved visual language should feel like a polished companion utility:

- Light or neutral surfaces with clear hierarchy
- Restrained gamer accents instead of neon overload
- Compact, readable cards and tool panels
- High-contrast typography with strong spacing discipline
- Product imagery used selectively where it adds context
- Cleaner icons, badges, filters, chips, progress indicators, and data rows
- Rounded corners and elevation kept restrained

The app can still feel related to Free Fire through:

- Content taxonomy
- Weapon, map, HUD, and role visuals
- A few controlled accent colors
- Dynamic hero modules for high-value tools or current guides

It should not depend on:

- Full-screen character wallpapers behind text
- Overprinted thumbnails with several headlines
- Random high-saturation gradients per card
- Large locked overlays as the dominant first-view signal

## Design System Strategy

Build a small Compose design system on top of Material 3 rather than styling each screen independently.

### Foundations

- Color tokens for background, surface, surface elevated, border, text primary, text secondary, accent, warning, success, and monetization highlights
- Typography tokens for title, section title, card title, body, metadata, stat value, and helper text
- Spacing scale and component radii
- Icon usage rules
- Motion rules for transitions, progress, selection, and unlock affordances

### Core Components

- App scaffold with top bar and primary navigation
- Points badge
- Section header
- Primary CTA module
- Guide card
- Tool card
- Stat chip and filter chip
- Locked premium panel
- Ad placement shell
- Empty, loading, and stale-content states
- Wizard progress header and choice tiles

### Third-Party UI Packs

Third-party assets may accelerate polish, but only after license review and fit review.

Recommended use:

- Figma mobile UI references for layout exploration
- Icon packs with clear commercial licensing
- Minimal illustration or map marker assets where they clarify content
- High-quality onboarding/wizard patterns adapted to Compose

Avoid:

- Shipping a visually unrelated gaming HUD pack as the app foundation
- Large external art packs that increase APK weight without improving utility
- Assets that create trademark, attribution, or redistribution ambiguity

## Information Architecture

### Primary Navigation

Recommended primary destinations:

1. `Inicio`
2. `Sensibilidad`
3. `Entrena`
4. `Guias`
5. `Recompensas` or `Perfil`

If bottom navigation becomes too crowded, `Recompensas` can live inside `Perfil` or as a top-level entry reachable from the points badge.

### Home: Coach Hub

The redesigned home should answer one question immediately: "What can I do now to improve?"

Recommended first viewport:

1. App identity, greeting/value statement, and points badge
2. `Sensi Lab` primary module
3. Shortcuts for `Meta`, `Mapas`, `Entrena`, and `Personajes`
4. A recommended learning item based on level or last activity

Recommended lower home sections:

- `Para tu nivel`
- `Lo mas util hoy`
- `Rutina corta`
- `Recompensas` teaser
- Optional ranking teaser

### Repositioned Existing Content

Keep in the improvement core:

- Sensitivity
- Weapons
- Maps
- Characters
- Pets where they affect play decisions
- Vehicles where they affect rotations or map decisions
- Tips if rewritten as actionable guides

Move out of the core home:

- Accounts
- Diamonds
- Macros
- Collaboration content such as Jujutsu Kaisen
- Privacy policy

Those items can live in `Extras`, `Recompensas`, `Perfil`, or secondary settings depending on their purpose.

## Sensi Lab

### Product Role

`Sensi Lab` is the flagship tool. It should feel like a player setup assistant, not a static list of values.

### Entry Points

Provide two entry paths:

1. `Presets rapidos`
2. `Encontrar mi sensibilidad`

### Guided Wizard

The guided assistant should use a short multi-screen flow with visible progress. The first version should target six to eight decisions:

1. Device class and performance expectation
2. Screen size or phone category
3. Control style: two fingers, three fingers, four or more
4. HUD/control preference
5. Main play style or role
6. Preferred combat range
7. Current aiming problem
8. Optional experience level

Examples of aiming problems:

- Crosshair does not rise to head level
- Aim overshoots the head
- Drag feels unstable
- Tracking breaks at close range
- Scope control feels too slow or too fast

### Output

The free result should include:

- Recommended preset label
- Base values for major sensitivity settings
- One short explanation
- One quick testing instruction

Advanced unlockable output may include:

- Fine-tuning variants for close, balanced, and long-range play
- HUD advice based on control style
- Adjustment guidance when the recommendation fails
- A three-match calibration checklist
- Saved profile and comparison against prior results
- Premium preset packs by player style or device family

### Monetization

Use the approved mixed model:

- First useful result is free
- Advanced variants unlock with points or rewarded ad
- Optional saved profile extras can use unlocks later
- Ads should appear at natural decision boundaries, not between every wizard step

### Trust and Safety of Recommendations

The wizard should explain that sensitivity is a starting configuration to test, not a guaranteed perfect setting. It should encourage calibration after a few matches or training sessions.

## Competitive Content Strategy

### Organize by Player Level

Every major guide should declare one or more levels:

- `Principiante`
- `Intermedio`
- `Competitivo`

### Organize by Improvement Goal

Use goals instead of a miscellaneous content feed:

- Aim and sensitivity
- HUD and controls
- Loadouts and weapon decisions
- Map knowledge and rotations
- Roles, characters, pets, and squad synergy
- Ranked decision-making
- Practice routines

### Recommended Content Modules

#### 1. Fundamentals

- HUD basics
- Sensitivity calibration
- Loot priorities
- Survival vs fight selection
- Peeking, cover, movement, and gloo wall basics
- Common beginner mistakes

#### 2. Weapons and Loadouts

- Weapon comparison by range and role
- Recommended pairings
- Attachment and use-case notes
- Close-range, balanced, and long-range builds
- Patch-sensitive meta labels with a reviewed date

#### 3. Maps and Rotations

- Drop styles: safe, contested, aggressive
- Loot priority zones
- Rotation advice by phase
- High-risk choke points
- Vehicle decisions when relevant

#### 4. Roles and Compositions

- Entry/fragger, support, anchor, scout or equivalent roles
- Character and pet synergy explanations
- Squad composition examples
- Solo vs squad adaptation

#### 5. Training

- Five-minute warm-up
- Ten-minute aim routine
- Close-range drill
- Drag-headshot practice cues
- Match review checklist
- Weekly improvement goals

#### 6. Meta and Updates

- Current guide refresh notes
- Weapon or character balance change summaries
- "What changed for players" explanations

## Content Quality Rules

Each serious guide should include:

- Player level
- Goal
- Mode or context
- Why it matters
- Actionable steps
- Common mistakes
- A last-reviewed date when patch-sensitive

Patch-sensitive content must be easy to update. Static hard-coded data can start the redesign, but the content model should be structured enough to migrate to remote or local data files later.

## Rewards and Monetization UX

### Keep

- Points
- Rewarded ads
- Locked advanced content
- Daily rewards
- Ranking/reward loops
- Banner placements where required

### Redesign

- Use less aggressive lock overlays on the home screen
- Show unlock value before the cost
- Keep ad calls to action honest and explicit
- Place monetization around meaningful advanced outputs
- Make banner containers predictable so they do not visually collide with navigation or reading content

## Suggested Screen Set

### Phase-One Screens

- Redesigned home
- Sensi Lab entry
- Sensi wizard
- Sensi result
- Presets list/detail
- Guides hub
- Training hub
- Rewards hub shell

### Next Screens to Refresh

- Weapons menu and detail
- Maps menu and detail
- Characters and role guidance
- Tips rewritten into learning guides
- Rewards/ranking presentation
- Extras area for lower-priority legacy content

## Technical Shape

### Recommended Boundaries

- `ui/theme`: tokens and typography
- `ui/components`: shared design-system components
- `ui/home`: coach hub modules
- `ui/sensitivity`: Sensi Lab screens, models, wizard state, recommendation output
- `ui/guides`: guide hub and guide cards
- `data/content`: structured local content models and repositories

The current code keeps several large content lists directly inside screen files. The redesign should gradually move high-value structured content out of composables so screens render models rather than own the guide database.

### Navigation

Keep Compose navigation but reorganize destinations around product areas. Existing routes may remain during migration, with redirects or re-entry points added from new hubs.

## Testing and Verification

### UX Verification

- Screenshot review of home, wizard, result, guide hub, and rewards placements
- Phone-size checks for small, medium, and tall devices
- Light and dark readability decision if both themes are supported
- Ad banner overlap checks
- Locked/unlocked state checks

### Functional Verification

- Wizard state survives normal navigation during the flow
- Recommendation calculation produces a result for supported answer combinations
- Points/unlock flows remain intact
- Rewarded ad unlock routes still work
- Existing destinations remain reachable while migration is incomplete

## Rollout Recommendation

Implement in phases:

1. Design system foundations and navigation shell
2. Home Coach Hub redesign
3. Sensi Lab flagship flow
4. Guides/training content hub and content model cleanup
5. Refresh high-value legacy screens
6. Move low-value legacy content into Extras and polish monetization surfaces

## Success Criteria

The redesign succeeds when:

- A first-time user can tell within seconds that the app helps improve Free Fire play
- Sensitivity guidance is easy to find and produces a useful first result
- The home screen no longer reads like a loud locked-content catalog
- Players at three levels can find relevant content paths
- Monetization remains present but supports the experience instead of defining its credibility
