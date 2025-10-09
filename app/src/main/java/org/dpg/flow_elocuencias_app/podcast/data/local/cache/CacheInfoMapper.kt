package org.dpg.flow_elocuencias_app.podcast.data.local.cache

fun CacheInfo.toEntity(): CacheInfoEntity {
    return CacheInfoEntity(
        tableKey = this.tableKey,
        lastUpdated = this.lastUpdated
    )
}

fun CacheInfoEntity.toDomain(): CacheInfo {
    return CacheInfo(
        tableKey = this.tableKey,
        lastUpdated = this.lastUpdated
    )
}
