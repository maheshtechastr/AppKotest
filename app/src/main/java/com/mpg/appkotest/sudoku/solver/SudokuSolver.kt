package com.mpg.appkotest.sudoku.solver

object SudokuSolver {

    fun solve(board: List<List<Int?>>): List<List<Int?>>? {
        val grid = board.map { it.map { it ?: 0 }.toIntArray() }.toTypedArray()
        return if (solveRecursive(grid)) grid.map { it.map { if (it == 0) null else it } } else null
    }

    private fun solveRecursive(grid: Array<IntArray>): Boolean {
        for (row in 0..8) {
            for (col in 0..8) {
                if (grid[row][col] == 0) {
                    for (num in 1..9) {
                        if (isValid(grid, row, col, num)) {
                            grid[row][col] = num
                            if (solveRecursive(grid)) return true
                            grid[row][col] = 0
                        }
                    }
                    return false
                }
            }
        }
        return true
    }

    fun isValidBoard(board: List<List<Int?>>): Boolean {
        val grid = board.map { it.map { it ?: 0 }.toIntArray() }.toTypedArray()
        return grid.all { row -> row.all { it in 0..9 } }
    }

    private fun isValid(grid: Array<IntArray>, row: Int, col: Int, num: Int): Boolean {
        return (0..8).none {
            grid[row][it] == num || grid[it][col] == num ||
                    grid[row / 3 * 3 + it / 3][col / 3 * 3 + it % 3] == num
        }
    }
}
