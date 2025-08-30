package com.mpg.appkotest.sudoku

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.statusBars
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mpg.appkotest.sudoku.solver.SudokuViewModel

@Composable
fun SudokuScreen(
    sudokuState: List<List<Int?>>, // 9x9 grid
    onCellChange: (row: Int, col: Int, value: Int?) -> Unit,
    onSolve: () -> Unit,
    onClear: () -> Unit,
    onValidate: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        SudokuGrid(sudokuState, onCellChange)
        ActionButtons(onSolve, onClear, onValidate)
    }
}

@Composable
fun SudokuScreen(viewModel: SudokuViewModel = viewModel(), modifier: Modifier = Modifier) {
    val board by viewModel.board.collectAsState()
    val context = LocalContext.current
    Column(
        modifier = modifier
//            .padding(WindowInsets.statusBars.asPaddingValues()) // 👈 for status bar
//            .padding(WindowInsets.navigationBars.asPaddingValues()) // 👈 for bottom padding
//            .padding(WindowInsets.safeDrawing.asPaddingValues()) // 👈 for full safe area
            .padding(16.dp)
    ) {
        SudokuGrid(board) { row, col, value ->
            viewModel.updateCell(row, col, value)
        }
        Spacer(Modifier.height(16.dp))
        ActionButtons(
            onSolve = { viewModel.solveBoard() },
            onClear = { viewModel.clearBoard() },
            onValidate = {
                val valid = viewModel.validateBoard()
                Toast.makeText(context, if (valid) "Valid!" else "Invalid!", Toast.LENGTH_SHORT)
                    .show()
            }
        )
    }
}

