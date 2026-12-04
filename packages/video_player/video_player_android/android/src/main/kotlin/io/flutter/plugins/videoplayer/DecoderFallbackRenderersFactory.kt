// Estrelio fork of video_player_android 2.13.0: enables ExoPlayer decoder fallback.
package io.flutter.plugins.videoplayer

import android.content.Context
import androidx.annotation.OptIn
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.DefaultRenderersFactory

/**
 * Creates the renderers factory both players give to `ExoPlayer.Builder`.
 *
 * With decoder fallback enabled, ExoPlayer tries the next decoder that can play the format when a
 * decoder fails to initialize. It does not retry a decoder that starts and then fails.
 */
// TODO: Migrate to stable API, see https://github.com/flutter/flutter/issues/147039.
@OptIn(UnstableApi::class)
internal fun createDecoderFallbackRenderersFactory(context: Context): DefaultRenderersFactory =
    DefaultRenderersFactory(context).setEnableDecoderFallback(true)
