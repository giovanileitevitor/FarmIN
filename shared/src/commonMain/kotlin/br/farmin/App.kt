package br.farmin

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import br.farmin.di.appModule
import br.farmin.ui.navigation.NavGraph
import org.koin.dsl.KoinAppDeclaration

@Composable
@Preview
fun App() {
    MaterialTheme {
        val navController = rememberNavController()
        NavGraph(navController = navController)
    }
}

fun initKoin(config: KoinAppDeclaration? = null) {
    if (org.koin.mp.KoinPlatformTools.defaultContext().getOrNull() == null) {
        org.koin.core.context.startKoin {
            config?.invoke(this)
            modules(appModule)
        }
    }
}