package hsd.inflab.swe;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

/**
 * JavaFX App
 */
public class App extends Application {

    @Override
    public void start(Stage stage) {
        // var javaVersion = SystemInfo.javaVersion();
        // var javafxVersion = SystemInfo.javafxVersion();

        // var label = new Label("Hello, JavaFX " + javafxVersion + ", running on Java " + javaVersion + ".");

        Canvas canvas = flagge(Color.BLACK, Color.RED, Color.YELLOW);
        // Canvas canvas = nikolaus();

        Group group = new Group(canvas);
        var scene = new Scene(group, 640, 480);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }

    public Canvas flagge(Color c1, Color c2, Color c3) {
        Canvas canvas = new Canvas(800, 600);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        
        gc.setFill(c1);
        gc.fillRect(0, 0, 800, 200);

        gc.setFill(c2);
        gc.fillRect(0, 200, 800, 200);

        gc.setFill(c3);
        gc.fillRect(0, 400, 800, 200);

        return canvas;
    }

    public Canvas nikolaus() {
        Canvas canvas = new Canvas(800, 600);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        
        Punkt A = new Punkt(50, 50);
        Punkt B = new Punkt(50, 100);
        Punkt C = new Punkt(100, 100);
        Punkt D = new Punkt(100, 50);
        Punkt E = new Punkt(75, 25);

        Punkt[] punkte = {A, B, C, D, E};

        gc.setFill(Color.RED);
        gc.fillPolygon(getXArr(punkte), getYArr(punkte), punkte.length);

        
        Punkt[] punkteFill = {B, A, D, B, C, D, E, A, C};
        gc.strokePolygon(getXArr(punkteFill), getYArr(punkteFill), punkteFill.length);
        
        return canvas;
    }

    public double[] getXArr(Punkt[] punkte) {
        double[] x = new double[punkte.length];
        int i = 0;

        for(Punkt punkt : punkte) {    
            x[i] = punkt.getX();
            i++;
        }
        
        return x;
    }

    public double[] getYArr(Punkt[] punkte) {
        double[] y = new double[punkte.length];
        int i = 0;

        for(Punkt punkt : punkte) {    
            y[i] = punkt.getY();
            i++;
        }
        
        return y;
    }

    public class Punkt {
        private double x;
        private double y;

        public Punkt(double x, double y) {
            this.x = x;
            this.y = y;
        }

        public double getX() {
            return x;
        }

        public double getY() {
            return y;
        }
    }
}