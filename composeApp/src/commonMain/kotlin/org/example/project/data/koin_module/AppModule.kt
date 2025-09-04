package org.example.project.data.koin_module

import org.example.project.data.service.ApiService
import org.example.project.ui.view_model.ArticlesViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.KoinAppDeclaration
import org.koin.dsl.module

val koinConfig : KoinAppDeclaration = {
    modules(appModule)
}
private val appModule = module {
    single<ApiService> { ApiService() }

    viewModel { ArticlesViewModel(ApiService()) }
}