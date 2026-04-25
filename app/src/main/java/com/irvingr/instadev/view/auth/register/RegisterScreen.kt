package com.irvingr.instadev.view.auth.register


import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.irvingr.instadev.R
import com.irvingr.instadev.ui.theme.shapes
import com.irvingr.instadev.view.core.components.AppBodyText
import com.irvingr.instadev.view.core.components.AppHeadlineText
import com.irvingr.instadev.view.core.components.AppLabelLargeText
import com.irvingr.instadev.view.core.components.AppLabelText

@Composable
fun RegisterScreen(registerViewModel: RegisterViewModel = viewModel()) {
    val uiState by registerViewModel.uiState.collectAsStateWithLifecycle()

    val title: String
    val subtitle: String
    val body:String
    val label: String
    val changeMode: String
    when(uiState.isPhoneMode){
        true -> {
            title = stringResource(R.string.register_screen_title_text_phone)
            subtitle = stringResource(R.string.register_screen_subtitle_text_phone)
            body = stringResource(R.string.register_screen_body_text_phone)
            label = stringResource(R.string.register_screen_textfield_register_phone)
            changeMode = stringResource(R.string.register_screen_title_text_email)
        }
        false -> {
            title = stringResource(R.string.register_screen_title_text_email)
            subtitle = stringResource(R.string.register_screen_subtitle_text_email)
            body = stringResource(R.string.register_screen_body_text_email)
            label = stringResource(R.string.register_screen_textfield_register_email)
            changeMode = stringResource(R.string.register_screen_title_text_phone)
        }
    }

    Scaffold { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
                .padding(paddingValues)
                .background(MaterialTheme.colorScheme.background)
        ) {
            IconButton(
                modifier = Modifier.offset(x = (-12).dp),
                onClick = {}, colors = IconButtonDefaults.iconButtonColors(
                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                )
            ) {
                Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Home")
            }
            AnimatedContent(title) { animatedTitle ->
                AppHeadlineText(text = animatedTitle)
            }
            Spacer(modifier = Modifier.height(12.dp))
            AppBodyText(text = subtitle)
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                shape = shapes.medium,
                value = uiState.phoneNumber,
                onValueChange = { registerViewModel.onPhoneNumberChanged(phone = it) },
                label = { AppLabelLargeText(text = label) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone))
            Spacer(modifier = Modifier.height(8.dp))
            AppLabelText(text = body, color = MaterialTheme.colorScheme.onBackground)
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = {}, modifier = Modifier.fillMaxWidth(), enabled = uiState.isNextEnabled) {
                AppLabelLargeText(modifier = Modifier.padding(vertical = 2.dp), text = "Siguiente")
            }
            Spacer(modifier = Modifier.height(6.dp))
            OutlinedButton(onClick = {registerViewModel.onChangeMode()}, modifier = Modifier.fillMaxWidth()) {
                AppLabelLargeText(modifier = Modifier.padding(vertical = 2.dp), text = changeMode)
            }
            Spacer(modifier = Modifier.weight(1f))
            TextButton(onClick = {}, modifier = Modifier.fillMaxWidth()) {
                AppLabelLargeText(text = "Buscar mi cuenta")
            }
        }
    }
}