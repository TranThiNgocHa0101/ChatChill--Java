package com.chatchill.Client;

import com.chatchill.Admin.Product;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;

import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;

public class cardDB implements Initializable {

    @FXML
    private ImageView add_image;
    @FXML
    private Button playbtn;

    @FXML
    private AnchorPane cardPane;

    @FXML
    private ImageView Song_image;

    @FXML
    private Label Song_mainA;

    @FXML
    private Label Song_name;
    @FXML
    private ImageView play1;
    @FXML
    private ImageView stop1;

    private Product product;
    @FXML
    private Button addToPlaylistBTN;

    // Thêm thuộc tính để xác định ngữ cảnh
    private boolean isInPlaylist;

    public void setData(Product product, boolean isInPlaylist) {
        this.product = product;
        this.isInPlaylist = isInPlaylist;
        Song_name.setText(product.getMusicname());
        Song_mainA.setText(product.getMusicartist());

        String path = "file:" + product.getImage();
        Image image = new Image(path, 220, 153, false, true);
        Song_image.setImage(image);

        // Xác định hiển thị nút dựa trên ngữ cảnh
        addToPlaylistBTN.setVisible(!isInPlaylist);

        //Song_run.setOnMouseClicked(event -> handlePlayButtonClick());
    }

    @FXML
    private void handlePlayButtonClick() {
        if (product != null) {
            System.out.println("Image clicked, playing music from: " + product.getLinkmusic());
        }
    }

    private Alert alert;

    private void handleAddToPlaylist() {
        ControllerClient controllerClient = ControllerClient.getInstance();
        if (controllerClient != null) {

            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Add to playlist");
            alert.setHeaderText(null);
            alert.setContentText("Are you want add to playlist");

            Optional<ButtonType> result = alert.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {

                controllerClient.addToPlaylist(product);
            }
        }
    }


    @FXML
    private void handlePlayButtonClick1() {
        if (product != null && product.getLinkmusic() != null && !product.getLinkmusic().trim().isEmpty()) {
            playMusicFromCard(product.getLinkmusic());
        } else {
            showAlert("Invalid music link", Alert.AlertType.ERROR);
        }
    }

    private void playMusicFromCard(String musicLink) {
        if (musicLink == null || musicLink.trim().isEmpty()) {
            showAlert("Invalid music link", Alert.AlertType.ERROR);
            return;
        }

        try {
            // Play music logic here
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Error playing music", Alert.AlertType.ERROR);
        }
    }

    private void showAlert(String message, Alert.AlertType alertType) {
        Alert alert = new Alert(alertType);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public AnchorPane getCardPane() {
        return cardPane;
    }

    public Product getProduct() {
        return product;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        addToPlaylistBTN.setOnAction(event -> handleAddToPlaylist());
    }
}
