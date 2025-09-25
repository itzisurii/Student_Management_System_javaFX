package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class StudentLoginController {

    @FXML
    private PasswordField txtPassword;

    @FXML
    private TextField txtUsername;

    Stage s1 = new Stage();

    @FXML
    void btnLoginOnAction(ActionEvent event) {
        try {
            s1.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/student_management_system.fxml"))));
            s1.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
