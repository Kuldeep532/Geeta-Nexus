package com.nexuswavetech.geetanexus.di

import com.nexuswavetech.geetanexus.data.LocalBookmarkRepository
import com.nexuswavetech.geetanexus.domain.repository.BookmarkRepository
import com.nexuswavetech.geetanexus.domain.repository.AiRepository
import com.nexuswavetech.geetanexus.ui.viewmodel.*
import org.koin.android.ext.koin.androidApplication
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val androidModule = module {
    single<BookmarkRepository> { LocalBookmarkRepository(androidContext()) }

    viewModel { HomeViewModel(get()) }
    viewModel { GitaViewModel(get(), get()) }
    viewModel { AiChatViewModel(get<AiRepository>()) }
    viewModel { AudioViewModel(androidApplication(), get<AiRepository>()) }
    viewModel { QuizViewModel(get()) }
    viewModel { NotesViewModel(get()) }
    viewModel { ReadingPlanViewModel(get()) }
}
