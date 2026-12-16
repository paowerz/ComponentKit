package com.example.componentkit.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.componentkit.ui.theme.AppTheme

@Composable
fun KitSearchBar(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String = "Search"
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        singleLine = true,
        shape = MaterialTheme.shapes.small,
        trailingIcon = {
        },
        modifier = modifier.fillMaxWidth()
    )
}

@ThemePreviews
@Composable
private fun KitSearchBarPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            KitSearchBar(value = "compose", onValueChange = {})
        }
    }
}