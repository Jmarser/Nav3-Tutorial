package com.jmarser.nav3tutorial.screen



import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    navigateToHome: (String) -> Unit
) {
    Scaffold { paddingValues ->
        LazyColumn (
            modifier = modifier.padding(paddingValues)
                .fillMaxSize()
        ){
            items(40){
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .clickable{
                            navigateToHome(it.toString())
                        },
                    contentAlignment = Alignment.CenterStart
                ) {
                    Text(text = "Item $it")
                }
            }
        }
    }
}


