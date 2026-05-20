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

/*
 * The BalrajGradeBookApp class creates
 * the JavaFX user interface for the
 * Grade Book application.
 */
public class BalrajGradeBookApp extends Application
{
    // Global variables
    private TextField gUsernameField;
    private PasswordField gPasswordField;

    private TextField gFirstNameField;
    private TextField gLastNameField;
    private TextField gCourseField;

    private ComboBox<String> gGradeComboBox;

    private Button gLoginButton;
    private Button gSaveButton;
    private Button gClearButton;
    private Button gViewButton;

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
     * Creates the JavaFX application window.
     *
     * @param primaryStage Main application stage.
     */
    @Override
    public void start(Stage primaryStage)
    {
        /*
         * Main layout container.
         */
        VBox lMainLayout = new VBox(20);

        lMainLayout.setPadding(new Insets(20));

        lMainLayout.setAlignment(Pos.TOP_CENTER);

        /*
         * Improve readability and accessibility.
         */
        lMainLayout.setStyle(
                "-fx-font-size: 14px;"
        );

        /*
         * Application title.
         */
        Label lApplicationTitle =
                new Label("Grade Book Application");

        lApplicationTitle.setStyle(
                "-fx-font-size: 24px;"
                + "-fx-font-weight: bold;"
        );

        /*
         * LOGIN SECTION
         */
        Label lLoginTitle =
                new Label("Login");

        lLoginTitle.setStyle(
                "-fx-font-size: 18px;"
                + "-fx-font-weight: bold;"
        );

        /*
         * Login form layout.
         */
        GridPane lLoginPane =
                new GridPane();

        lLoginPane.setHgap(10);

        lLoginPane.setVgap(10);

        lLoginPane.setAlignment(Pos.CENTER);

        // Login labels
        Label lUsernameLabel =
                new Label("Username:");

        Label lPasswordLabel =
                new Label("Password:");

        // Login fields
        gUsernameField =
                new TextField();

        gPasswordField =
                new PasswordField();

        // Login button
        gLoginButton =
                new Button("Login");

        /*
         * Add login components.
         */
        lLoginPane.add(lUsernameLabel, 0, 0);

        lLoginPane.add(gUsernameField, 1, 0);

        lLoginPane.add(lPasswordLabel, 0, 1);

        lLoginPane.add(gPasswordField, 1, 1);

        lLoginPane.add(gLoginButton, 1, 2);

        /*
         * GRADE BOOK SECTION
         */
        Label lGradeBookTitle =
                new Label("Grade Book Form");

        lGradeBookTitle.setStyle(
                "-fx-font-size: 18px;"
                + "-fx-font-weight: bold;"
        );

        /*
         * Grade book form layout.
         */
        GridPane lFormPane =
                new GridPane();

        lFormPane.setHgap(10);

        lFormPane.setVgap(10);

        lFormPane.setAlignment(Pos.CENTER);

        lFormPane.setPadding(
                new Insets(10)
        );

        // Form labels
        Label lFirstNameLabel =
                new Label("First Name:");

        Label lLastNameLabel =
                new Label("Last Name:");

        Label lCourseLabel =
                new Label("Course:");

        Label lGradeLabel =
                new Label("Grade:");

        // Form text fields
        gFirstNameField =
                new TextField();

        gLastNameField =
                new TextField();

        gCourseField =
                new TextField();

        /*
         * ComboBox for grades A-F.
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
        lFormPane.add(lFirstNameLabel, 0, 0);

        lFormPane.add(gFirstNameField, 1, 0);

        lFormPane.add(lLastNameLabel, 0, 1);

        lFormPane.add(gLastNameField, 1, 1);

        lFormPane.add(lCourseLabel, 0, 2);

        lFormPane.add(gCourseField, 1, 2);

        lFormPane.add(lGradeLabel, 0, 3);

        lFormPane.add(gGradeComboBox, 1, 3);

        /*
         * BUTTON SECTION
         */
        HBox lButtonPane =
                new HBox(15);

        lButtonPane.setAlignment(Pos.CENTER);

        // Buttons
        gSaveButton =
                new Button("Save Grade");

        gClearButton =
                new Button("Clear Form");

        gViewButton =
                new Button("View Grades");

        /*
         * Add buttons to layout.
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

        gResultsArea.setPrefHeight(220);

        gResultsArea.setPrefWidth(500);

        /*
         * Results area is read-only.
         */
        gResultsArea.setEditable(false);

        /*
         * Improve text readability.
         */
        gResultsArea.setWrapText(true);

        /*
         * Add all sections to main layout.
         */
        lMainLayout.getChildren().addAll(
                lApplicationTitle,
                lLoginTitle,
                lLoginPane,
                lGradeBookTitle,
                lFormPane,
                lButtonPane,
                lResultsLabel,
                gResultsArea
        );

        /*
         * Create application scene.
         */
        Scene lScene =
                new Scene(
                        lMainLayout,
                        700,
                        650
                );

        /*
         * Configure application window.
         */
        primaryStage.setTitle(
                "Grade Book Application"
        );

        primaryStage.setScene(lScene);

        primaryStage.show();
    }
}