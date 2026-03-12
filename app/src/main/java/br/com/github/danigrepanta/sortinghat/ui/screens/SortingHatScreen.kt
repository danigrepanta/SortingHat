package br.com.github.danigrepanta.sortinghat.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import br.com.github.danigrepanta.R
import br.com.github.danigrepanta.sortinghat.models.House
import br.com.github.danigrepanta.sortinghat.ui.components.HogwartsHeader
import br.com.github.danigrepanta.sortinghat.ui.components.HouseArea
import br.com.github.danigrepanta.sortinghat.ui.components.SortingButton
import br.com.github.danigrepanta.sortinghat.ui.components.SortingState
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun SortingHatScreen() {

    val houses = listOf(
        House("Grifinória", R.drawable.gryffindor_1,
            Color.Red),
        House("Sonserina", R.drawable.slytherin_1,
            Color.Green),
        House("Corvinal", R.drawable.ravenclaw_1,
            Color.Blue),
        House("Lufa-Lufa", R.drawable.hufflepuff_1,
            Color.Yellow)
    )

    var selectedHouse by remember {
        mutableStateOf<House?>(null) }
    var state by remember {
        mutableStateOf<SortingState>(
            SortingState
            .IDLE) }

    val scope = rememberCoroutineScope()

    suspend fun sortHouse() {
        if (state != SortingState. IDLE) return
        state = SortingState. SORTING
        selectedHouse = null
        delay(3000)
        selectedHouse = houses. random()
        state = SortingState. RESULT
        delay(3000)
        selectedHouse = null
        state = SortingState. IDLE
    }

    Scaffold (

        containerColor = Color(0XFF0C0C1E)

    ) { innerPadding ->

        Column (modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)){
            HogwartsHeader()
            Box(modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
            ) {
                HouseArea(
                    house = selectedHouse,
                    state = state
                )
            }
            SortingButton(state = state) {
                scope.launch {
                    sortHouse()
                }
            }

        }
    }

}

@Preview
@Composable
private fun SortingHatScreenPreview() {
    SortingHatScreen(

    )

}