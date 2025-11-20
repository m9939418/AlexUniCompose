package com.alex.yang.alexunicompose.core.component

import android.content.res.Configuration
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.alex.yang.alexunicompose.R
import com.alex.yang.alexunicompose.ui.theme.AlexUniComposeTheme

/**
 * Created by AlexYang on 2025/11/21.
 *
 * Go Top 按鈕
 */
@Composable
fun AppFAButton(
    modifier: Modifier = Modifier,
    visible: Boolean,
    onClick: () -> Unit
) {
    AnimatedVisibility(
        modifier = modifier.padding(end = 16.dp, bottom = 60.dp),
        visible = visible,
        enter = scaleIn(),
        exit = scaleOut()
    ) {
        FloatingActionButton(
            containerColor = MaterialTheme.colorScheme.surface,
            shape = CircleShape,
            onClick = onClick
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_scroll_top),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Preview(
    showBackground = true,
    showSystemUi = false,
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    name = "Light Mode"
)
@Preview(
    showBackground = true,
    showSystemUi = false,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    name = "Dark Mode"
)
@Composable
fun AppFAButtonPreview() {
    AlexUniComposeTheme {
        AppFAButton(
            visible = true,
            onClick = {}
        )
    }
}
