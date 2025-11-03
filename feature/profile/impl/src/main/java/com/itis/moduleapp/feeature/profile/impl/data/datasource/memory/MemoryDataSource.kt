package com.itis.moduleapp.feeature.profile.impl.data.datasource.memory

import com.itis.moduleapp.feeature.profile.api.model.Profile

typealias KEY_PROFILE = String

internal class MemoryDataSource {

    private val cacheMap = mutableMapOf<KEY_PROFILE, Profile>()

    fun save(profile: Profile) {
        cacheMap[profile.id] = profile
    }

    fun clear() {
        cacheMap.clear()
    }
}