/*
Author: Tony Arrington
Email: Tarrington1029@my.fit.edu
Course: CSE2010
Section: 2
Description of this file: This program represents a game called "PacAttack" where the player controls
Pac-Man to collect points while avoiding ghosts. The game grid and initial positions of Pac-Man and
ghosts are read from an input file, and the player can make moves to control Pac-Man.
*/

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Scanner;

public class HW6Extra1 {
    
    public static void main(String[] args) throws FileNotFoundException {
        // Open and read the input file
        final File file = new File(args[0]);
        final Scanner scan = new Scanner(file);
        BufferedReader br = new BufferedReader(new FileReader(file));

        // Read the number of rows and columns from the first line of the input file
        String[] line = scan.nextLine().split(" ");
        int rows = Integer.parseInt(line[0]);
        int cols = Integer.parseInt(line[1]);

        // Create a 2D array to represent the game grid
        Cell[][] grid = new Cell[rows][cols];
        Cell[][] ghosts = new Cell[rows][cols];

        // Read the characters of the game grid from the input file
        String cellRow = scan.nextLine();
        for (int i = 0; i < rows; i++) {
            cellRow = scan.nextLine();
            for (int j = 1; j < cols + 1; j++) {
                char cellValue = cellRow.charAt(j);
                grid[i][j - 1] = new Cell(cellValue, i, j);
            }
        }

        // Create a PacAttack game instance with the initialized grid
        PacAttack game = new PacAttack(grid);

        // Get user input to move Pac-Man and display the updated grid
        Scanner scanner = new Scanner(System.in);
        game.printGrid();
        while (true){
        System.out.println();
        System.out.print("Please enter your move [u(p), d(own), l(eft), r(ight)] : ");
        String input = scanner.nextLine();
        
        // Process user input and move Pac-Man accordingly
        switch (input.toLowerCase()) {
            case "u":
                game.movePacMan(game.pacManCell.CellUp());
                break;
            case "d":
                game.movePacMan(game.pacManCell.CellDown());
                break;
            case "l":
                game.movePacMan(game.pacManCell.Cellleft());
                break;
            case "r":
                game.movePacMan(game.pacManCell.CellRight());
                break;
            default:
                System.out.println("Invalid input. Try again.");
        }

        System.out.println();
        game.printGrid();
        System.out.println();
        game.printScore();

        // Move ghosts and display information about their movements
        game.moveGhosts();
        System.out.println();
        game.printGrid();
    }
    }
}
