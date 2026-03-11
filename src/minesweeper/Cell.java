package minesweeper;

public class Cell {

    private int x;
    private int y;

    public static enum stateEnum {
        mine,
        neighbour,
        empty
    };

    public static enum interactEnum {
        hidden,
        shown,
        flagged
    };

    private stateEnum state = stateEnum.empty;
    private interactEnum interactState = interactEnum.hidden;

    private int mineNeighbours;

    public Cell(int x, int y) {
        this.x = x;
        this.y = y;
        this.state = stateEnum.empty;
        this.interactState = interactEnum.hidden;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    stateEnum getState() {
        return state;
    }

    interactEnum getInteractState() {
        return interactState;
    }

    public int getMineNeighboursCount() {
        return mineNeighbours;
    }

    public void addNeighbours() {
        state = stateEnum.neighbour;
        mineNeighbours++;
    }

    public void setMine() {
        state = stateEnum.mine;
    }

    public void interact(boolean flag) {
        interactState = flag ? interactEnum.flagged : interactEnum.shown;
    }
}
