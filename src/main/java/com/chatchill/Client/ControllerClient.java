package com.chatchill.Client;

import com.chatchill.Admin.Product;
import com.chatchill.alertMessage;
import com.chatchill.data;
import com.chatchill.database;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.*;
import java.util.stream.Collectors;
public class ControllerClient implements Initializable {
    @FXML
    private Button delBtn;

    @FXML
    private ImageView del_image;
    @FXML
    private ImageView add_image;
    @FXML
    private Button playbtn;
    @FXML
    private Label playTime;
    @FXML
    private  Label playTime11;

    @FXML
    private GridPane gril_hothit;

    @FXML
    private AnchorPane hithot;

    @FXML
    private Pane dashboard;
    @FXML
    private Button hothitBtn;

    @FXML
    private Pane searchform;

    @FXML
    private Button lognout;
    @FXML
    private GridPane menu_gridPane;
    @FXML
    private ImageView musicImage;
    @FXML
    private Label nameartist;
    @FXML
    private Label namemusic;
    @FXML
    private Slider slider;
    @FXML
    private ImageView stop;
    @FXML
    private ImageView play;
    @FXML
    private ImageView play1;
    @FXML
    private ImageView stop1;
    @FXML
    private TextField search;
    @FXML
    private VBox searchContainer;
    private ObservableList<Product> cardListData1 = FXCollections.observableArrayList();
    private ObservableList<Product> cardListData = FXCollections.observableArrayList();

    private Product currentProduct;
    private MediaPlayer mediaPlayer;
    private Media media;
    @FXML
    private Label hearlb;
    @FXML
    private ScrollPane scrollmenu;
    @FXML
    private Label Username;
    @FXML
    private AnchorPane controller;
    @FXML
    private GridPane dash_gridPane;
    @FXML
    private Button chatBtn;
    @FXML
    private Button homeBtn;

    @FXML
    private Button playsitBtn;

    @FXML
    private Button searchBtn;

    private ObservableList<Product> searchData = FXCollections.observableArrayList();
    @FXML
    private GridPane searchSuggestionsGridPane;
    @FXML
    private ScrollPane scrollmenu1;
    @FXML
    private StackPane stackSearch;
    @FXML
    private ImageView emkothe;
    alertMessage alert = new alertMessage();
    private static ControllerClient instance;

    public ControllerClient() {
        instance = this;
    }

    public static ControllerClient getInstance() {
        return instance;
    }


    private void addSearchSuggestionCard(Product product, int row, int col) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Client/cardDB1.fxml"));
            AnchorPane cardPane = loader.load();
            cardDB cardController = loader.getController();
            cardController.setData(product, false);

            cardPane.setOnMouseClicked(event -> {
                handleSearchSuggestionCardClick(cardController.getProduct());
            });

            menu_gridPane.add(cardPane, col++, row);
            menu_gridPane.setMargin(cardPane, new Insets(10));

            searchSuggestionsGridPane.add(cardPane, col, row);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    private void handleSearchSuggestionCardClick(Product product) {
        if (product != null) {
            System.out.println("Image clicked, playing music from: " + product.getLinkmusic());
            setChosenMusic(product);
        }
    }


    private void showSearchSuggestions(String query) {
        searchSuggestionsGridPane.getChildren().clear();

        if (!query.isEmpty()) {
            List<Product> filteredData = clientGetData(query);

            int count = Math.min(filteredData.size(), 5);


            int maxColumns = 3;


            int numRows = (int) Math.ceil((double) count / maxColumns);


            for (int i = 0; i < maxColumns; i++) {
                ColumnConstraints colConst = new ColumnConstraints();
                colConst.setPercentWidth(250);
                searchSuggestionsGridPane.getColumnConstraints().add(colConst);
            }


            int cardIndex = 0;
            for (int row = 0; row < numRows; row++) {
                for (int col = 0; col < maxColumns; col++) {
                    if (cardIndex >= count) {
                        break;
                    }
                    Product product = filteredData.get(cardIndex);
                    addSearchSuggestionCard(product, row, col);
                    cardIndex++;
                }
            }


            searchContainer.setVisible(true);
            menu_gridPane.setVisible(false);
            hearlb.setVisible(false);
            scrollmenu.setVisible(false);

            searchSuggestionsGridPane.setVisible(true);
            scrollmenu1.setVisible(true);
        } else {
            searchContainer.setVisible(false);
            menu_gridPane.setVisible(true);
            hearlb.setVisible(true);
            scrollmenu.setVisible(true);

            searchSuggestionsGridPane.setVisible(false);
            scrollmenu1.setVisible(false);
        }
    }

    public void menuDisplayCard(List<Product> products, boolean isInPlaylist) {
        cardListData.clear();
        cardListData.addAll(products);

        int row = 0;
        int column = 0;

        dash_gridPane.getChildren().clear();
        dash_gridPane.getRowConstraints().clear();
        dash_gridPane.getColumnConstraints().clear();

        for (int q = 0; q < cardListData.size(); q++) {

            try {
                final int index = q;

                FXMLLoader load = new FXMLLoader();
                load.setLocation(getClass().getResource("/Client/cardDB1.fxml"));
                AnchorPane pane = load.load();
                cardDB cardC = load.getController();
                cardC.setData(cardListData.get(q), isInPlaylist);
                pane.setOnMouseClicked(event -> setChosenMusic(cardListData.get(index)));

                if (column == 4) {
                    column = 0;
                    row += 1;
                }

                dash_gridPane.add(pane, column++, row);
                dash_gridPane.setMargin(pane, new Insets(10));

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }


    private ObservableList<Product> clientGetData(String query) {
        ObservableList<Product> listData = FXCollections.observableArrayList();
        String sql = "SELECT * FROM product1";
        Connection connect = database.connectionDb();

        try {
            PreparedStatement prepare = connect.prepareStatement(sql);
            ResultSet result = prepare.executeQuery();
            Product product;
            while (result.next()) {
                product = new Product(
                        result.getInt("id"),
                        result.getString("prod_id"),
                        result.getString("prod_name"),
                        result.getString("prod_artist"),
                        result.getString("prod_composed"),
                        result.getString("prod_producter"),
                        result.getString("linkmusic"),
                        result.getString("image"),
                        result.getDate("date")
                );
                listData.add(product);
            }
            result.close();
            prepare.close();
            connect.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
        if (query != null && !query.trim().isEmpty()) {
            String lowerCaseQuery = query.toLowerCase();
            listData = listData.stream()
                    .filter(product -> product.getMusicname().toLowerCase().contains(lowerCaseQuery) ||
                            product.getMusicartist().toLowerCase().contains(lowerCaseQuery))
                    .collect(Collectors.toCollection(FXCollections::observableArrayList));
        }
        return listData;
    }

    public void menuDisplayCard1(List<Product> products, boolean isInPlaylist) {
        cardListData1.clear();
        cardListData1.addAll(products);

        int row = 0;
        int column = 0;

        menu_gridPane.getChildren().clear();
        menu_gridPane.getRowConstraints().clear();
        menu_gridPane.getColumnConstraints().clear();

        for (int q = 0; q < cardListData1.size(); q++) {

            try {
                FXMLLoader load = new FXMLLoader();
                load.setLocation(getClass().getResource("/Client/cardDB1.fxml"));
                AnchorPane pane = load.load();
                cardDB cardC = load.getController();
                cardC.setData(cardListData1.get(q), isInPlaylist);

                if (column == 4) {
                    column = 0;
                    row += 1;
                }

                menu_gridPane.add(pane, column++, row);
                menu_gridPane.setMargin(pane, new Insets(10));

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

    }


    private ObservableList<Product> clientGetData1(String query) {
        ObservableList<Product> listData = FXCollections.observableArrayList();
        String sql = "SELECT * FROM product2";
        Connection connect = database.connectionDb();

        try {
            PreparedStatement prepare = connect.prepareStatement(sql);
            ResultSet result = prepare.executeQuery();
            Product product;
            while (result.next()) {
                product = new Product(
                        result.getInt("id"),
                        result.getString("prod_id1"),
                        result.getString("prod_name1"),
                        result.getString("prod_artist1"),
                        result.getString("prod_composed1"),
                        result.getString("prod_producter1"),
                        result.getString("linkmusic1"),
                        result.getString("image1"),
                        result.getDate("date1")
                );
                listData.add(product);
            }
            result.close();
            prepare.close();
            connect.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
        if (query != null && !query.trim().isEmpty()) {
            String lowerCaseQuery = query.toLowerCase();
            listData = listData.stream()
                    .filter(product -> product.getMusicname().toLowerCase().contains(lowerCaseQuery) ||
                            product.getMusicartist().toLowerCase().contains(lowerCaseQuery))
                    .collect(Collectors.toCollection(FXCollections::observableArrayList));
        }
        return listData;
    }

    private void setChosenMusic(Product product) {
        if (product != null) {
            currentProduct = product;
            namemusic.setText(product.getMusicname());
            nameartist.setText(product.getMusicartist());
            String path = "file:" + product.getImage();
            Image image = new Image(path, 264, 261, false, true);

            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("play music");
            alert.setHeaderText(null);
            alert.setContentText("Are you want listen to music");

            Optional<ButtonType> result = alert.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {


                if (mediaPlayer != null) {
                    mediaPlayer.stop();
                }
                musicImage.setImage(image);

                playMusic(product.getLinkmusic());
                beginTimer();
            }
        }
    }

    private int SongNumber;

    private void playMusic(String musicLink) {

        if (musicLink == null || musicLink.trim().isEmpty()) {
            alert.errorMessage("Invalid music link");
            return;
        }

        try {
            URI uri;
            if (musicLink.startsWith("http://") || musicLink.startsWith("https://")) {
                uri = new URI(musicLink);
            } else {
                uri = Paths.get(musicLink).toUri();
            }

            if (mediaPlayer != null) {
                mediaPlayer.stop();
                play.setVisible(true);
                stop.setVisible(false);
                emkothe.setVisible(false);
            }

            media = new Media(uri.toString());
            mediaPlayer = new MediaPlayer(media);

            mediaPlayer.setOnPlaying(() -> {
                play.setVisible(false);
                stop.setVisible(true);
                emkothe.setVisible(false);
            });

            mediaPlayer.setOnEndOfMedia(() -> {
                stop.setVisible(false);
                play.setVisible(true);
                emkothe.setVisible(false);
            });

            mediaPlayer.play();
        } catch (Exception e) {
            e.printStackTrace();
        }
        slider.valueProperty().addListener((observableValue, number, t1) -> mediaPlayer.setVolume(slider.getValue() * 0.01));
        beginTimer();
        progressBar.getStyleClass().add("progress-bar");
        progressBar.setStyle("-fx-accent: cyan;");
    }

    private Duration currentDuration;

    public void pasusemussic(javafx.scene.input.MouseEvent mouseEvent) {
        if (mediaPlayer != null) {
            if (mediaPlayer.getStatus() == MediaPlayer.Status.STOPPED) {

                mediaPlayer.play();
                mediaPlayer.seek(currentDuration);
                play.setVisible(false);
                stop.setVisible(true);
                beginTimer();
            } else {

                mediaPlayer.pause();
                play.setVisible(true);
                stop.setVisible(false);
                cancelTimer();

                currentDuration = mediaPlayer.getCurrentTime();
            }
        }
    }

    @FXML
    private void broadcastagain(javafx.scene.input.MouseEvent mouseEvent) {
        if (mediaPlayer != null) {
            if (mediaPlayer.getStatus() == MediaPlayer.Status.PAUSED) {

                mediaPlayer.play();
                mediaPlayer.seek(currentDuration);
            } else {
                if (currentProduct != null && currentProduct.getLinkmusic() != null && !currentProduct.getLinkmusic().trim().isEmpty()) {
                    playMusic(currentProduct.getLinkmusic());
                } else {

                    alert.errorMessage("Invalid music link");
                }
            }
        }
    }

    private int[] speeds = {25, 50, 75, 100, 125, 150, 175, 200};
    @FXML
    private ImageView reset;

    @FXML
    private void resetMedia(javafx.scene.input.MouseEvent mouseEvent) {

        mediaPlayer.seek(Duration.seconds(0.0));
    }

    @FXML
    private ComboBox<String> speekbox;

    @FXML
    private void changeSpeed(javafx.scene.input.MouseEvent mouseEvent) {
        for (int i = 0; i < speeds.length; i++) {
            speekbox.getItems().add((speeds[i]) + "%");
        }
        ;
        String selectedSpeed = speekbox.getValue();
        if (selectedSpeed != null) {
            alert.successMessage("Are change speed?");
            mediaPlayer.setRate(Integer.parseInt(selectedSpeed.substring(0, speekbox.getValue().length() - 1)) * 0.01);
            speekbox.getItems().clear();

        }
    }

    @FXML
    private ProgressBar progressBar;
    private Timer timer;
    private TimerTask task;
    private boolean running;

    private void beginTimer() {
        timer = new Timer();
        task = new TimerTask() {
            @Override
            public void run() {
                Platform.runLater(() -> {
                    if (mediaPlayer != null && media != null && media.getDuration() != null) {
                        running = true;
                        double current = mediaPlayer.getCurrentTime().toSeconds();
                        double end = media.getDuration().toSeconds();
                        double progress = current / end;

                        Duration currentTime = mediaPlayer.getCurrentTime();
                        Duration totalTime = media.getDuration();
                        Duration remainingTime = totalTime.subtract(currentTime);
                        progressBar.setProgress(progress);


                        playTime.setText(formatDuration(currentTime));

                        playTime11.setText(formatDuration(remainingTime));

                        if (progress >= 1.0) {
                            cancelTimer();
                        }
                    } else {
                        System.out.println("Media is not initialized or duration is not available.");
                    }
                });
            }
        };
        timer.scheduleAtFixedRate(task, 1000, 1000);
    }
    private String formatDuration(Duration duration) {
        int minutes = (int) duration.toMinutes();
        int seconds = (int) duration.toSeconds() % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }

    public void cancelTimer() {
        running = false;
        timer.cancel();
    }
    @FXML
    private void switchForm(ActionEvent event) {
        if (event.getSource() == homeBtn) {
            dashboard.setVisible(true);
            hithot.setVisible(false);
            stackSearch.setVisible(false);
            searchform.setVisible(false);


            List<Product> products = clientGetData(null);
            menuDisplayCard(products, false);
        } else if (event.getSource() == searchBtn) {
            dashboard.setVisible(false);
            searchform.setVisible(true);
            stackSearch.setVisible(true);
            hithot.setVisible(false);

            List<Product> products1 = clientGetData1(null);
            menuDisplayCard1(products1, false);

        } else if (event.getSource() == playsitBtn) {
            dashboard.setVisible(false);
            searchform.setVisible(false);
            stackSearch.setVisible(false);
            hithot.setVisible(true);

        }
    }

    public void lognout() {
        try {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Error Message");
            alert.setHeaderText(null);
            alert.setContentText("Are you sure you want to logout?");

            Optional<ButtonType> option = alert.showAndWait();

            if (option.isPresent() && option.get().equals(ButtonType.OK)) {
                lognout.getScene().getWindow().hide();
                Parent root = FXMLLoader.load(getClass().getResource("/Login/signup.fxml"));
                Stage stage = new Stage();
                Scene scene = new Scene(root);
                stage.setTitle("Sign up ");
                stage.setScene(scene);
                stage.show();
                if (mediaPlayer != null) {
                    mediaPlayer.stop();
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void hothitbtn(ActionEvent event) {
        if (event.getSource() == hothitBtn) {
            hithot.setVisible(true);
            searchform.setVisible(false);
            dashboard.setVisible(false);
        }
    }

    public void displayUsername() {
        String user = data.username;
        user = user.substring(0, 1).toUpperCase() + user.substring(1);
        Username.setText(user);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        displayUsername();

        List<Product> products = clientGetData(null);
        List<Product> products1 = clientGetData1(null);
        menuDisplayCard(products, false);
        menuDisplayCard1(products1, false);

        ObservableList<Product> playlist = loadPlaylistFromDatabase();
        playlistData.addAll(playlist);
        updatePlaylistView();


        search.textProperty().addListener((observable, oldValue, newValue) -> {
            showSearchSuggestions(newValue);
        });


        progressBar.getStyleClass().add("progress-bar");


        search.textProperty().addListener((observable, oldValue, newValue) -> {
            showSearchSuggestions(newValue);
        });

    }


    public void addToPlaylist(Product product) {
        if (!playlistData.contains(product)) {
            playlistData.add(product);
            updatePlaylistView();
            saveToDatabase(product);
        }
    }


    private ObservableList<Product> playlistData = FXCollections.observableArrayList();

    private void updatePlaylistView() {
        gril_hothit.getChildren().clear();
        int row = 0;
        int column = 0;

        for (int q = 0; q < playlistData.size(); q++) {
            try {
                FXMLLoader playlistLoader = new FXMLLoader();
                playlistLoader.setLocation(getClass().getResource("/Client/cardDB1.fxml"));
                AnchorPane playlistPane = playlistLoader.load();
                cardDB playlistCardC = playlistLoader.getController();
                playlistCardC.setData(playlistData.get(q), false);
                int finalQ = q;
                playlistPane.setOnMouseClicked(event -> setChosenMusic(playlistData.get(finalQ)));

                if (column == 4) {
                    column = 0;
                    row++;
                }

                gril_hothit.add(playlistPane, column, row);
                GridPane.setMargin(playlistPane, new Insets(10));
                column++;
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    private void saveToDatabase(Product product) {
        String sql = "INSERT INTO playlist (prod_id, prod_name, prod_artist, prod_composed, prod_producter, linkmusic, image, date, username) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            Connection connect = database.connectionDb();
            PreparedStatement prepare = connect.prepareStatement(sql);
            prepare.setString(1, product.getMusicid());
            prepare.setString(2, product.getMusicname());
            prepare.setString(3, product.getMusicartist());
            prepare.setString(4, product.getMusiccomposed());
            prepare.setString(5, product.getMusicproducter());
            prepare.setString(6, product.getLinkmusic());
            prepare.setString(7, product.getImage());
            prepare.setDate(8, new java.sql.Date(product.getDate().getTime()));
            prepare.setString(9, data.username);
            prepare.executeUpdate();
            prepare.close();
            connect.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ObservableList<Product> loadPlaylistFromDatabase() {
        ObservableList<Product> playlist = FXCollections.observableArrayList();
        String sql = "SELECT * FROM playlist WHERE username = ?";
        Connection connect = database.connectionDb();

        try {
            PreparedStatement prepare = connect.prepareStatement(sql);
            prepare.setString(1, data.username);
            ResultSet result = prepare.executeQuery();
            while (result.next()) {
                Product product = new Product(
                        result.getInt("id"),
                        result.getString("prod_id"),
                        result.getString("prod_name"),
                        result.getString("prod_artist"),
                        result.getString("prod_composed"),
                        result.getString("prod_producter"),
                        result.getString("linkmusic"),
                        result.getString("image"),
                        result.getDate("date")
                );
                playlist.add(product);
            }
            result.close();
            prepare.close();
            connect.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return playlist;
    }

}
