package com.spirovski.kentapp.data

import com.russhwolf.settings.Settings

class TokenStorage(private val settings: Settings = Settings()) {

    private companion object {
        const val KEY_ACCESS = "access_token"
        const val KEY_REFRESH = "refresh_token"
        const val KEY_ROLE = "role"
    }

    val accessToken: String? get() = settings.getStringOrNull(KEY_ACCESS)
    val refreshToken: String? get() = settings.getStringOrNull(KEY_REFRESH)
    val role: String? get() = settings.getStringOrNull(KEY_ROLE)
    val isLoggedIn: Boolean get() = refreshToken != null

    fun save(auth: AuthResponse) {
        settings.putString(KEY_ACCESS, auth.access)
        settings.putString(KEY_REFRESH, auth.refresh)
        settings.putString(KEY_ROLE, auth.user.role)
    }

    fun updateAccessToken(access: String) = settings.putString(KEY_ACCESS, access)

    fun clear() {
        settings.remove(KEY_ACCESS)
        settings.remove(KEY_REFRESH)
        settings.remove(KEY_ROLE)
    }

}
