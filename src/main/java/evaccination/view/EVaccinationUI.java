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
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class EVaccinationUI extends Application {

    private VaccinationController controller;
    private TextArea outputArea;

    @Override
    public void start(Stage primaryStage) {

        // UI Components
        TextField nameField = new TextField();
        nameField.setPromptText("Child Name");

        TextField idField = new TextField();
        idField.setPromptText("Child ID");

        TextField ageField = new TextField();
        ageField.setPromptText("Age");

        ComboBox<String> vaccineBox = new ComboBox<>();
        vaccineBox.getItems().addAll("Polio", "MMR", "Hepatitis");
        vaccineBox.setPromptText("Select Vaccine");

        Button vaccinateBtn = new Button("Vaccinate");

        outputArea = new TextArea();
        outputArea.setEditable(false);

        // Setup Reminder Service + Decorators (after outputArea is initialized)
        ReminderService reminderService = new ReminderService();

        Observer baseObserver = message ->
                outputArea.appendText("Parent Notified: " + message + "\n");

        Observer sms = new SMSNotification(baseObserver);
        Observer email = new EmailNotification(baseObserver);

        reminderService.addObserver(sms);
        reminderService.addObserver(email);

        // Create view adapter and initialize controller
        JavaFXViewAdapter viewAdapter = new JavaFXViewAdapter(outputArea);
        controller = new VaccinationController(viewAdapter, reminderService);

        vaccinateBtn.setOnAction(e -> {

            try {
                String name = nameField.getText();
                String id = idField.getText();
                int age = Integer.parseInt(ageField.getText());
                String vaccineType = vaccineBox.getValue();

                Child child = new Child(name, id, age);

                controller.vaccinateChild(child, vaccineType);

                outputArea.appendText("Vaccinated "
                        + name + " with "
                        + vaccineType + "\n");

            } catch (Exception ex) {
                outputArea.appendText("Error: Please fill all fields correctly.\n");
            }
        });

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));
        layout.getChildren().addAll(
                nameField,
                idField,
                ageField,
                vaccineBox,
                vaccinateBtn,
                outputArea
        );

        Scene scene = new Scene(layout, 400, 450);
        primaryStage.setTitle("E-Vaccination Management System");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
