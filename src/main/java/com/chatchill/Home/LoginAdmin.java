package com.chatchill.Home;

import com.chatchill.alertMessage;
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
import java.security.SecureRandom;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.regex.Pattern;


public class LoginAdmin implements Initializable {
    @FXML
    private Button Back2A;

    @FXML
    private Button Backbtn1A;

    @FXML
    private PasswordField Confirm_SignUpA;

    @FXML
    private TextField Email_SignUpA;

    @FXML
    private AnchorPane ForgotFomA;

    @FXML
    private Hyperlink Forgot_signinA;

    @FXML
    private TextField ID_ForgotA;

    @FXML
    private TextField ID_SignUpA;

    @FXML
    private TextField ID_signin;

    @FXML
    private AnchorPane PassFormA;

    @FXML
    private PasswordField Pass_SignUpA;

    @FXML
    private Button Proceedbtn1A;

    @FXML
    private Button Proceedbtn2A;

    @FXML
    private AnchorPane SignUpFormA;

    @FXML
    private Button SigninbtnA;

    @FXML
    private Button SignupbtnA;

    @FXML
    private TextField Username_SignUpA;

    @FXML
    private TextField Username_signinA;

    @FXML
    private PasswordField confirm_PassA;

    @FXML
    private Button createbtnA;

    @FXML
    private AnchorPane loginFormA;

    @FXML
    private Button loginbtnA;

    @FXML
    private PasswordField pass_PassA;

    @FXML
    private PasswordField pass_signinA;

    @FXML
    private ComboBox<String> select_signinA;

    @FXML
    private CheckBox showPassA;

    @FXML
    private TextField showPass_signinA;

    @FXML
    private TextField username_ForgotA;

    private Connection connection;
    private PreparedStatement prepare;
    private ResultSet result;
    public void LoginBtn() {
        alertMessage alert = new alertMessage();
        if(ID_signin.getText().isEmpty() || Username_signinA.getText().isEmpty() || pass_signinA.getText().isEmpty()) {
            alert.errorMessage("Incorrect ID/Username/Password");
        }
        else {
            String selectData = "SELECT admin_id, username, password FROM admin WHERE " + "admin_id = ? and username = ? and password = ?";
            connection = database.connectionDb();

            if(showPassA.isSelected()) {
                pass_signinA.setText(showPass_signinA.getText());
            } else {
                showPass_signinA.setText(pass_signinA.getText());
            }
            try{
                prepare = connection.prepareStatement(selectData);
                prepare.setString(1, ID_signin.getText());
                prepare.setString(2, Username_signinA.getText());
                prepare.setString(3, pass_signinA.getText());

                result = prepare.executeQuery();
                if(result.next()) {

                    alert.successMessage("Successfully Login!");

                    Parent root = FXMLLoader.load(getClass().getResource("/Admin/admin.fxml"));
                    Stage stage = new Stage();
                    Scene scene = new Scene(root);
                    stage.setScene(scene);
                    stage.show();
                }
                else {
                    alert.errorMessage("Incorrect ID/Username/Password");
                }
            }catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void ShowPass() {
        if(showPassA.isSelected()) {
            showPass_signinA.setText(pass_signinA.getText());
            showPass_signinA.setVisible(true);
            pass_signinA.setVisible(false);
        }
        else {
            pass_signinA.setText(showPass_signinA.getText());
            showPass_signinA.setVisible(false);
            pass_signinA.setVisible(true);
        }
    }

    public void forgotPassword() {
        alertMessage alert = new alertMessage();
        if(ID_ForgotA.getText().isEmpty() || username_ForgotA.getText().isEmpty()) {
            alert.errorMessage("Please fill all blank fields");
        } else {
            String checkData = "SELECT admin_id, username FROM admin " + "WHERE admin_id= ? AND username= ?";
            connection = database.connectionDb();

            try{
                prepare = connection.prepareStatement(checkData);
                prepare.setString(1, ID_ForgotA.getText());
                prepare.setString(2, username_ForgotA.getText());

                result = prepare.executeQuery();

                if(result.next()) {
                    SignUpFormA.setVisible(false);
                    loginFormA.setVisible(false);
                    ForgotFomA.setVisible(false);
                    PassFormA.setVisible(true);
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

        if(pass_PassA.getText().isEmpty() || confirm_PassA.getText().isEmpty()) {
            alert.errorMessage("Please fill all blank fields");
        } else if(!pass_PassA.getText().equals(confirm_PassA.getText())) {
            alert.errorMessage("Password does not match");
        } else if(pass_PassA.getText().length() < 8) {
            alert.errorMessage("Ivalid Password, at least 8 character needed");
        } else {
            String updateData = "UPDATE admin SET password = ?, update_date = ?"
                    + "WHERE username = '" + username_ForgotA.getText() + "'";
            connection = database.connectionDb();
            try {

                prepare = connection.prepareStatement(updateData);
                prepare.setString(1, pass_PassA.getText());
                Timestamp timestamp = new Timestamp(System.currentTimeMillis());
                prepare.setString(2, String.valueOf(timestamp));
                prepare.executeUpdate();
                alert.successMessage("Successfully changed Password");

                SignUpFormA.setVisible(false);
                loginFormA.setVisible(true);
                ForgotFomA.setVisible(false);
                PassFormA.setVisible(false);

                ID_signin.setText("");
                Username_signinA.setText("");
                pass_signinA.setText("");
               pass_signinA.setVisible(true);
                showPass_signinA.setVisible(false);
                showPassA.setSelected(false);

                pass_PassA.setText("");
                confirm_PassA.setText("");

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private String createID() {
        String prefix = "Admin";
        String specialChars = "!@#$%^&*()_-+=[]{}|;:,.<>?";
        String numbers = "0123456789";
        SecureRandom random = new SecureRandom();

        String adminID = "";

        adminID += prefix;
        char specialChar = specialChars.charAt(random.nextInt(specialChars.length()));
        adminID += specialChar;

        char number = numbers.charAt(random.nextInt(numbers.length()));
        adminID += number;

        if (!adminID.contains(prefix) || !adminID.matches(".*\\d.*") || !adminID.matches(".*[" + Pattern.quote(specialChars) + "].*")) {
            return null;
        }
        return adminID;
    }

        public void register() {
        alertMessage  alert = new alertMessage();

        if( Email_SignUpA.getText().isEmpty() || Username_SignUpA.getText().isEmpty()
            || Pass_SignUpA.getText().isEmpty() || Confirm_SignUpA.getText().isEmpty()) {
            alert.errorMessage("All fields are necessary to be filled");
        }
        else if(!Pass_SignUpA.getText().equals(Confirm_SignUpA.getText())) {
            alert.errorMessage("Password does not match");
        }
        else if(Pass_SignUpA.getText().length() < 8) {
            alert.errorMessage("Invalid Password, at least 8 character needed");
        }
        else {

            ID_SignUpA.setText(createID());
            if(ID_SignUpA.getText().isEmpty() || ID_SignUpA == null) {
                alert.errorMessage("Failed to generate Admin ID");
                return;
            }
            String checkUsername = "SELECT * FROM admin WHERE username = '" + Username_SignUpA.getText() + "'";
            connection = database.connectionDb();
            try {
                prepare = connection.prepareStatement(checkUsername);
                result = prepare.executeQuery();

                if(result.next()) {
                    alert.errorMessage(Username_SignUpA.getText() + " is already taken");
                }
                else {

                    String insertData = "INSERT INTO admin "
                            + "(admin_id, email, username, password, date, update_date)"
                            + "VALUE(?,?,?,?,?,?)";

                    prepare = connection.prepareStatement(insertData);
                    prepare.setString(1, ID_SignUpA.getText());
                    prepare.setString(2, Email_SignUpA.getText());
                    prepare.setString(3, Username_SignUpA.getText());
                    prepare.setString(4, Pass_SignUpA.getText());
                    Timestamp timestamp = new Timestamp(System.currentTimeMillis());
                    prepare.setTimestamp(5, timestamp);
                    prepare.setTimestamp(6, timestamp);

                    prepare.executeUpdate();

                    alert.successMessage("Registered Successfully. \n REMEMBER YOUR ID IS : " + ID_SignUpA.getText());
                    registerClearFields();

                    SignUpFormA.setVisible(false);
                    loginFormA.setVisible(true);
                }
            }catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    public void registerClearFields() {
        ID_SignUpA.setText("");
        Email_SignUpA.setText("");
        Username_SignUpA.setText("");
        Pass_SignUpA.setText("");
        Confirm_SignUpA.setText("");
    }
    public void switchFormLogin(ActionEvent event) {

        if(event.getSource() == SigninbtnA || event.getSource() == Backbtn1A) {
            SignUpFormA.setVisible(false);
            loginFormA.setVisible(true);
            ForgotFomA.setVisible(false);
            PassFormA.setVisible(false);
        } else if(event.getSource() == createbtnA) {
            SignUpFormA.setVisible(true);
            loginFormA.setVisible(false);
            ForgotFomA.setVisible(false);
            PassFormA.setVisible(false);
        } else if(event.getSource() == Forgot_signinA) {
            SignUpFormA.setVisible(false);
            loginFormA.setVisible(false);
            ForgotFomA.setVisible(true);
            PassFormA.setVisible(false);
        } else  if(event.getSource() == Back2A) {
            SignUpFormA.setVisible(false);
            loginFormA.setVisible(false);
            ForgotFomA.setVisible(true);
            PassFormA.setVisible(false);
        }
    }
    public void switchFormSelect(ActionEvent event) {
        try{
            Parent root = null;
            if(select_signinA.getSelectionModel().getSelectedItem().equals("Client")) {
                root = FXMLLoader.load(getClass().getResource("/Login/signup.fxml"));
            }
            else if(select_signinA.getSelectionModel().getSelectedItem().equals("Admin")) {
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
        List<String> ListU = new ArrayList<>();
        for(String data : users.users){
            ListU.add(data);
        }
        ObservableList listData = FXCollections.observableArrayList(ListU);
        select_signinA.setItems(listData);
    }
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        selectUser();
    }
}
