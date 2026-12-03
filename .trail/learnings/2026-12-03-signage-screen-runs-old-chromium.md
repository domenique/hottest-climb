---
title: Signage screen runs an old Chromium, so Tailwind's CSS is lowered after build
author: Doménique
date: 2026-12-03
branch: main
id: l-5c1a9e7b
scope: repo
status: active
src: agent
touches:
  - frontend/postcss.config.js
  - frontend/vite.config.ts
  - frontend/src/views/ScreenView.vue
---

## Decided
/scherm is shown on a Yodeck signage player with an old built-in Chromium. Tailwind v4 needs Chrome 111+.
The player showed unstyled text: older Chromium drops every `@layer` block, and all Tailwind utilities live in one.
We stay on Tailwind v4 and run postcss-preset-env after it, targeting `chrome >= 80`. That removes `@layer`
(it raises specificity with `:not(#\#)` instead), rewrites `@media (width >= …)` as `min-width`, and turns oklch into hex.
color-mix and @property still ship as they are; Tailwind 4.1+ puts hex/@supports fallbacks next to them.

## Tried and ruled out
Downgrading to Tailwind v3.4 was rejected: too much churn for one screen.

## Watch out
- Avoid `dvh`/`svh` units and other post-2022 CSS on the screen view. They aren't lowered, and on the player the property just disappears (that's why `h-dvh` became `h-screen`).
- The Tailwind Vite plugin was replaced by @tailwindcss/postcss so that preset-env runs after Tailwind in a set order.
- `/scherm?ua` shows the player's user agent. Use it to check the real Chromium version.

In the code: frontend/postcss.config.js, frontend/vite.config.ts (build.cssTarget chrome80).
