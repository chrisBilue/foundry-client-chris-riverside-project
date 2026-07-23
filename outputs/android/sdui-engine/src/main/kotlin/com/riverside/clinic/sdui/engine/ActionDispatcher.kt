package com.riverside.clinic.sdui.engine

import com.riverside.clinic.sdui.schema.Action

/**
 * Behaviour is DATA (§7): a renderer never runs its own logic for a tap — it calls this with the
 * typed [Action] it was given, and the concrete implementation (wired in `:app`, the one place
 * that knows about NavController / SnackbarHostState / etc.) is the "pre-registered named handler".
 */
fun interface ActionDispatcher {
    fun dispatch(action: Action)
}
