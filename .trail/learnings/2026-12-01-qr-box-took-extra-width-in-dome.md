---
title: QR box took extra width in screen banner
author: Doménique
date: 2026-12-01
branch: main
cost: { minutes: 1, tokens: 962 }
id: l-1d2e123d
scope: repo
status: active
src: agent
touches:
  - frontend/src/components/JoinQr.vue
  - frontend/src/views/ScreenView.vue
---

On the bar screen banner, the QR box was sized with aspect-square + a fixed height. Inside the flex row, Chrome took the box's width from the inline SVG's default intrinsic width (300px) instead of from the aspect ratio. JoinQr took up empty space to the right of the QR code and squeezed the other blocks so their text wrapped. Fix: give the box an explicit width and height (size-[...] shrink-0); don't use aspect-square for it. Also: the screen scales by --u = min(1vh, 0.5625vw), so a narrow window shows how a 16:9 TV looks. If the banner wraps there, it overflows on the TV too.
