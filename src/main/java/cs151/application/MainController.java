package cs151.application;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;

import javafx.scene.control.TextField;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.beans.property.SimpleStringProperty;

public class MainController {
    @FXML private Label popUp;
    @FXML private Label popUp2;
    @FXML private TextField nameField;
    @FXML private TextField languageField;
    @FXML private TableView<String> tableView;
    @FXML private TableColumn<String, String> programmingLang;

    private static final ObservableList<String> LANGS = FXCollections.observableArrayList();
    @FXML
    private void initialize() {
        if (tableView != null && programmingLang != null) {
            programmingLang.setCellValueFactory(data -> new SimpleStringProperty(data.getValue()));
            tableView.setItems(LANGS);
        }
    }

    @FXML
    protected void onHelloButtonClick() {
        if (popUp != null) popUp.setText("Welcome to KnowledgeTrack Homepage!");
    }

    //navigates to profile
    @FXML
    protected void onNavigateButtonClick(ActionEvent event) {
        try {
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(
                    FXMLLoader.load(getClass().getResource("/cs151/application/programming_languages.fxml")),
                    640, 420
            );
            stage.setTitle("Define Programming Languages");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //navigates to homepage
    @FXML
    private void goBackToHome(ActionEvent event) {
        try {
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(
                    FXMLLoader.load(getClass().getResource("/cs151/application/hello-view.fxml")),
                    320, 240
            );
            stage.setTitle("KnowledgeTrack Home");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //navigates to saved languages table
    @FXML
    protected void programmingLanguagesTable(ActionEvent event){
        try {
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(
                    FXMLLoader.load(getClass().getResource("/cs151/application/program_table.fxml")),
                    400, 300
            );
            stage.setTitle("View Saved Languages");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void onSave() {
        if (languageField != null) {
            String lang = languageField.getText();
            if (lang != null) {
                lang = lang.trim();
                if (!lang.isEmpty() && !LANGS.contains(lang)) {
                    LANGS.add(lang);
                }
                languageField.clear();
            }
        }
    }
}