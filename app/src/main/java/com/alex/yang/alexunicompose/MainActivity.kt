package com.alex.yang.alexunicompose

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.browser.customtabs.CustomTabsIntent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.paging.compose.collectAsLazyPagingItems
import com.alex.yang.alexunicompose.feature.home.presentation.HomeScreen
import com.alex.yang.alexunicompose.feature.home.presentation.HomeViewModel
import com.alex.yang.alexunicompose.ui.theme.AlexUniComposeTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AlexUniComposeTheme {
                val viewModel = hiltViewModel<HomeViewModel>()
                val newsPagingFlow = viewModel.newsPagingFlow.collectAsLazyPagingItems()

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    HomeScreen(
                        modifier = Modifier.padding(innerPadding),
                        newsPagingFlow = newsPagingFlow,
                        onItemClick = {
                            openNewsInCustomTab(it)
                        }
                    )
                }
            }
        }
    }

    private fun openNewsInCustomTab(url: String) {
        val customTabsIntent = CustomTabsIntent.Builder()
            .setShowTitle(true)
            .setStartAnimations(
                this,
                R.anim.slide_in_up,
                R.anim.stay
            )
            .setExitAnimations(
                this,
                R.anim.stay,
                R.anim.slide_out_down
            )
            .build()

        customTabsIntent.launchUrl(this, Uri.parse(SHARED_BASE_URL + url))
    }

    companion object {
        const val SHARED_BASE_URL = "https://www.chinatimes.com/hottopic"
    }
}