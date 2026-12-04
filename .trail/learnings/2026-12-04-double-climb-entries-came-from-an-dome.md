---
title: "Double climb entries came from an off-screen success message, so a confirmation panel replaces the form"
author: Doménique
date: 2026-12-04
branch: main
cost: { minutes: 4, tokens: 73483 }
id: l-efbec325
scope: repo
status: active
src: agent
touches:
  - frontend/src/views/LogView.vue
  - backend/src/main/kotlin/be/hottestclimb/domain/ClimbService.kt
  - frontend/src/api.ts
---

## Decided
Users reported double entries on the log form. They said the success message showed up below the submit button, outside the phone viewport, so they couldn't tell the entry had gone through and entered it again. The submit button was already disabled while the request ran, so fast double taps weren't the cause.
After a successful climb entry the form is now replaced by a confirmation panel (meters added, new total, € 5 reminder), and the page scrolls to the top. Only the "Nieuwe ingave" button brings the form back.

## Tried and ruled out
Server-side dedupe (an idempotency key per entry, or rejecting the same meters within ~60s) was offered for lost responses on flaky wifi. The owner declined it: users confirmed the off-screen message was the only cause.

## Watch out
Messages shown below the submit button aren't visible on a phone while the keyboard is open. Show feedback at the top, or replace the form.

In the code: frontend/src/views/LogView.vue (confirmed ref, logAnother, submit).
