package com.mpg.appkotest.sudoku.solver

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow


class SudokuViewModel : ViewModel() {

    private val _board = MutableStateFlow(List(9) { List(9) { null as Int? } })
    val board: StateFlow<List<List<Int?>>> = _board

    fun updateCell(row: Int, col: Int, value: Int?) {
        _board.value = _board.value.mapIndexed { r, rowList ->
            rowList.mapIndexed { c, cell ->
                if (r == row && c == col) value else cell
            }
        }
    }

    fun clearBoard() {
        _board.value = List(9) { List(9) { null } }
    }

    fun validateBoard(): Boolean {
        return SudokuSolver.isValidBoard(_board.value)
    }

    fun solveBoard() {
        val solved = SudokuSolver.solve(_board.value)
        if (solved != null) _board.value = solved
    }
}
