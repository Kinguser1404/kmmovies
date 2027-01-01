package com.kmmovies

import android.content.Context
import com.lagradost.cloudstream3.plugins.CloudstreamPlugin
import com.lagradost.cloudstream3.plugins.Plugin

@CloudstreamPlugin
class KMMoviesPlugin : Plugin() {
    override fun load(context: Context) {
        registerMainAPI(KmMoviesProvider())
    }
}
