package com.example.movieexplorer.di

import getWatchlistDatabaseBuilder
import org.koin.core.module.Module
import org.koin.dsl.module

actual fun databaseModule(): Module = module {

    single {
        getWatchlistDatabaseBuilder(get())
    }
}