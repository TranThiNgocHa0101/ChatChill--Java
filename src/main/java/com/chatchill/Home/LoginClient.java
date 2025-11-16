package com.chatchill.Home;

import com.chatchill.alertMessage;
import com.chatchill.data;
import com.chatchill.database;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import static com.chatchill.data.username;

public class LoginClient implements Initializable {
    @FXML
    private Button Back2;

    @FXML
    private Button Backbtn1;

    @FXML
    private PasswordField Confirm_SignUp;

    @FXML
    private TextField Email_SignUp;

    @FXML
    private AnchorPane ForgotFom;

    @FXML
    private Hyperlink Forgot_signin;

    @FXML
    private AnchorPane PassForm;

    @FXML
    private PasswordField Pass_SignUp;

    @FXML
    private Button Proceedbtn1;

    @FXML
    private Button Proceedbtn2;

    @FXML
    private AnchorPane SignUpForm;

    @FXML
    private Button Signinbtn;

    @FXML
    private Button Signupbtn;

    @FXML
    private TextField Username_SignUp;

    @FXML
    private PasswordField confirm_Pass;

    @FXML
    private Button createbtn;

    @FXML
    private AnchorPane loginForm;

    @FXML
    private Button loginbtn;

    @FXML
    private PasswordField pass_Pass;

    @FXML
    private PasswordField pass_signin;

    @FXML
    private ComboBox<String> select_signin;

    @FXML
    private CheckBox showPass;

    @FXML
    private TextField showPass_signin;


    @FXML
    private TextField username_Forgot;

    @FXML
    private TextField username_signin;

    private Connection connection;
    private PreparedStatement prepare;
    private ResultSet result;

    public void LoginBtn() {
        alertMessage alert = new alertMessage();
        if(username_signin.getText().isEmpty() || pass_signin.getText().isEmpty()){
            alert.errorMessage("Incorrect Username/Password");
        }
        else {
            String selectData = "SELECT username, password FROM client WHERE "
                    + "username = ? and password = ? ";
            connection = database.connectionDb();
            if (showPass.isSelected()) {
                pass_signin.setText(showPass_signin.getText());
            } else {
                showPass_signin.setText(showPass.getText());
            }

            try {
                prepare = connection.prepareStatement(selectData);
                prepare.setString(1, username_signin.getText());
                prepare.setString(2, pass_signin.getText());

                result = prepare.executeQuery();
                if(result.next()) {
                    data.username = username_signin.getText();

                    alert.successMessage("Successfully Login!");

                    Parent root = FXMLLoader.load(getClass().getResource("/Client/client.fxml"));
                    Stage stage = new Stage();
                    Scene scene = new Scene(root);
                    stage.setScene(scene);
                    stage.show();
                }
                else {
                    alert.errorMessage("Incorrect Username/Password");

                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void ShowPass() {
        if(showPass.isSelected()) {
            showPass_signin.setText(pass_signin.getText());
            showPass_signin.setVisible(true);
            pass_signin.setVisible(false);
        }
        else {
            pass_signin.setText(showPass_signin.getText());
            showPass_signin.setVisible(false);
            pass_signin.setVisible(true);
        }
    }
    public void forgotPassword() {
        alertMessage alert = new alertMessage();
        if(username_Forgot.getText().isEmpty()) {
            alert.errorMessage("Please fill all blank fields");
        } else {
            String checkData = "SELECT  username FROM client " + "WHERE username = ?";
            connection = database.connectionDb();

            try {
                prepare = connection.prepareStatement(checkData);
                prepare.setString(1, username_Forgot.getText());
                result = prepare.executeQuery();

                if(result.next()) {
                    SignUpForm.setVisible(false);
                    loginForm.setVisible(false);
                    ForgotFom.setVisible(false);
                    PassForm.setVisible(true);
                } else {
                    alert.errorMessage("Incorrect information");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    public void changePassword() {
        alertMessage alert = new alertMessage();

        if(pass_Pass.getText().isEmpty() || confirm_Pass.getText().isEmpty()) {
            alert.errorMessage("Please fill all blank fields");
        } else if(!pass_Pass.getText().equals(confirm_Pass.getText())) {
            alert.errorMessage("Password does not match");
        } else if(pass_Pass.getText().length() < 8) {
            alert.errorMessage("Ivalid Password, at least 8 character needed");
        } else {
            String updateData = "UPDATE client SET password = ?, update_date = ?"
                    + "WHERE username = '" + username_Forgot.getText() + "'";
            connection = database.connectionDb();
            try {

                prepare = connection.prepareStatement(updateData);
                prepare.setString(1, pass_Pass.getText());
                Timestamp timestamp = new Timestamp(System.currentTimeMillis());
                prepare.setString(2, String.valueOf(timestamp));
                prepare.executeUpdate();
                alert.successMessage("Successfully changed Password");

                SignUpForm.setVisible(false);
                loginForm.setVisible(true);
                ForgotFom.setVisible(false);
                PassForm.setVisible(false);

                username_signin.setText("");
                pass_signin.setText("");
                pass_signin.setVisible(true);
                showPass_signin.setVisible(false);
                showPass.setSelected(false);

                pass_Pass.setText("");
                confirm_Pass.setText("");

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    public void regisster() {
        alertMessage alert = new alertMessage();

        if(Email_SignUp.getText().isEmpty() || Username_SignUp.getText().isEmpty()
                || Pass_SignUp.getText().isEmpty() || Confirm_SignUp.getText().isEmpty()){
            alert.errorMessage("All field are necessary to be filled");
        } else if (!Pass_SignUp.getText().equals(Confirm_SignUp.getText())) {
            alert.errorMessage("Password does not match");
        } else if (Pass_SignUp.getText().length() < 8) {
            alert.errorMessage("Invalid Password, at least 8 character needed");
        }
        else {

            String checkUsername = "SELECT * FROM client WHERE username = '" + Username_SignUp.getText() + "'";
            connection = database.connectionDb();

            try{
                prepare = connection.prepareStatement(checkUsername);
                result= prepare.executeQuery();

                if(result.next()) {
                    alert.errorMessage(Username_SignUp.getText() + " is already taken");
                }
                else {
                    String insertData = "INSERT INTO client "
                            + "(email, username, password, date, update_date)"
                            + "VALUE(?,?,?,?,?)";

                    prepare = connection.prepareStatement(insertData);
                    prepare.setString(1, Email_SignUp.getText());
                    prepare.setString(2, Username_SignUp.getText());
                    prepare.setString(3, Pass_SignUp.getText());
                    Timestamp timestamp = new Timestamp(System.currentTimeMillis());
                    prepare.setTimestamp(4, timestamp);
                    prepare.setTimestamp(5, timestamp);

                    prepare.executeUpdate();
                    alert.successMessage("Registered Successfully.");
                    registerClearFields();

                    SignUpForm.setVisible(false);
                    loginForm.setVisible(true);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }


    public void registerClearFields() {
        Email_SignUp.setText("");
        Username_SignUp.setText("");
        Pass_SignUp.setText("");
        Confirm_SignUp.setText("");
    }
    public void switchFormLogin(ActionEvent event) {

        if(event.getSource() == Signinbtn || event.getSource() == Backbtn1) {
            SignUpForm.setVisible(false);
            loginForm.setVisible(true);
            ForgotFom.setVisible(false);
            PassForm.setVisible(false);
        } else if(event.getSource() == createbtn) {
            SignUpForm.setVisible(true);
            loginForm.setVisible(false);
            ForgotFom.setVisible(false);
            PassForm.setVisible(false);
        }
        else if(event.getSource() == Forgot_signin) {
            SignUpForm.setVisible(false);
            loginForm.setVisible(false);
            ForgotFom.setVisible(true);
            PassForm.setVisible(false);
        }
        else if(event.getSource() == Back2) {
            SignUpForm.setVisible(false);
            loginForm.setVisible(false);
            ForgotFom.setVisible(true);
            PassForm.setVisible(false);
        }
    }
    public void switchFormSelect(ActionEvent event) {
        try{
            Parent root = null;
            if(select_signin.getSelectionModel().getSelectedItem().equals("Client")) {
                root = FXMLLoader.load(getClass().getResource("/Login/signup.fxml"));
            }
            else if(select_signin.getSelectionModel().getSelectedItem().equals("Admin")) {
                root = FXMLLoader.load(getClass().getResource("/Login/signupAdmin.fxml"));
            }
            Stage stage = new Stage();
            stage.setScene(new Scene(root));

            stage.show();
        }catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void selectUser() {
        List<String>  ListU = new ArrayList<>();
        for(String data : users.users){
           ListU.add(data);
        }
        ObservableList listData = FXCollections.observableArrayList(ListU);
        select_signin.setItems(listData);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        selectUser();
    }
}
