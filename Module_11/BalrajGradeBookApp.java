/*
Liang, Y.D. (2019). Introduction to Java Programming and Data Structures:
Comprehensive Version (12th ed.). Pearson Education, Inc.

Balraj, P. (2026). CIS 505 Intermediate Java Programming.
Bellevue University.
*/

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.io.*;

/*
 * The BalrajGradeBookApp class creates
 * the JavaFX Grade Book application.
 */
public class BalrajGradeBookApp extends Application
{
    // Form fields
    private TextField gFirstNameField;

    private TextField gLastNameField;

    private TextField gCourseField;

    // ComboBox
    private ComboBox<String> gGradeComboBox;

    // Buttons
    private Button gSaveButton;

    private Button gClearButton;

    private Button gViewButton;

    // Results area
    private TextArea gResultsArea;

    /*
     * Main method.
     *
     * @param args Command-line arguments.
     */
    public static void main(String[] args)
    {
        launch(args);
    }

    /*
     * Creates the JavaFX application.
     *
     * @param primaryStage Main stage.
     */
    @Override
    public void start(Stage primaryStage)
    {
        /*
         * Main layout.
         */
        VBox lMainLayout =
                new VBox(20);

        lMainLayout.setPadding(
                new Insets(20));

        lMainLayout.setAlignment(
                Pos.TOP_CENTER);

        lMainLayout.setStyle(
                "-fx-font-size: 14px;"
        );

        /*
         * Application title.
         */
        Label lApplicationTitle =
                new Label(
                        "Grade Book Application");

        lApplicationTitle.setStyle(
                "-fx-font-size: 24px;"
                + "-fx-font-weight: bold;"
        );

        /*
         * GRADE BOOK SECTION
         */
        Label lGradeBookTitle =
                new Label("Grade Book Form");

        lGradeBookTitle.setStyle(
                "-fx-font-size: 18px;"
                + "-fx-font-weight: bold;"
        );

        GridPane lFormPane =
                new GridPane();

        lFormPane.setHgap(10);

        lFormPane.setVgap(10);

        lFormPane.setAlignment(
                Pos.CENTER);

        // Labels
        Label lFirstNameLabel =
                new Label("First Name:");

        Label lLastNameLabel =
                new Label("Last Name:");

        Label lCourseLabel =
                new Label("Course:");

        Label lGradeLabel =
                new Label("Grade:");

        // Text fields
        gFirstNameField =
                new TextField();

        gLastNameField =
                new TextField();

        gCourseField =
                new TextField();

        /*
         * ComboBox for grades.
         */
        gGradeComboBox =
                new ComboBox<>();

        gGradeComboBox.getItems().addAll(
                "A",
                "B",
                "C",
                "D",
                "F"
        );

        gGradeComboBox.setValue("A");

        /*
         * Add form components.
         */
        lFormPane.add(
                lFirstNameLabel, 0, 0);

        lFormPane.add(
                gFirstNameField, 1, 0);

        lFormPane.add(
                lLastNameLabel, 0, 1);

        lFormPane.add(
                gLastNameField, 1, 1);

        lFormPane.add(
                lCourseLabel, 0, 2);

        lFormPane.add(
                gCourseField, 1, 2);

        lFormPane.add(
                lGradeLabel, 0, 3);

        lFormPane.add(
                gGradeComboBox, 1, 3);

        /*
         * BUTTON SECTION
         */
        HBox lButtonPane =
                new HBox(15);

        lButtonPane.setAlignment(
                Pos.CENTER);

        // Buttons
        gSaveButton =
                new Button("Save Grade");

        gClearButton =
                new Button("Clear Form");

        gViewButton =
                new Button("View Grades");

        /*
         * Add buttons.
         */
        lButtonPane.getChildren().addAll(
                gSaveButton,
                gClearButton,
                gViewButton
        );

        /*
         * RESULTS SECTION
         */
        Label lResultsLabel =
                new Label("Results");

        lResultsLabel.setStyle(
                "-fx-font-size: 16px;"
                + "-fx-font-weight: bold;"
        );

        gResultsArea =
                new TextArea();

        gResultsArea.setEditable(false);

        gResultsArea.setWrapText(true);

        gResultsArea.setPrefHeight(220);

        gResultsArea.setPrefWidth(500);

        /*
         * Add all sections.
         */
        lMainLayout.getChildren().addAll(
                lApplicationTitle,
                lGradeBookTitle,
                lFormPane,
                lButtonPane,
                lResultsLabel,
                gResultsArea
        );

        /*
         * EVENT HANDLERS
         */

        /*
         * Save grade event.
         */
        gSaveButton.setOnAction(event ->
        {
            saveGrade();
        });

        /*
         * Clear form event.
         */
        gClearButton.setOnAction(event ->
        {
            clearForm();
        });

        /*
         * View grades event.
         */
        gViewButton.setOnAction(event ->
        {
            viewGrades();
        });

        /*
         * Create scene.
         */
        Scene lScene =
                new Scene(
                        lMainLayout,
                        700,
                        550
                );

        primaryStage.setTitle(
                "Grade Book Application");

        primaryStage.setScene(lScene);

        primaryStage.show();
    }

    /*
     * Saves grade information.
     */
    private void saveGrade()
    {
        String lFirstName =
                gFirstNameField.getText().trim();

        String lLastName =
                gLastNameField.getText().trim();

        String lCourse =
                gCourseField.getText().trim();

        String lGrade =
                gGradeComboBox.getValue();

        /*
         * Validate fields.
         */
        if (lFirstName.isEmpty()
                || lLastName.isEmpty()
                || lCourse.isEmpty())
        {
            showAlert(
                    Alert.AlertType.ERROR,
                    "Validation Error",
                    "All fields are required."
            );

            return;
        }

        /*
         * Create student object.
         */
        Student lStudent =
                new Student(
                        lFirstName,
                        lLastName,
                        lCourse,
                        lGrade
                );

        File lFile =
                new File("grades.csv");

        try
        {
            boolean lFileExists =
                    lFile.exists();

            FileWriter lWriter =
                    new FileWriter(
                            lFile,
                            true
                    );

            /*
             * Write header row.
             */
            if (!lFileExists)
            {
                lWriter.write(
                        "firstName,lastName,course,grade\n");
            }

            /*
             * Write student data.
             */
            lWriter.write(
                    lStudent.getFirstName()
                            + ","
                            + lStudent.getLastName()
                            + ","
                            + lStudent.getCourse()
                            + ","
                            + lStudent.getGrade()
                            + "\n"
            );

            lWriter.close();

            showAlert(
                    Alert.AlertType.INFORMATION,
                    "Save Successful",
                    "Grade entry saved successfully."
            );
        }
        catch (IOException exception)
        {
            showAlert(
                    Alert.AlertType.ERROR,
                    "File Error",
                    "Error saving grades.csv."
            );
        }
    }

    /*
     * Displays saved grades.
     */
    private void viewGrades()
    {
        gResultsArea.clear();

        File lFile =
                new File("grades.csv");

        /*
         * Verify file exists.
         */
        if (!lFile.exists())
        {
            gResultsArea.setText(
                    "No grade records found."
            );

            return;
        }

        try
        {
            BufferedReader lReader =
                    new BufferedReader(
                            new FileReader(lFile)
                    );

            String lLine;

            /*
             * Skip header row.
             */
            lReader.readLine();

            while ((lLine =
                    lReader.readLine()) != null)
            {
                String[] lData =
                        lLine.split(",");

                Student lStudent =
                        new Student(
                                lData[0],
                                lData[1],
                                lData[2],
                                lData[3]
                        );

                /*
                 * Display student information.
                 */
                gResultsArea.appendText(
                        lStudent.toString()
                                + "\n"
                );
            }

            lReader.close();
        }
        catch (IOException exception)
        {
            gResultsArea.setText(
                    "Error reading grades.csv."
            );
        }
    }

    /*
     * Clears all form fields.
     */
    private void clearForm()
    {
        gFirstNameField.clear();

        gLastNameField.clear();

        gCourseField.clear();

        gGradeComboBox.setValue("A");
    }

    /*
     * Displays alert messages.
     *
     * @param alertType Alert type.
     * @param title Alert title.
     * @param message Alert message.
     */
    private void showAlert(
            Alert.AlertType alertType,
            String title,
            String message)
    {
        Alert lAlert =
                new Alert(alertType);

        lAlert.setTitle(title);

        lAlert.setHeaderText(null);

        lAlert.setContentText(message);

        lAlert.showAndWait();
    }
}