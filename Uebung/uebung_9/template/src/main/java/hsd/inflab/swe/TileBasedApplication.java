package hsd.inflab.swe;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class TileBasedApplication extends Application {

    private static final int GRID_SIZE = 20;
    private Button[][] gridButtons = new Button[GRID_SIZE][GRID_SIZE];
    private String[] colors = {"blue", "yellow", "black", "orange", "brown"};

    abstract class ColorNeighborsButton extends Button {
        protected static final int TILE_SIZE = 30;

        public ColorNeighborsButton(String text) {
            super(text);
            this.setMinSize(TILE_SIZE, TILE_SIZE);
            this.setOnAction(e -> processNeighbors(GridPane.getRowIndex(this), GridPane.getColumnIndex(this)));
        }

        abstract void processNeighbors(int i, int j);

        protected void process(int i, int j, String color) {
            for (int di = -1; di <= 1; di++) {
                for (int dj = -1; dj <= 1; dj++) {
                    if (di == 0 && dj == 0)
                        continue;

                    int ni = i + di;
                    int nj = j + dj;

                    if (ni >= 0 && ni < GRID_SIZE && nj >= 0 && nj < GRID_SIZE) {
                        Button neighbor = gridButtons[ni][nj];
                        neighbor.setStyle("-fx-background-color: " + color + ";");
                    }
                }
            }
        }
    }

    class RedButton extends ColorNeighborsButton {
        public RedButton() {
            super("r");
        }

        @Override
        void processNeighbors(int i, int j) {
            process(i, j, "red");
        }
    }

    class GreenButton extends ColorNeighborsButton {
        public GreenButton() {
            super("g");
        }

        @Override
        void processNeighbors(int i, int j) {
            process(i, j, "green");
        }
    }

    class RandomColorButton extends ColorNeighborsButton {
        public RandomColorButton() {
            super("c");
        }

        @Override 
        void processNeighbors(int i, int j) {
            int randomNumber = (int) Math.round(Math.random() * 4);
            process(i, j, colors[randomNumber]);
        }
    }

    @Override
    public void start(Stage primaryStage) {
        GridPane grid = new GridPane();

        for (int i = 0; i < GRID_SIZE; i++) {
            for (int j = 0; j < GRID_SIZE; j++) {
                // Generiert eine Zufallszahl zwischen 0 und 2
                int randomNumber = (int) Math.round(Math.random() * 2);

                ColorNeighborsButton button = null;

                if (randomNumber == 0) {
                    button = new RedButton();
                } else if (randomNumber == 1) {
                    button = new GreenButton();
                } else {
                    button = new RandomColorButton();
                }

                gridButtons[i][j] = button;
                grid.add(button, j, i);
            }
        }

        Scene scene = new Scene(grid, 600, 600);
        primaryStage.setTitle("Tile-Based Application");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
