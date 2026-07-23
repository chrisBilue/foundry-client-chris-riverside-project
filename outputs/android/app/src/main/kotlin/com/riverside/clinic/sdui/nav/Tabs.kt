package com.riverside.clinic.sdui.nav

import androidx.annotation.DrawableRes
import com.riverside.clinic.sdui.R

data class TabSpec(
    val route: String,
    val label: String,
    @DrawableRes val icon: Int,
)

/** Real tab order, per `requirements.md` and `Requirements/Shell/visual-spec.md`. */
val TABS: List<TabSpec> = listOf(
    TabSpec("appointments", "Appointments", R.drawable.ic_tab_appointments),
    TabSpec("book", "Book", R.drawable.ic_tab_book),
    TabSpec("messages", "Messages", R.drawable.ic_tab_messages),
    TabSpec("profile", "Profile", R.drawable.ic_tab_profile),
)
