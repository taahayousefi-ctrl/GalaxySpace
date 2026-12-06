package com.taaha.galaxyspace.security

/**
 * Base security model for GalaxySpace.
 *
 * This is the first step toward the private space authentication layer.
 */
sealed class SecurityState {
    data object NoPinConfigured : SecurityState()
    data object Locked : SecurityState()
    data object Unlocked : SecurityState()
}
