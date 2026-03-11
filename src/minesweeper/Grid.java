package minesweeper;

public class Grid {

    int sizeY;
    int sizeX;
    int dataMaxSize;
    int cellSize;
    int offset;
    String[][] data;

    public Grid(String[][] newData) {
        data = newData == null ? new String[0][0] : newData;
        sizeY = data.length;
        sizeX = sizeY == 0 ? 0 : data[0].length;
        dataMaxSize = GetDataMaxSize(data);
        cellSize = GetCellSize(dataMaxSize);
        offset = cellSize - 1;
    }

    void DrawGrid() {
        if (sizeY == 0) {
            System.out.println("No data");
            return;
        }
        cellSize = cellSize * 2 - 1;

        System.out.print(" ".repeat(("" + data.length).length() + 1));
        int xNums = 0;
        int yNums = 0;
        for (int i = 0; i < sizeX; i++) {
            int maxLength = cellSize * 2 + 1;
            int sides = (maxLength - 1) / 2;
            System.out.print(" ".repeat(sides + 1) + xNums + " ".repeat(sides));
            xNums++;
        }
        System.out.println();

        for (int i = 0; i < sizeY * (cellSize + 1) + 1; i++) {
            if (i == 0) {
                System.out.print(" ".repeat(("" + sizeY).length() + 1) + "┌" + "─".repeat(cellSize * 2 + 1));
            } else if (i == sizeY * (cellSize + 1)) {
                System.out.print(" ".repeat(("" + sizeY).length() + 1) + "└" + "─".repeat(cellSize * 2 + 1));
            } else if (i % (cellSize + 1) == 0) {
                System.out.print(" ".repeat(("" + sizeY).length() + 1) + "├" + "─".repeat(cellSize * 2 + 1));
            } else {
                DrawCell(i, 0, cellSize, data, offset, yNums);
                if ((i + cellSize + offset) % cellSize == 0) {
                    yNums++;
                }
            }

            for (int j = 0; j < sizeX - 1; j++) {
                if (i == 0) {
                    System.out.print("┬" + "─".repeat(cellSize * 2 + 1));
                } else if (i == sizeY * (cellSize + 1)) {
                    System.out.print("┴" + "─".repeat(cellSize * 2 + 1));
                } else if (i % (cellSize + 1) == 0) {
                    System.out.print("┼" + "─".repeat(cellSize * 2 + 1));
                } else {
                    DrawCell(i, j + 1, cellSize, data, offset, yNums);
                }
            }
            if (i == 0) {
                System.out.print("┐");
            } else if (i == sizeY * (cellSize + 1)) {
                System.out.print("┘");
            } else if (i % (cellSize + 1) == 0) {
                System.out.print("┤");
                offset--;
            } else {
                System.out.print("│");
            }

            System.out.println();
        }

    }

    public void DrawCell(int i, int j, int cellSize, String[][] data, int offset, int yNumbs) {
        String msg = data[i / (cellSize + 1)][j] == null ? " " : data[i / (cellSize + 1)][j];
        int msgLength = msg.length();
        int maxLength = cellSize * 2 + 1;
        int sides = (maxLength - msgLength) / 2;
        if (msgLength > maxLength) {
            msg = "" + msg.charAt(msgLength / 2);
            sides = maxLength / 2;
        }

        String numbStr = "" + yNumbs;
        int numbLength = numbStr.length();
        int numbMaxLength = ("" + data.length).length();
        int numbMargin = numbMaxLength - numbLength;
        String print = "";
        if (j == 0) {
            if ((i + cellSize + offset) % cellSize == 0) {
                print = " ".repeat(numbMargin) + yNumbs + " ";
            } else {
                print = " ".repeat(numbMaxLength) + " ";
            }
        }
        System.out.print(print + "│"
                + " ".repeat(sides)
                + ((i + cellSize + offset) % cellSize == 0
                        ? msg : " ".repeat(msg.length()))
                + " ".repeat(msgLength % 2 == 0
                        ? sides + 1 : sides));

    }

    int GetDataMaxSize(String[][] data) {
        int dataMaxSize = 0;
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                String val = data[i][j];
                int valLength = (val == null || data.length == 0) ? 0 : val.length();
                if (valLength > dataMaxSize) {
                    dataMaxSize = valLength;
                }
            }
        }
        return dataMaxSize;
    }

    int GetCellSize(int dataMaxSize) {
        int cellSize = 1;
        for (int i = 1; i <= dataMaxSize; i++) {
            int currSize = i * 4 - 1;
            if (currSize - dataMaxSize >= 0) {
                cellSize = i;
                break;
            }
        }
        return cellSize;
    }
}
