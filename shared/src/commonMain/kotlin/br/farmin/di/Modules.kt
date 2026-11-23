package br.farmin.di

import br.farmin.ui.screens.login.LoginViewModel
import com.russhwolf.settings.Settings
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {

    // HttpClient config
    single {
        HttpClient {
            install(ContentNegotiation) {
                json(Json {
                    ignoreUnknownKeys = true
                    prettyPrint = true
                    isLenient = true
                    encodeDefaults = false
                })
            }
            install(Logging) {
                logger = object : Logger {
                    override fun log(message: String) {
                        println("HTTP_STOCKIN: $message")
                    }
                }
                level = LogLevel.ALL
            }
        }
    }

    // Remote APIs
//    single<StockApi> { StockApiImpl(get()) }
//    single<BaseApi> { BaseApiImpl(get(), get()) }
//
//    // Settings
    single<Settings> { Settings() }

//    // File Sharing
//    single<FileSharer> { provideFileSharer() }
//
//    // Location (KMP expect/actual)
//    single<LocationDataSource> { provideLocationDataSource() }
//    single { LocationRepository(get()) }

    // ViewModels
    viewModel { LoginViewModel( get()) }
//    viewModel { AddDividendViewModel(get(), get() ) }
//    viewModel { HomeViewModel(get() ) }
//    viewModel { ViewDividendsViewModel(get() ) }
//    viewModel { AccumulatedViewModel(get()) }
//
//    viewModel { (ticker: String) -> StockDetailsViewModel(get(), ticker) }
//    viewModel { WalletViewModel(get()) }
//    viewModel { AddItemViewModel(get(), get()) }
//    viewModel { NewAccountViewModel(get()) }
//    viewModel { ForgotPassViewModel(get()) }
//    viewModel { AboutViewModel(get(), get()) }
//
//    //Premium Resources - Personal Wallet
//    viewModel { ExpensesViewModel(get(), get()) }
//    viewModel { AddExpenseViewModel(get(), get()) }
//    viewModel { ResumeExpenseViewModel(get()) }
}
