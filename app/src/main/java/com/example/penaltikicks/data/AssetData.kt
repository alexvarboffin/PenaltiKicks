package com.example.penaltikicks.data

import kotlinx.serialization.Serializable

@Serializable
data class AssetMap(
    val images: Map<String, AssetInfo>,
    val animations: Map<String, AnimationInfo>,
    val sounds: Map<String, AssetInfo>,
    val fonts: Map<String, AssetInfo>
)

@Serializable
data class AssetInfo(
    val source: String,
    val dest: String,
    val type: String
)

@Serializable
data class AnimationInfo(
    val source_dir: String,
    val dest_prefix: String,
    val dest_dir: String,
    val type: String
)
