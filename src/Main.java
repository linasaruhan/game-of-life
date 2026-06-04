import processing.core.PApplet;

public class Main extends PApplet {
    public static PApplet app;
    final int NUM_ROWS = 50;
    final int NUM_COLUMNS = 100;
    final int CELL_SIZE = 10;
    private Cell[][] cells;
    private MooreRules rules;
    private boolean doEvolve = false;

    public static void main(String[] args) {
        PApplet.main("Main");
    }

    public void applyRules() {
        for(int row = 1; row < NUM_ROWS - 1; row++) {
            for(int col = 1; col < NUM_COLUMNS - 1; col++) {
                this.cells[row][col].applyRules(this.cells);
            }
        }

    }

    public void settings() {
        this.size(NUM_COLUMNS * CELL_SIZE, NUM_ROWS * CELL_SIZE);
        this.pixelDensity(1);
    }

    public void setup() {
        app = this;
        this.cells = new Cell[NUM_ROWS][NUM_COLUMNS];
        this.rules = new MooreRules(new int[]{3}, new int[]{2, 3});
        this.frameRate(5.0F);

        for(int row = 0; row < NUM_ROWS; row++) {
            for(int col = 0; col < NUM_COLUMNS; col++) {
                int x = col * CELL_SIZE;
                int y = row * CELL_SIZE;
                this.cells[row][col] = new Cell(x, y, CELL_SIZE, row, col, CellState.DEAD, this.rules);
            }
        }

    }

    public void draw() {
        this.background(255);
        if (this.doEvolve) {
            this.applyRules();
            this.evolve();
        }

        for(int row = 0; row < NUM_ROWS; row++) {
            for(int col = 0; col < NUM_COLUMNS; col++) {
                this.cells[row][col].display();
            }
        }

    }

    public void mouseClicked() {
        int col = this.mouseX / CELL_SIZE;
        int row = this.mouseY / CELL_SIZE;
        if (row >= 0 && row < NUM_ROWS && col >= 0 && col < NUM_COLUMNS) {
            this.cells[row][col].handleClick();
        }

    }

    public void evolve() {
        for(int row = 1; row < NUM_ROWS - 1; row++) {
            for(int col = 1; col < NUM_COLUMNS - 1; col++) {
                this.cells[row][col].evolve();
            }
        }

    }

    public void keyPressed() {
        this.doEvolve = !this.doEvolve;
    }
}
