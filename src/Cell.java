public class Cell {
    int x;
    int y;
    int size;
    int row;
    int column;
    CellState cellState;
    private MooreRules rules;

    /**
     * Creates a Cell object with a position, size, state, and rules.
     *
     * @param x the x-coordinate of the cell
     * @param y the y-coordinate of the cell
     * @param size the width and height of the cell
     * @param row the row index in the grid
     * @param column the column index in the grid
     * @param cellState the current state of the cell
     * @param rules the MooreRules object controlling evolution
     */

    public Cell(int x, int y, int size, int row, int column, CellState cellState, MooreRules rules) {
        this.x = x;
        this.y = y;
        this.size = size;
        this.row = row;
        this.column = column;
        this.cellState = cellState;
        this.rules = rules;
    }

    /**
     * Applies the Game of Life rules to determine the cell's next state.
     *
     * @param cells the 2D grid of cells
     */

    public void applyRules(Cell[][] cells) {
        int neighbors = this.countLiveNeighbors(cells);
        if (this.cellState != CellState.WILL_DIE && this.cellState != CellState.WILL_REVIVE) {
            if (this.cellState == CellState.ALIVE) {
                if (!this.rules.shouldSurvive(neighbors)) {
                    this.cellState = CellState.WILL_DIE;
                }
            } else if (this.cellState == CellState.DEAD && this.rules.shouldBeBorn(neighbors)) {
                this.cellState = CellState.WILL_REVIVE;
            }

        }
    }

    /**
     * Evolves the cell from a temporary state into its final state.
     */

    public void evolve() {
        if (this.cellState == CellState.WILL_DIE) {
            this.cellState = CellState.DEAD;
        } else if (this.cellState == CellState.WILL_REVIVE) {
            this.cellState = CellState.ALIVE;
        }

    }

    /**
     * Displays the cell on the screen using a color based on its state.
     */

    public void display() {
        if (this.cellState != CellState.ALIVE && this.cellState != CellState.WILL_DIE) {
            Main.app.fill(242.0F, 203.0F, 223.0F);
        } else {
            Main.app.fill(232.0F, 165.0F, 190.0F);
        }

        Main.app.stroke(232.0F, 165.0F, 190.0F);
        Main.app.rect((float)this.x, (float)this.y, (float)this.size, (float)this.size);
    }

    /**
     * Toggles the cell between alive and dead when clicked.
     */

    public void handleClick() {
        if (this.cellState == CellState.ALIVE) {
            this.cellState = CellState.DEAD;
        } else {
            this.cellState = CellState.ALIVE;
        }

    }

    /**
     * Counts the number of neighboring cells that are alive.
     * Cells in the WILL_DIE state are also counted as alive.
     *
     * @param cells the 2D grid of cells
     * @return the number of live neighboring cells
     */

    private int countLiveNeighbors(Cell[][] cells) {
        int count = 0;

        for(int r = this.row - 1; r <= this.row + 1; ++r) {
            for(int c = this.column - 1; c <= this.column + 1; ++c) {
                if (r != this.row || c != this.column) {
                    Cell neighbor = cells[r][c];
                    if (neighbor.cellState == CellState.ALIVE || neighbor.cellState == CellState.WILL_DIE) {
                        ++count;
                    }
                }
            }
        }

        return count;
    }
}

