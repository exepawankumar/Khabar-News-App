package com.example.khabarapp.presentation.onboarding.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.khabarapp.R
import com.example.khabarapp.presentation.Dimens.MediumPadding1
import com.example.khabarapp.presentation.Dimens.MediumPadding2
import com.example.khabarapp.presentation.onboarding.Page
import com.example.khabarapp.presentation.onboarding.pages
import com.example.khabarapp.ui.theme.KhabarAppTheme

@Composable
fun OnBoardingPage(
    page: Page
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Image(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.75f),
            painter = painterResource(id = page.image),
            contentDescription = null,
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(MediumPadding1))

        Text(
            text = page.title,
            modifier = Modifier.padding(horizontal = MediumPadding2),
            style = MaterialTheme.typography.displaySmall.copy(fontWeight = FontWeight.Bold),
            color = colorResource(id = R.color.display_small)
        )

        Text(
            text = page.description ,
            modifier = Modifier.padding(horizontal = MediumPadding2),
            style = MaterialTheme.typography.titleSmall,
            color = colorResource(id = R.color.display_small)
        )

    }
}

//@Preview(showBackground = true)
//@Preview(uiMode = UI_MODE_NIGHT_YES, showBackground = true)
//@Composable
//fun OnBoardingPagePreview() {
//    KhabarAppTheme {
//        OnBoardingPage(
//            page = pages[0]
//        )
//    }
//}