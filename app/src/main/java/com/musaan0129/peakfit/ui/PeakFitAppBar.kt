package com.musaan0129.peakfit.ui

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.musaan0129.peakfit.R
import com.musaan0129.peakfit.ui.gohike.GoHikeScreen
import com.musaan0129.peakfit.ui.theme.PeakFitTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PeakFitAppBar() {
    val navItemList = listOf(
        NavItem(
            deskripsi = stringResource(R.string.list_adventure),
            icon = painterResource(R.drawable.baseline_format_list_bulleted_24)
        ),
        NavItem(
            deskripsi = stringResource(R.string.go_hike),
            icon = painterResource(R.drawable.baseline_hiking_24)
        ),
        NavItem(
            deskripsi = stringResource(R.string.calories_burn),
            icon = painterResource(R.drawable.outline_steps_24)
        ),
    )

    PeakFitTheme {
        var selectedIndex by remember {
            mutableStateOf(0)
        }

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                TopAppBar(
                    title = {
                        Image(
                            painter = painterResource(R.drawable.logo_removebg_preview),
                            contentDescription = stringResource(R.string.app_name),
                            modifier = Modifier.size(65.dp),
                        )
                    },
                    colors = TopAppBarDefaults.mediumTopAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        titleContentColor = MaterialTheme.colorScheme.primary
                    ),
                    actions = {
                        IconButton(onClick = {}) {
                            Icon(
                                painter = painterResource(id = R.drawable.outline_account_circle_24),
                                contentDescription = "Profile",
                                tint = MaterialTheme.colorScheme.secondary
                            )
                        }
                        IconButton(onClick = {}) {
                            Icon(
                                imageVector = Icons.Filled.MoreVert,
                                contentDescription = "Lainnya",
                                tint = MaterialTheme.colorScheme.secondary
                            )
                        }
                    }
                )
            },
            bottomBar = {
                NavigationBar {
                    navItemList.forEachIndexed { index, navItem ->
                        NavigationBarItem(
                            selected = selectedIndex == index,
                            onClick = {
                                selectedIndex = index
                            },
                            icon = {
                                Icon(
                                    painter = navItem.icon,
                                    contentDescription = "Icon",
                                )
                            },
                            label = {
                                Text(text = navItem.deskripsi)
                            }
                        )
                    }
                }
            }
        ) { innerPadding ->
            when (selectedIndex) {
                0 -> {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "List Adventure Screen")
                    }
                }
                1 -> {
                    GoHikeScreen(modifier = Modifier.padding(innerPadding))
                }
                2 -> {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "Calories Burn Screen")
                    }
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Preview(uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
fun PeakFitAppBarPreview() {
    PeakFitAppBar()
}