package com.example.stonegame

import org.koin.core.module.dsl.viewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val appModule = module {
    viewModelOf(::MyViewModel)
//    viewModel { LoginViewModel(get()) }
}