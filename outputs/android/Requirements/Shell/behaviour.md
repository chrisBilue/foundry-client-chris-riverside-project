# App shell — behaviour spec (self-authored)

## Navigation
`NavHost` with 4 top-level destinations, one per tab route (`appointments`, `book`,
`messages`, `profile`). Selecting a `NavigationBarItem` navigates to its route with
`launchSingleTop = true` and `restoreState = true`; the initial destination is `appointments`.
Each destination is a single composable: load the route's fixture via
`SduiScreenViewModel(route)` → `ScreenService.screen(route)` → render via the engine's
`SduiScreen(screen, dispatch)`. No per-tab custom code.

## `navigate` action handling
An in-fixture `navigate{route}` action (e.g. Appointments' header "+" button, or "Book an
appointment") re-points the bottom-nav selection to that route — it does NOT push a new
back-stack entry on top of the current tab; it behaves exactly like tapping the corresponding
`NavigationBarItem`.

## Stub tabs
`book`, `messages`, `profile` each load their own tiny fixture (an `emptyState` only, see
`Shell/visual-spec.md`) through the same generic loader — proving the shell is real and every
tab is reachable, without any placeholder being hand-coded per tab.
