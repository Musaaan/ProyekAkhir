package com.musaan0129.peakfit.ui.features.map

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import ovh.plrapps.mapcompose.api.scrollTo
import ovh.plrapps.mapcompose.ui.MapUI

@Composable
fun MapScreen(
    modifier: Modifier
){
    val viewModel: MainViewModel = viewModel()
    val mapState = viewModel.mapState

    LaunchedEffect(Unit) {
        val pos = Coordinate(-6.9373377, 107.631543)
        mapState.scrollTo(pos.xScale, pos.yScale)
    }

    MapUI(
        modifier = modifier,
        state = mapState
    )
}