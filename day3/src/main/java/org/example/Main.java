package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        char[][] grid = parseInput();

        System.out.println("Part 1: " + countGridAlignedSquares(grid));
        System.out.println("Part 2: " + countAllSquares(grid));
    }

    private static int countGridAlignedSquares(char[][] grid) {
        int counter = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] != '#') continue;

                for (int k = j + 1; k < grid[i].length; k++) {
                    if (grid[i][k] != '#') continue;

                    int lowerRow = i + (k - j);
                    if (lowerRow >= grid.length) break;

                    if (grid[lowerRow][j] == '#' && grid[lowerRow][k] == '#') {
                        counter++;
                    }
                }
            }
        }
        return counter;
    }

    private static int countAllSquares(char[][] grid) {
        List<int[]> trees = new ArrayList<>();
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] == '#') {
                    trees.add(new int[] {i, j});
                }
            }
        }

        int hits = 0;
        for (int x = 0; x < trees.size(); x++) {
            for (int y = x + 1; y < trees.size(); y++) {
                int[] a = trees.get(x);
                int[] b = trees.get(y);

                int dr = b[0] - a[0];
                int dc = b[1] - a[1];

                if (isTree(grid, a[0] + dc, a[1] - dr) && isTree(grid, b[0] + dc, b[1] - dr)) {
                    hits++;
                }
                if (isTree(grid, a[0] - dc, a[1] + dr) && isTree(grid, b[0] - dc, b[1] + dr)) {
                    hits++;
                }
            }
        }
        return hits / 4;
    }

    private static boolean isTree(char[][] grid, int r, int c) {
        return r >= 0 && r < grid.length
                && c >= 0 && c < grid[r].length
                && grid[r][c] == '#';
    }

    private static char[][] parseInput() throws IOException {
        List<String> lines = Files.readAllLines(Path.of("day3/src/main/resources/input.txt"));

        char[][] grid = new char[lines.size()][];
        for (int i = 0; i < lines.size(); i++) {
            grid[i] = lines.get(i).toCharArray();
        }
        return grid;
    }
}