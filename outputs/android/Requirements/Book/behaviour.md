# Book — behaviour spec (stub)

Route `book`, loaded the same generic way as every other tab
(`SduiScreenViewModel` → `ScreenService.screen("book")`). No interactive elements beyond the
shell's own bottom nav. This is the destination `navigate{route:"book"}` (fired from the
Appointments header "+" and its empty-state/"Book again" buttons) points to.
