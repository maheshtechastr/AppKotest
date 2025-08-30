package com.mpg.appkotest.sudoku

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable

@Composable
fun SudokuGrid(
    grid: List<List<Int?>>,
    onCellChange: (row: Int, col: Int, value: Int?) -> Unit
) {
    Column {
        for (row in 0 until 9) {
            Row {
                for (col in 0 until 9) {
                    SudokuCell(
                        value = grid[row][col],
                        onValueChange = { newValue ->
                            onCellChange(row, col, newValue)
                        },
                        isHighlighted = (row % 3 == 0 && col % 3 == 0)
                    )
                }
            }
        }
    }
}
