package com.pjasoft.libraryapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pjasoft.libraryapp.ui.theme.LibraryAppTheme

@Composable
fun BooksScreen(innerPadding: PaddingValues){
    val colors = MaterialTheme.colorScheme
    Column(
        modifier = Modifier

            .fillMaxSize()
            .background(colors.background)
    ) {
        //Header
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
                .clip(RoundedCornerShape(bottomStart = 50.dp))
                .background(colors.primary)
                .padding(innerPadding)
                .padding(horizontal = 20.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
            )
            {
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = "Hola Juan",
                        color = colors.onPrimary
                    )
                    Text(
                        text = "Comencemos a leer",
                        color = colors.onPrimary
                    )
                }

                IconButton(
                    onClick = { },
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(colors.tertiary)
                ) {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "search",
                        tint = colors.onPrimary
                    )
                }
                IconButton(
                    onClick = { },
                    modifier = Modifier
                        .padding(start = 15.dp)
                        .clip(CircleShape)
                        .background(colors.tertiary)

                ) {
                    Icon(
                        imageVector = Icons.Default.ShoppingCart,
                        contentDescription = "search",
                        tint = colors.onPrimary
                    )
                }

            }
            Text(
                text = "Continuar Leyendo",
                modifier = Modifier.padding(top = 10.dp),
                color = colors.onPrimary
            )
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(vertical = 10.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(colors.onPrimary)
                    
            ) {
                Box(
                    modifier = Modifier
                        .padding(10.dp)
                        .fillMaxHeight()
                        .width(120.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color.Red)
                ) { }
                Column(
                    modifier = Modifier.fillMaxSize()
                ) {
                    Text(
                        text= "Libro 1"
                    )
                    Text(
                        text = "Autor",
                        modifier = Modifier.weight(1f)
                    )
                    Row(
                        modifier = Modifier.padding(bottom = 10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Menu,
                            contentDescription = "menu"
                        )
                        Text(
                            text = "Leer"
                        )
                    }
                }
            }
        }
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun HomeScreenPreview(){
    LibraryAppTheme {
        BooksScreen(
            innerPadding = PaddingValues(10.dp)
        )
    }
}