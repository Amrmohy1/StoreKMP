package com.amrmohy.lamasatstore.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import lamasatstore.shared.generated.resources.Res
import lamasatstore.shared.generated.resources.compose_multiplatform
import org.jetbrains.compose.resources.painterResource

@Composable
fun CategoryCard(){
    Column (
        horizontalAlignment = Alignment.CenterHorizontally

    ){
        Image(
            painter = painterResource(Res.drawable.compose_multiplatform),
            contentDescription = null,
            modifier = Modifier.size(150.dp)
                .clip(RoundedCornerShape(50))
        )
        Text(
            text = "Make-UP",
            fontSize = 24.sp,

        )
    }

}


@Preview(showSystemUi = true, showBackground = true)
@Composable
fun CategoryCardPreview(){
    CategoryCard()
}