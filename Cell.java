/*
Author: Tony Arrington
Email: Tarrington1029@my.fit.edu
Course: CSE2010
Section: 2
Description of this file: The individual cell class representing a single cell in the PacAttack grid.
*/

public class Cell {
    char value;          // The character value representing the content of the cell
    Cell up, down, left, right;  // References to neighboring cells in the up, down, left, and right directions
    int row, colm;       // Row and column indices of the cell in the grid

    // Constructor to initialize the cell with its value, row, and column
    public Cell(char value, int row, int colm) {
        this.value = value;
        this.row = row;
        this.colm = colm;
    }

    // Getter methods to retrieve references to neighboring cells
    public Cell CellUp() {
        return up;
    }

    public Cell CellDown() {
        return down;
    }

    public Cell CellRight() {
        return right;
    }

    public Cell Cellleft() {
        return left;
    }

    // Getter methods to retrieve the row and column indices of the cell
    public int getRow() {
        return row;
    }

    public int getCol() {
        return colm;
    }
}
