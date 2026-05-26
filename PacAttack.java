/*
Author: Tony Arrington
Email: Tarrington1029@my.fit.edu
Course: CSE2010
Section: 2
Description of this file: This file contains the implementation of the PacAttack game,
where the player controls Pac-Man to collect points while avoiding ghosts. The game 
is designed using a grid structure represented by the Cell class.
*/
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class PacAttack {
    // Pac-Man's current cell
    public Cell pacManCell;

    // Points accumulated by Pac-Man
    public int points;

    // Array to store the ghosts' cells
    public Cell[][] ghosts;

    // Number of ghosts
    int ghostsNum;

    // 2D array representing the game grid
    public Cell[][] grid;

    // Constructor initializes the game grid and sets up initial positions of Pac-Man and ghosts
    public PacAttack(Cell[][] grid) {
        this.grid = grid;
        this.ghosts = new Cell[grid.length][grid[0].length];
        initializeGrid();
    }

    // Initialize the game grid, connect cells, and set initial positions of Pac-Man and ghosts
    public void initializeGrid() {
        // Connect each cell with its adjacent cells in the linked list structure
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                Cell currentCell = grid[i][j];
                currentCell.row = i;
                currentCell.colm = j;
                if (i > 0) currentCell.up = grid[i - 1][j];
                if (i < grid.length - 1) currentCell.down = grid[i + 1][j];
                if (j > 0) currentCell.left = grid[i][j - 1];
                if (j < grid[i].length - 1) currentCell.right = grid[i][j + 1];

                // Set pacManCell and ghosts based on the initial positions
                if (currentCell.value == 'P') {
                    pacManCell = currentCell;
                } else if (Character.toLowerCase(currentCell.value) == 'g'
                        || Character.toLowerCase(currentCell.value) == 'h'
                        || Character.toLowerCase(currentCell.value) == 'o'
                        || Character.toLowerCase(currentCell.value) == 's') {
                    ghostsNum++;
                    ghosts[i][j] = currentCell;
                }
            }
        }
    }
    

    // Print the current state of the grid
    public void printGrid() {
        System.out.print(" ");
        for (int i = 0; i < grid.length; i++) {
            if (i == 0) {
                for (int j = 0; j < grid[i].length; j++) {
                    System.out.print(j);
                }
                System.out.println();
            }
            for (int j = 0; j < grid[i].length; j++) {
                if (j == 0) {
                    System.out.print(i);
                }
                System.out.print(grid[i][j].value);
            }
            System.out.println();
        }
    }

    // Prints out the score of pacman
    public void printScore() {
        System.out.println("Points: " + points);
    }

    // Move Pac-Man to a new cell and update points
    public void movePacMan(Cell newCell) {
        if (isValidMove(newCell)) {
            pacManCell.value = ' '; // Empty the current cell
            if (newCell.value == '.') {
                points++;
            }
            newCell.value = 'P';    // Move Pac-man to the new cell
            pacManCell = newCell;   // Update pacManCell
        } else {
            System.out.println("Invalid move. Try again.");
        }
    }

    // Nested class to store the result of ghost movement
    public static class GhostMoveResult {
        int shortestPathLength;
        String pathString;
        int[][] path;

        public GhostMoveResult(int shortestPathLength, String pathString, int[][] pathArray) {
            this.shortestPathLength = shortestPathLength;
            this.pathString = pathString;
            this.path = pathArray;
        }

        int getShortestPathLength() {
            return shortestPathLength;
        }

        String getPathString() {
            return pathString;
        }

        int[][] getPath() {
            return path;
        }
    }

    // Move ghosts in lexicographical order and print information
    public void moveGhosts() {
        // Collect ghosts in a list
        List<Cell> ghostCells = new ArrayList<>(4);

        for (int i = 0; i < ghosts.length; i++) {
            for (int j = 0; j < ghosts[i].length; j++) {
                Cell ghostCell = ghosts[i][j];
                if (ghostCell != null && isValidMove(ghostCell)) {
                    ghostCell.row = i;
                    ghostCell.colm = j;
                    ghostCell.value = Character.toUpperCase(ghostCell.value);
                    ghostCells.add(ghostCell);
                }
            }
        }

        // Sort the list of ghosts in lexicographical order
        ghostCells.sort(Comparator.comparing(cell -> cell.value));

        // Move ghosts and print information
        for (Cell ghostCell : ghostCells) {
            GhostMoveResult result = calculateShortestPath(grid, ghostCell, pacManCell);

            if (result != null) {
                printGhostInfo(ghostCell, result.getPath());
                moveGhost(ghostCell, result.getPath());
            }
        }
    }

        // Move a ghost along a given path
        private void moveGhost(Cell ghostCell, int[][] path) {
            // Move the ghost one step along the path
            if (path.length > 1) {
                int row = path[1][0];
                int col = path[1][1];
        
                // Update the ghost cell and the cell it's moving to
                boolean isUpper;
                if (Character.isUpperCase(grid[ghostCell.row][ghostCell.colm].value)) {
                    isUpper = false; // Previous cell now has a dot
                } else {
                    isUpper = true;
                }
        
                // Check if the new cell has a '.'
                if (grid[row][col].value == '.') {
                    grid[row][col].value = Character.toUpperCase(ghostCell.value);
                    ghosts[row][col] = null;
                } else {
                    grid[row][col].value = Character.toLowerCase(ghostCell.value); // Move to the next cell
                    ghosts[row][col] = null;
                }
                
                // Update ghostCell's position
                if (isUpper){
                    grid[ghostCell.row][ghostCell.colm].value = '.';
                } else {
                     grid[ghostCell.row][ghostCell.colm].value = ' ';
                }
                ghostCell.row = row;
                ghostCell.colm = col;
                ghosts[ghostCell.row][ghostCell.colm] = ghostCell;
            }
        }
        
        // Calculate the shortest path from a start cell to a target cell using BFS
        public GhostMoveResult calculateShortestPath(Cell[][] grid, Cell start, Cell target) {
            Queue<Cell> queue = new LinkedList<>();
            Map<Cell, Cell> parentMap = new HashMap<>();
            boolean[][] visited = new boolean[grid.length][grid[0].length];
    
            queue.add(start);
            visited[start.row][start.getCol()] = true;
    
            while (!queue.isEmpty()) {
                Cell current = queue.poll();
    
                if (current == target) {
                    // Reconstruct the path
                    List<Cell> path = new ArrayList<>();
                    while (current != start) {
                        path.add(current);
                        current = parentMap.get(current);
                    }
                    path.add(start);
                    Collections.reverse(path);
    
                    // Convert the path to a 2D array
                    int[][] pathArray = new int[path.size()][2];
                    for (int i = 0; i < path.size(); i++) {
                        pathArray[i][0] = path.get(i).getRow();
                        pathArray[i][1] = path.get(i).getCol();
                    }
    
                    return new GhostMoveResult(path.size() - 1, generatePathString(pathArray), pathArray);
                }
    
                for (Cell neighbor : getValidNeighbors(grid, current)) {
                    if (!visited[neighbor.getRow()][neighbor.getCol()] && !isGhost(neighbor)) {
                        queue.add(neighbor);
                        visited[neighbor.getRow()][neighbor.getCol()] = true;
                        parentMap.put(neighbor, current);
                    }
                }
            }
    
            // If no path is found, return a result indicating that
            return new GhostMoveResult(-1, "", null);
        }
    
        // Check if a cell contains a ghost
        private boolean isGhost(Cell cell) {
            return cell.value == 'G' || cell.value == 'H' || cell.value == 'O' || cell.value == 'S';
        }
    
        // Print information about the ghost's movement
        public void printGhostInfo(Cell ghostCell, int[][] path) {
            if (path == null) {
                System.out.println("Ghost " + ghostCell.value + ": No valid path found.");
                return;
            }
    
            char ghostType = ghostCell.value;
    
            System.out.println("Ghost " + ghostType + ": " + getDirection(path[1], path[0]) + " " + (path.length) + " " + getPathString(path));
        }
    
        // Get the direction based on the current and previous positions
        private String getDirection(int[] current, int[] previous) {
            int rowDiff = current[0] - previous[0];
            int colDiff = current[1] - previous[1];
    
            if (rowDiff == -1) {
                return "u";
            } else if (rowDiff == 1) {
                return "d";
            } else if (colDiff == -1) {
                return "l";
            } else if (colDiff == 1) {
                return "r";
            } else {
                return "Invalid direction";
            }
        }
    
        // Generate a string representation of the path
        private String getPathString(int[][] path) {
            StringBuilder pathString = new StringBuilder();
            for (int i = 0; i < path.length; i++) {
                int row = path[i][0];
                int col = path[i][1];
                pathString.append("(").append(row).append(", ").append(col).append(") ");
            }
            return pathString.toString();
        }
    
        // Get valid neighbors for a given cell
        private List<Cell> getValidNeighbors(Cell[][] grid, Cell cell) {
            List<Cell> neighbors = new ArrayList<>();
    
            // Check the neighbors in the up, down, left, and right directions
    
        // Check the neighbors in the up, down, left, and right directions
        if (cell.up != null && isValidMove(cell.up)) {
            neighbors.add(cell.up);
        }
        if (cell.down != null && isValidMove(cell.down)) {
            neighbors.add(cell.down);
        }
        if (cell.left != null && isValidMove(cell.left)) {
            neighbors.add(cell.left);
        }
        if (cell.right != null && isValidMove(cell.right)) {
            neighbors.add(cell.right);
        }
    
        return neighbors;
    }
    
    private String generatePathString(int[][] path) {
        StringBuilder pathString = new StringBuilder();
    
        for (int i = 0; i < path.length; i++) {
            int row = path[i][0];
            int col = path[i][1];
            pathString.append("(").append(row).append(",").append(col).append(") ");
        }
    
        return pathString.toString();
    }
    
    public boolean hasGhost(Cell cell) {
        // Assuming 'G' represents a ghost in the cell\
        
        if ((Character.toLowerCase(cell.value)  == 'g' || Character.toLowerCase(cell.value) == 'h'
            || Character.toLowerCase(cell.value) == 'o' || Character.toLowerCase(cell.value) == 's')){
                return true;
        }
        return false;
    }

    private boolean isValidMove(Cell cell) {
        // checks if the move is valid
        if (cell != null && cell.value != '#') {
            return true;
        }
        return false;
    }
    
    

}