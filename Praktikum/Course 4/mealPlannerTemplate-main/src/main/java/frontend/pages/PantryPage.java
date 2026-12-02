package frontend.pages;

import java.util.Locale;

import frontend.AppState;
import frontend.NavigationButton;
import frontend.Navigator;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import models.PantryItem;
import models.Route;

import services.MealPlannerService;

public class PantryPage extends Page {
    private ListView<PantryItem> groceryListView;
    private TextArea groceryDetailsTextArea;
    private MealPlannerService mealPlanner;

    public PantryPage(Navigator navigator, MealPlannerService mealPlanner) {
        super(navigator);
        this.mealPlanner = mealPlanner;
    }

    @Override
    public Parent getView() {
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(10));

        // Left: Grocery List
        VBox leftBox = new VBox(10);
        Label listLabel = new Label("Speisekammer:");
        listLabel.setStyle("-fx-font-weight: bold;");

        groceryListView = new ListView<>();
        groceryListView.setPrefWidth(300);
        groceryListView.setOnMouseClicked(event -> {
            PantryItem selected = groceryListView.getSelectionModel().getSelectedItem();
            if (selected != null) {
                showGroceryDetails(selected);
            }
        });

        leftBox.getChildren().addAll(listLabel, groceryListView);
        root.setLeft(leftBox);

        // Center: grocery details
        VBox centerBox = new VBox(10);
        centerBox.setPadding(new Insets(0, 10, 0, 10));
        Label detailsLabel = new Label("Lebensmitteldetails:");
        detailsLabel.setStyle("-fx-font-weight: bold;");


        groceryDetailsTextArea = new TextArea("Wähle ein Lebensmittel aus der Liste");
        // groceryDetailsTextArea.setStyle(
        //     "-fx-background-color: white;" +
        //     "-fx-background-insets: 0;" +
        //     "-fx-background-radius: 0;" +
        //     "-fx-border-width: 0;"
        // );
        groceryDetailsTextArea.setWrapText(true);

        groceryDetailsTextArea.setMaxWidth(500);
        groceryDetailsTextArea.setMinHeight(100);
        groceryDetailsTextArea.setPrefHeight(350);
        groceryDetailsTextArea.setMaxHeight(1200);
        groceryDetailsTextArea.setEditable(false);

        centerBox.getChildren().addAll(detailsLabel, groceryDetailsTextArea);
        root.setCenter(centerBox);

        // Bottom: Buttons
        HBox buttonBox = new HBox(10);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(10));

        NavigationButton addButton = new NavigationButton("Lebensmittel hinzufügen", Route.ADD_GROCERY, navigator);
        NavigationButton backButton = new NavigationButton("Zurück zum Hauptmenü", Route.MAIN, navigator);

        buttonBox.getChildren().addAll(addButton, backButton);
        root.setBottom(buttonBox);

        return root;
    }

    private void refreshGrocery() {
        groceryListView.getItems().clear();
        groceryListView.getItems().addAll(mealPlanner.getPantry());
        groceryDetailsTextArea.setText("Wähle ein Lebensmittel aus der Liste");
    }

    private void showGroceryDetails(PantryItem grocery) {
        groceryDetailsTextArea.setText(grocery.getDetails(Locale.GERMAN));
    }

    @Override
    public void onShow() {
        refreshGrocery();
    }
}
