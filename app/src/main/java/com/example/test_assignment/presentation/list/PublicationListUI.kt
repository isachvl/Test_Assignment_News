package com.example.test_assignment.presentation.list

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.test_assignment.presentation.components.EmptyShow
import com.example.test_assignment.presentation.components.ErrorShow
import com.example.test_assignment.presentation.components.LoadingShow
import com.example.test_assignment.domain.model.Publication
import org.koin.compose.viewmodel.koinViewModel


@Composable
fun PublicationListUI(
    viewModel: ViewModelUiList = koinViewModel(),
    onPublicationClick: (Long) -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    when (val currentState = state) {

        is ViewModelUiList.State.Loading -> {
            LoadingShow()
        }

        is ViewModelUiList.State.Empty -> {
            EmptyShow()
        }

        is ViewModelUiList.State.Success -> {
            ShowList(currentState.publicationList, onPublicationClick)
        }

        is ViewModelUiList.State.Error -> {
            ErrorShow(
                ErrorText = stringResource(currentState.reason)
            )
        }

    }


}


@Composable
fun ShowList(PublicationsList: List<Publication>, onPublicationClick: (Long) -> Unit) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
    ) {
        itemsIndexed(PublicationsList)
        { index, public ->
            Card(
                modifier = Modifier

                    .padding(5.dp)
                    .heightIn(min = 100.dp)
                    .border(width = 2.dp, color = Color.Black)
                    .fillMaxWidth(), onClick = {
                    onPublicationClick(public.id)
                }
            ) {

                Column() {
                    Text(
                        text = public.title,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .align(Alignment.Start)
                            .padding(8.dp)
                    )
                    Text(
                        text = public.body,
                        fontSize = 15.sp,


                        modifier = Modifier
                            .align(Alignment.Start)
                            .padding(8.dp),
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}








