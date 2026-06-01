package com.example.model

/**
 * Data classification structures matching high-fidelity UI design.
 */
data class GameCategory(
    val id: String,
    val name: String
)

data class TrendingMix(
    val title: String,
    val subtitle: String,
    val imageUrl: String
)

data class GameRelease(
    val title: String,
    val genres: String,
    val imageUrl: String
)

data class Streamer(
    val username: String,
    val avatarUrl: String,
    val tags: List<String>
)

data class LiveStream(
    val title: String,
    val description: String,
    val streamer: Streamer,
    val viewers: String,
    val imageUrl: String,
    val isLive: Boolean = true
)

data class MidnightSession(
    val title: String,
    val host: String,
    val viewersCount: String,
    val duration: String,
    val imageUrl: String
)

data class ActivityCard(
    val title: String,
    val duration: String,
    val imageUrl: String,
    val liked: Boolean = false
)

data class SupportFeature(
    val title: String,
    val description: String,
    val iconName: String
)

data class DonationTier(
    val tierId: String,
    val name: String,
    val price: String,
    val perks: List<String>,
    val isPopular: Boolean = false
)
