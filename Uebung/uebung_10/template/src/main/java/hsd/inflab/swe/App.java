package hsd.inflab.swe;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import java.util.Arrays;
import javafx.geometry.Pos;
import java.time.Year;

/**
 * JavaFX App
 */
public class App extends Application {

    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(10));
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(10));
        grid.setVgap(10);
        grid.setHgap(10);
        ColumnConstraints column = new ColumnConstraints();
        column.setPrefWidth(80);
        grid.getColumnConstraints().add(column);

        Label nameLabel = new Label("Name");
        Label geburtsjahrLabel = new Label("Geburtsjahr");
        Label standLabel = new Label("Stand");
        grid.add(nameLabel, 0, 0);
        grid.add(geburtsjahrLabel, 0, 1);
        grid.add(standLabel, 0, 2);
        
        TextField textField = new TextField();
        textField.setPromptText("Name eingeben...");
        grid.add(textField, 1, 0);
        
        ComboBox<String> comboBox = new ComboBox<>();
        int zeitspanne = 100;
        int startJahr = Year.now().getValue();;
        String[] jahre = new String[zeitspanne];
        for (int i = 0; i < zeitspanne; i++) {
            jahre[i] = String.valueOf(startJahr - i);
        }
        comboBox.getItems().addAll(Arrays.asList(jahre));
        grid.add(comboBox, 1, 1);

        CheckBox checkBox = new CheckBox("verheiratet");
        checkBox.setSelected(false);
        grid.add(checkBox, 1, 2);


        HBox buttonBox = new HBox(10);
        Button okButton = new Button("OK");
        okButton.setOnAction(e -> addPerson(textField.getText(), comboBox.getValue(), checkBox.isSelected()));
        Button newButton = new Button("NEU");
        newButton.setOnAction(e -> reset(textField, comboBox, checkBox));
        buttonBox.getChildren().addAll(newButton, okButton);
        buttonBox.setAlignment(Pos.CENTER_RIGHT);

        root.setCenter(grid);
        root.setBottom(buttonBox);

        Scene scene = new Scene(root, 250, 150);
        stage.setTitle("Personendaten");
        stage.setScene(scene);
        stage.show();
    }

    public void reset(TextField textField, ComboBox comboBox, CheckBox checkBox) {
        textField.clear();
        comboBox.getSelectionModel().clearSelection();
        checkBox.setSelected(false);
    }

    public void addPerson(String name, String geburtsjahr, boolean stand) {
        if (!name.isBlank() && !geburtsjahr.isBlank()) {
            new Person(name, geburtsjahr, stand);
            System.out.printf("Neue Person %s erstellt. Geboren im Jahr %s und ist %sverheiratet.\n", name, geburtsjahr, stand ? "" : "nicht ");
        }
        else {
            System.out.println("unzureichende Parameter");
        }
    }

    public static void main(String[] args) {
        launch();
    }

}