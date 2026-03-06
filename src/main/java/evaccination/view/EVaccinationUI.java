package evaccination.view;

import evaccination.controller.VaccinationController;
import evaccination.decorator.EmailNotification;
import evaccination.decorator.SMSNotification;
import evaccination.model.Child;
import evaccination.observer.Observer;
import evaccination.observer.ReminderService;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class EVaccinationUI extends Application {

    private VaccinationController controller;
    private TextArea outputArea;

    @Override
    public void start(Stage primaryStage) {

        // Output area
        outputArea = new TextArea();
        outputArea.setEditable(false);
        outputArea.setPromptText("System messages will appear here...");

        // Reminder Service + Observer Decorators
        ReminderService reminderService = new ReminderService();

        Observer baseObserver = message ->
                outputArea.appendText("Parent Notified: " + message + "\n");

        Observer sms = new SMSNotification(baseObserver);
        Observer email = new EmailNotification(baseObserver);

        reminderService.addObserver(sms);
        reminderService.addObserver(email);

        // Controller
        JavaFXViewAdapter viewAdapter = new JavaFXViewAdapter(outputArea);
        controller = new VaccinationController(viewAdapter, reminderService);

        // ===== UI COMPONENTS =====

        Label nameLabel = new Label("Child Name");
        nameLabel.setStyle("-fx-font-weight: bold;");
        TextField nameField = new TextField();
        nameField.setPromptText("Enter child name");

        Label idLabel = new Label("Child ID");
        idLabel.setStyle("-fx-font-weight: bold;");
        TextField idField = new TextField();
        idField.setPromptText("Enter child ID");

        Label ageLabel = new Label("Age");
        ageLabel.setStyle("-fx-font-weight: bold;");
        TextField ageField = new TextField();
        ageField.setPromptText("Enter child age");

        Label vaccineLabel = new Label("Vaccine Type");
        vaccineLabel.setStyle("-fx-font-weight: bold;");

        ComboBox<String> vaccineBox = new ComboBox<>();
        vaccineBox.getItems().addAll(controller.getAvailableVaccines());
        vaccineBox.setPromptText("Select Vaccine");

        Button vaccinateBtn = new Button("Vaccinate");

        // ===== BUTTON ACTION =====
        vaccinateBtn.setOnAction(e -> {

            try {

                String name = nameField.getText();
                String id = idField.getText();
                int age = Integer.parseInt(ageField.getText());
                String vaccineType = vaccineBox.getValue();

                if (name.isEmpty() || id.isEmpty() || vaccineType == null) {
                    throw new Exception();
                }

                Child child = new Child(name, id, age);

                controller.vaccinateChild(child, vaccineType);

                outputArea.appendText(
                        "Vaccinated " + name + " with " + vaccineType + "\n"
                );

                // clear fields
                nameField.clear();
                idField.clear();
                ageField.clear();
                vaccineBox.getSelectionModel().clearSelection();

            } catch (Exception ex) {
                outputArea.appendText("Error: Please fill all fields correctly.\n");
            }

        });

        // ===== LAYOUT =====
        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));

        layout.getChildren().addAll(
                nameLabel, nameField,
                idLabel, idField,
                ageLabel, ageField,
                vaccineLabel, vaccineBox,
                vaccinateBtn,
                outputArea
        );

        Scene scene = new Scene(layout, 420, 460);

        primaryStage.setTitle("E-Vaccination Management System");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}