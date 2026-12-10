package com.amrmohy.lamasatstore.ui

import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import lamasatstore.shared.generated.resources.Res
import lamasatstore.shared.generated.resources.compose_multiplatform
import org.jetbrains.compose.resources.painterResource


@Composable
fun HomeScreen (){
    Image(
        painter = painterResource(Res.drawable.compose_multiplatform),
        contentDescription = null

    )
}
@Preview(showSystemUi = true, showBackground = true)
@Composable
fun HomeScreenPreview(){
    HomeScreen()
}