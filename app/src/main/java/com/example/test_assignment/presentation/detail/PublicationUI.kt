package com.example.test_assignment.presentation.detail

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.runtime.getValue
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.test_assignment.presentation.components.ErrorShow
import com.example.test_assignment.presentation.components.LoadingShow
import com.example.test_assignment.domain.model.Publication
import com.example.test_assignment.R
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PublicationUI(
    id: Long,
    onBack: () -> Unit,
    viewModel: ViewModelPublication = koinViewModel(
        parameters = { parametersOf(id) }
    )
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    Column(modifier = Modifier.systemBarsPadding()) {
        TopAppBar(
            title = {
                Text(stringResource(R.string.Publications))
            },
            navigationIcon = {
                IconButton(onClick = {
                    onBack()
                }) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back"
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                titleContentColor = colorResource(R.color.toolbartext),
                containerColor = colorResource(R.color.toolbar)

            )
        )
        when (val currentState = state) {

            is ViewModelPublication.State.Loading -> {
                LoadingShow()
            }

            is ViewModelPublication.State.Success -> {
                Publication(currentState.publication)
            }

            is ViewModelPublication.State.Error -> {
                ErrorShow(
                    ErrorText = stringResource(currentState.reason)
                )
            }

        }
    }


}


@Composable
fun Publication(publication: Publication) {


    Column(modifier = Modifier
        .systemBarsPadding()
        .verticalScroll(rememberScrollState())) {
        Text(
            text = publication.title,
            fontSize = 30.sp,
            modifier = Modifier.padding(10.dp),
            fontWeight = FontWeight.Bold
        )
        HorizontalDivider(
            modifier = Modifier.padding(horizontal = 10.dp),
            thickness = 2.dp,

            )
        Text(text = publication.body, fontSize = 20.sp, modifier = Modifier.padding(10.dp))
    }


}


