package org.example.project.components

import androidx.compose.runtime.Composable
import org.jetbrains.compose.resources.DrawableResource

@Composable
expect fun VideoEmbed(
    videoUrl: String,
    thumbnail: DrawableResource,
    title: String
)


