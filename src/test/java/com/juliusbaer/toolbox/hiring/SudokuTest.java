package com.juliusbaer.toolbox.hiring;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SudokuTest {

	@Test
	public void testValidate() {
		int[][] board =
			{
				{4, 1, 7, 5, 2, 3, 6, 9, 8},
				{2, 5, 3, 9, 8, 6, 1, 4, 7},
				{9, 8, 6, 1, 7, 4, 3, 2, 5},
				{6, 9, 1, 8, 5, 7, 4, 3, 2},
				{5, 3, 2, 4, 6, 9, 8, 7, 1},
				{7, 4, 8, 2, 3, 1, 5, 6, 9},
				{3, 7, 9, 6, 1, 5, 2, 8, 4},
				{8, 6, 5, 7, 4, 2, 9, 1, 3},
				{1, 2, 4, 3, 9, 8, 7, 5, 6}
			};
		assertTrue(Sudoku.validate(board, 3));
	}

	@Test
	public void testValidate2() {
		int[][] board =
				{
						{8, 1, 7, 5, 2, 3, 6, 9, 8},
						{2, 5, 3, 9, 8, 6, 1, 4, 7},
						{9, 8, 6, 1, 7, 4, 3, 2, 5},
						{6, 9, 1, 8, 5, 7, 4, 3, 2},
						{5, 3, 2, 4, 6, 9, 8, 7, 1},
						{7, 4, 8, 2, 3, 1, 5, 6, 9},
						{3, 7, 9, 6, 1, 5, 2, 8, 4},
						{8, 6, 5, 7, 4, 2, 9, 1, 3},
						{1, 2, 4, 3, 9, 8, 7, 5, 6}
				};
		assertFalse(Sudoku.validate(board, 3));
	}
}
