package com.riverside.clinic.sdui.di

import android.content.Context
import com.riverside.clinic.sdui.transport.MockScreenService
import com.riverside.clinic.sdui.transport.ScreenAssetReader
import com.riverside.clinic.sdui.transport.ScreenService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Singleton

/**
 * Binds [ScreenService] → [MockScreenService] by default (CONTEXT.md's tech decision). The
 * Android-backed [ScreenAssetReader] lives here — not in `:sdui-transport` — so that module stays
 * pure Kotlin/JVM. Swapping to `KtorScreenService` once a real server exists is a one-line change
 * to [provideScreenService], nothing else in the app.
 */
@Module
@InstallIn(SingletonComponent::class)
object TransportModule {

    @Provides
    @Singleton
    fun provideScreenAssetReader(@ApplicationContext context: Context): ScreenAssetReader =
        ScreenAssetReader { path ->
            withContext(Dispatchers.IO) {
                context.assets.open(path).bufferedReader().use { it.readText() }
            }
        }

    @Provides
    @Singleton
    fun provideScreenService(assetReader: ScreenAssetReader): ScreenService =
        MockScreenService(assetReader)
}
