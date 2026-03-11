package minesweeper;

import java.util.Random;

public class MineSweeper {

    final int sizeX = 9;
    final int sizeY = 9;

    final int minesAmount = 10;

    final Random rng = new Random();
    final LT input = new LT();

    Cell[][] grid = new Cell[sizeY][sizeX];
    String[][] gridData = new String[sizeY][sizeX];

    Cell[] mines = new Cell[minesAmount];

    public static void main(String[] args) {
        (new MineSweeper()).init();
    }

    public void init() {
        CreateGrid();
        SetMines();
        System.out.println("\n".repeat(20));
        System.out.println("Mine Sweeper");
        System.out.println("Flag all the mines to win");
        System.out.println("There are " + minesAmount + " mines\n");

        GetGridData();
        Grid display = new Grid(gridData);
        display.DrawGrid();

        Interact();
    }

    public void CreateGrid() {
        for (int i = 0; i < sizeY; i++) {
            for (int j = 0; j < sizeX; j++) {
                grid[i][j] = new Cell(j, i);
            }
        }
    }

    Vector2 GetInputs() {
        System.out.println("\nInput coords (X, Y)");
        System.out.println("X");
        int x = input.llegirSencer();
        System.out.println("Y");
        int y = input.llegirSencer();
        System.out.println();

        x = Clamp(x, 0, sizeX - 1);
        y = Clamp(y, 0, sizeY - 1);

        return new Vector2(x, y);
    }

    boolean PutFlag() {
        System.out.println("\nFlag? (Y/N)");
        String res = new String(input.llegirLiniaC()).toLowerCase();
        System.out.println();
        return res.startsWith("y");
    }

    void Interact() {
        boolean gameOver = false;
        Vector2 inputPos = GetInputs();
        boolean flag = PutFlag();

        Cell cell = grid[inputPos.y][inputPos.x];

        cell.interact(flag);

        if (!flag) {
            switch (cell.getState()) {
                case Cell.stateEnum.empty:
                    UpdateChunkOfEmptyCells(cell);
                    break;
                case Cell.stateEnum.mine:
                    System.out.println("\nBOOM!\nYou lost :(\n");
                    RevealMines();
                    gameOver = true;
                    break;
                case Cell.stateEnum.neighbour:
                    break;
            }
        } else {
            if (MinesFound()) {
                System.out.println("\nYou have found all the mines\nYou WON! :)\n");
                RevealMines();
                gameOver = true;
            }
        }

        GetGridData();
        Grid display = new Grid(gridData);
        display.DrawGrid();

        if (!gameOver) {
            Interact();
        }
    }

    void UpdateChunkOfEmptyCells(Cell cell) {
        for (int i = Math.max(cell.getY() - 1, 0); i <= Math.min(cell.getY() + 1, sizeY - 1); i++) {
            for (int j = Math.max(cell.getX() - 1, 0); j <= Math.min(cell.getX() + 1, sizeX - 1); j++) {
                Cell nCell = grid[i][j];
                if (nCell.getInteractState() == Cell.interactEnum.hidden) {
                    if ((nCell.getState() == Cell.stateEnum.empty || nCell.getState() == Cell.stateEnum.neighbour)) {
                        nCell.interact(false);
                    }
                    if (nCell.getState() == Cell.stateEnum.empty) {
                        UpdateChunkOfEmptyCells(nCell);
                    }
                }
            }
        }
    }

    public void GetGridData() {
        for (int i = 0; i < sizeY; i++) {
            for (int j = 0; j < sizeX; j++) {
                Cell cell = grid[i][j];
                gridData[i][j] = GetCellData(cell);
            }
        }
    }

    String GetCellData(Cell cell) {
        String data = "";
        switch (cell.getInteractState()) {
            case Cell.interactEnum.shown:
                switch (cell.getState()) {
                    case Cell.stateEnum.mine -> {
                        data = "○";
                    }
                    case Cell.stateEnum.neighbour -> {
                        data = cell.getMineNeighboursCount() + "";
                    }
                }
                break;
            case Cell.interactEnum.flagged:
                data = ("ƒ");
                break;
            case Cell.interactEnum.hidden:
                data = "■";
                break;
        }
        return data;
    }

    void SetMines() {
        for (int i = 0; i < minesAmount; i++) {
            Vector2 ranGridPos = GetRandomGridPos();

            while (grid[ranGridPos.y][ranGridPos.x].getState() == Cell.stateEnum.mine) {
                ranGridPos = GetRandomGridPos();
            }

            Cell mine = grid[ranGridPos.y][ranGridPos.x];
            mine.setMine();
            SetMineNeighbours(ranGridPos);
            mines[i] = mine;
        }
    }

    void RevealMines() {
        for (int i = 0; i < minesAmount; i++) {
            mines[i].interact(false);
        }
    }

    boolean MinesFound() {
        for (int i = 0; i < minesAmount; i++) {
            if (mines[i].getInteractState() != Cell.interactEnum.flagged) {
                return false;
            }
        }

        return true;
    }

    void SetMineNeighbours(Vector2 minePos) {
        for (int i = Math.max(minePos.y - 1, 0); i <= Math.min(minePos.y + 1, sizeY - 1); i++) {
            for (int j = Math.max(minePos.x - 1, 0); j <= Math.min(minePos.x + 1, sizeX - 1); j++) {
                if (grid[i][j].getState() == Cell.stateEnum.mine) {
                    continue;
                }
                grid[i][j].addNeighbours();
            }

        }
    }

    Vector2 GetRandomGridPos() {
        return new Vector2(rng.nextInt(sizeX), rng.nextInt(sizeY));
    }

    public int Clamp(int val, int min, int max) {
        return Math.max(min, Math.min(max, val));
    }
}
