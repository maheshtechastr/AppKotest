package com.mpg.appkotest.sudoku

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp


@Composable
fun SudokuCell(
    value: Int?,
    onValueChange: (Int?) -> Unit,
    isHighlighted: Boolean
) {
    val borderColor = if (isHighlighted) Color.Blue else Color.Gray

    TextField(
        value = value?.toString() ?: "",
        onValueChange = {
            val digit = it.toIntOrNull()
            if (digit in 1..9 || it.isEmpty()) {
                onValueChange(digit)
            }
        },
        modifier = Modifier
            .size(40.dp)
            .border(1.dp, borderColor)
            .padding(2.dp),
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        textStyle = LocalTextStyle.current.copy(textAlign = TextAlign.Center)
    )
}

@Composable
fun ActionButtons(
    onSolve: () -> Unit,
    onClear: () -> Unit,
    onValidate: () -> Unit
) {
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        Button(onClick = onSolve) { Text("Solve") }
        Button(onClick = onClear) { Text("Clear") }
        Button(onClick = onValidate) { Text("Validate") }
    }
}
