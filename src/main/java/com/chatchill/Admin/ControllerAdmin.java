package com.chatchill.Admin;
import com.chatchill.Client.cardDB;
import com.chatchill.data;
import com.chatchill.database;
import javafx.application.Platform;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.AreaChart;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;

import java.io.File;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.URL;
import java.sql.*;
import java.util.Date;
import java.util.Optional;
import java.util.ResourceBundle;

import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class ControllerAdmin implements Initializable {

    @FXML
    private TableColumn<Product, String> col_producer1;
    @FXML
    private Button Addbtn1;
    private Product product1;

    @FXML
    private Button Cleanbtn1;

    @FXML
    private TextField ComposedText1;

    @FXML
    private TextField IDText1;

    @FXML
    private TextField ProducerText1;


    @FXML
    private AnchorPane addSongForm1;

    @FXML
    private TextField astistText1;

    @FXML
    private Button butonadd1;

    @FXML
    private TableColumn<Product, String> col_Composed1;

    @FXML
    private TableColumn<Product, String> col_IDTable1;

    @FXML
    private TableColumn<Product, String> col_main_artist1;

    @FXML
    private TableColumn<Product, String> col_name1;

    @FXML
    private Button deletebtn1;

    @FXML
    private Button homeBtn;

    @FXML
    private TableView<Product> home_tableView1;

    @FXML
    private AnchorPane image1;

    @FXML
    private ImageView imageView1;

    @FXML
    private Button importLink1;

    @FXML
    private TextField linkMusic1;

    @FXML
    private TextField nameText1;

    @FXML
    private TableColumn<Product, String> col_producer;

    @FXML
    private Button Addbtn;
    private Product product;

    @FXML
    private Button Cleanbtn;

    @FXML
    private TextField ComposedText;

    @FXML
    private TextField IDText;

    @FXML
    private TextField ProducerText;

    @FXML
    private Button addBtn;

    @FXML
    private AnchorPane addSongForm;

    @FXML
    private TextField astistText;
    @FXML
    private TableView<Client> tableViewClient;
    @FXML
    private TableColumn<Client, String> username;
    @FXML
    private TableColumn<Client, String> id;

    @FXML
    private TableColumn<Client, java.sql.Date> date;
    private ObservableList<Client> menuCliewview;

    @FXML
    private Button butonadd;

    @FXML
    private TableColumn<Product, String> col_Composed;

    @FXML
    private TableColumn<Product, String> col_IDTable;

    @FXML
    private TableColumn<Product, String> col_main_artist;

    @FXML
    private TableColumn<Product, String> col_name;

    @FXML
    private AnchorPane dashboardForm;

    @FXML
    private Button deletebtn;


    @FXML
    private TableView<Product> home_tableView;

    @FXML
    private AnchorPane image;

    @FXML
    private ImageView imageView;

    @FXML
    private Button importLink;

    @FXML
    private TextField linkMusic;

    @FXML
    private TextField nameText;

    @FXML
    private Button searchBtn;

    private Connection connect;
    private PreparedStatement prepare;
    private Statement statement;
    private ResultSet result;
    private Image images;
    private Media media;
    private MediaPlayer mediaPlayer;
    @FXML
    private Button lognoutadmin;
    @FXML
    private TextField searchAdd;

    @FXML
    private TextField searchS;
    @FXML
    private AreaChart<?, ?> clientChar;
    @FXML
    private BarChart<?, ?> productChar;


    private void searchAdd(String keyword) {
        ObservableList<Product> filteredList = FXCollections.observableArrayList();

        for (Product prod : musiclistData) {

            if (prod.getMusicname().toLowerCase().contains(keyword.toLowerCase()) ||
                    prod.getMusicartist().toLowerCase().contains(keyword.toLowerCase())) {
                filteredList.add(prod);
            }
        }


        home_tableView.setItems(filteredList);

    }
    public  void dashboardIncommeChart(){
        clientChar.getData().clear();
        String sql = "SELECT date ,SUM(id)FROM client GROUP BY date ORDER BY TIMESTAMP(date)";
        connect=database.connectionDb();
        XYChart.Series charrt = new XYChart.Series();
        try{
            prepare=connect.prepareStatement(sql);
            result=prepare.executeQuery();

            while (result.next()){
                charrt.getData().add(new XYChart.Data<>(result.getString(1),result.getFloat(2)));

            }

            clientChar.getData().add(charrt);

        }catch (Exception e){
            e.printStackTrace();
        }
    }
    public  void dashboardCustomerChart(){
        productChar.getData().clear();
        String sql = "SELECT date, COUNT(id) FROM product1 GROUP BY date ORDER BY TIMESTAMP(date)";
        connect=database.connectionDb();
        XYChart.Series charrt = new XYChart.Series();
        try{
            prepare=connect.prepareStatement(sql);
            result=prepare.executeQuery();

            while (result.next()){
                charrt.getData().add(new XYChart.Data<>(result.getString(1),result.getFloat(2)));

            }

            productChar.getData().add(charrt);

        }catch (Exception e){
            e.printStackTrace();
        }

    }


    @FXML
    public ObservableList<Client>  menuGetclient() {
        ObservableList<Client> listData = FXCollections.observableArrayList();
        String sql = "SELECT * FROM client";
        connect = database.connectionDb();

        try {
            prepare = connect.prepareStatement(sql);

            result = prepare.executeQuery();
            Client client;
            while (result.next()) {
                client = new Client(
                        result.getInt("id"),
                        result.getString("email"),
                        result.getString("username"),
                        result.getString("password"),
                        result.getDate("date"),
                        result.getDate("update_date")
                );
                listData.add(client);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (result != null) result.close();
                if (prepare != null) prepare.close();
                if (connect != null) connect.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return listData;
    }
    public void tableshowclient() {

        menuCliewview = menuGetclient();
        id.setCellValueFactory(new PropertyValueFactory<>("id"));
        username.setCellValueFactory(new PropertyValueFactory<>("username"));
        date.setCellValueFactory(new PropertyValueFactory<>("date"));
        tableViewClient.setItems(menuCliewview);


    }

    private void searchS(String keyword) {
        ObservableList<Product> filteredList1 = FXCollections.observableArrayList();

        for (Product prod1 : musicListData1) {

            if (prod1.getMusicname().toLowerCase().contains(keyword.toLowerCase()) ||
                    prod1.getMusicartist().toLowerCase().contains(keyword.toLowerCase())) {
                filteredList1.add(prod1);
            }
        }


        home_tableView1.setItems(filteredList1);

    }
    public ObservableList<Product> musicdatalist1() {
        ObservableList<Product> listData = FXCollections.observableArrayList();
        String sql = "SELECT * FROM product2";
        connect = database.connectionDb();
        try {
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();
            while (result.next()) {
                Product product = new Product(result.getInt("id"), result.getString("prod_id1"), result.getString("prod_name1"),
                        result.getString("prod_artist1"), result.getString("prod_composed1"),
                        result.getString("prod_producter1"), result.getString("linkmusic1"), result.getString("image1"),
                        result.getDate("date1"));
                listData.add(product);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (result != null) result.close();
                if (prepare != null) prepare.close();
                if (connect != null) connect.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return listData;
    }

    private ObservableList<Product> musicListData1;

    public void musicshowData1() {
        musicListData1 = musicdatalist1();
        col_IDTable1.setCellValueFactory(new PropertyValueFactory<>("musicid"));
        col_name1.setCellValueFactory(new PropertyValueFactory<>("musicname"));
        col_main_artist1.setCellValueFactory(new PropertyValueFactory<>("musicartist"));
        col_Composed1.setCellValueFactory(new PropertyValueFactory<>("musiccomposed"));
        col_producer1.setCellValueFactory(new PropertyValueFactory<>("musicproducter"));
        home_tableView1.setItems(musicListData1);
    }

    public void musicImportBtn2() {
        FileChooser openFile = new FileChooser();
        openFile.getExtensionFilters().add(new FileChooser.ExtensionFilter("Open Image File", "*.png", "*.jpg"));
        File file = openFile.showOpenDialog(addSongForm1.getScene().getWindow());
        if (file != null) {
            data.path = file.getAbsolutePath();
            images = new Image(file.toURI().toString(), 140, 127, false, true);
            imageView1.setImage(images);
        }
    }

    public void musicImportBtn3() {
        FileChooser openFile = new FileChooser();
        openFile.getExtensionFilters().add(new FileChooser.ExtensionFilter("*MP3", "*.mp3"));
        File file1 = openFile.showOpenDialog(addSongForm1.getScene().getWindow());
        if (file1 != null) {
            data.path1 = file1.getAbsolutePath();
            media = new Media(file1.toURI().toString());
            mediaPlayer = new MediaPlayer(media);
            linkMusic1.setText(file1.getAbsolutePath());
        }
    }

    private Alert alert;

    public void musicAddBtn1() {
        if (IDText1.getText().isEmpty() || nameText1.getText().isEmpty() || astistText1.getText().isEmpty() || ComposedText1.getText().isEmpty() || ProducerText1.getText().isEmpty()
                || data.path == null || linkMusic1.getText().isEmpty()) {
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Message");
            alert.setHeaderText(null);
            alert.setContentText("Please fill all blank fields");
            alert.showAndWait();
        } else {
            String checkMusicid = "SELECT prod_id1 FROM product2 WHERE prod_id1 = ?";
            connect = database.connectionDb();
            try {
                prepare = connect.prepareStatement(checkMusicid);
                prepare.setString(1, IDText1.getText());
                result = prepare.executeQuery();
                if (result.next()) {
                    alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Error Message");
                    alert.setHeaderText(null);
                    alert.setContentText(IDText1.getText() + " is already taken");
                    alert.showAndWait();
                } else {
                    String insertData = "INSERT INTO product2 (prod_id1, prod_name1, prod_artist1, prod_composed1, prod_producter1, linkmusic1, image1, date1) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
                    prepare = connect.prepareStatement(insertData);
                    prepare.setString(1, IDText1.getText());
                    prepare.setString(2, nameText1.getText());
                    prepare.setString(3, astistText1.getText());
                    prepare.setString(4, ComposedText1.getText());
                    prepare.setString(5, ProducerText1.getText());
                    prepare.setString(6, linkMusic1.getText());
                    String path = data.path;
                    path = path.replace("\\", "\\\\");
                    prepare.setString(7, path);
                    Date date = new Date();
                    java.sql.Date sqlDate = new java.sql.Date(date.getTime());
                    prepare.setDate(8, sqlDate);

                    prepare.executeUpdate();
                    alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("Successful Message");
                    alert.setHeaderText(null);
                    alert.setContentText(IDText1.getText() + " was successfully added!");
                    alert.showAndWait();
                    musicshowData1();
                    musicCleanBtn1();
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                try {
                    if (result != null) result.close();
                    if (prepare != null) prepare.close();
                    if (connect != null) connect.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public void musicCleanBtn1() {
        IDText1.setText("");
        nameText1.setText("");
        astistText1.setText("");
        ComposedText1.setText("");
        ProducerText1.setText("");
        data.path1 = "";
        data.path = "";
        data.id = 0;
        imageView1.setImage(null);
        linkMusic1.setText("");
    }

    public void musicUpdateBtn1() {
        if (IDText1.getText().isEmpty() || nameText1.getText().isEmpty() ||
                astistText1.getText().isEmpty() || ComposedText1.getText().isEmpty() ||
                ProducerText1.getText().isEmpty() || data.path == null ||
                data.path1 == null || data.id == 0) {

            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Message");
            alert.setHeaderText(null);
            alert.setContentText("Please fill all blank fields");
            alert.showAndWait();
        } else {
            String path = data.path.replace("\\", "\\\\");
            String path1 = data.path1.replace("\\", "\\\\");

            String updateData = "UPDATE product2 SET " +
                    "prod_id1 = ?, " +
                    "prod_name1 = ?, " +
                    "prod_artist1 = ?, " +
                    "prod_composed1 = ?, " +
                    "prod_producter1 = ?, " +
                    "linkmusic1 = ?, " +
                    "image1 = ?, " +
                    "date1 = ? " +
                    "WHERE id = ?";

            connect = database.connectionDb();
            try {
                alert = new Alert(Alert.AlertType.CONFIRMATION);
                alert.setTitle("Confirmation Message");
                alert.setHeaderText(null);
                alert.setContentText("Are you sure you want to UPDATE product2 ID: " + IDText1.getText() + "?");
                Optional<ButtonType> option = alert.showAndWait();

                if (option.isPresent() && option.get() == ButtonType.OK) {
                    prepare = connect.prepareStatement(updateData);
                    prepare.setString(1, IDText1.getText());
                    prepare.setString(2, nameText1.getText());
                    prepare.setString(3, astistText1.getText());
                    prepare.setString(4, ComposedText1.getText());
                    prepare.setString(5, ProducerText1.getText());
                    prepare.setString(6, path1);
                    prepare.setString(7, path);
                    prepare.setDate(8, java.sql.Date.valueOf(data.date));
                    prepare.setInt(9, data.id);

                    prepare.executeUpdate();

                    alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("Information Message");
                    alert.setHeaderText(null);
                    alert.setContentText("Successfully Updated!");
                    alert.showAndWait();

                    musicshowData();
                    musiccleanBtn();
                } else {
                    alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Error Message");
                    alert.setHeaderText(null);
                    alert.setContentText("Cancelled.");
                    alert.showAndWait();
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                try {
                    if (prepare != null) prepare.close();
                    if (connect != null) connect.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public void musicDelete1() {
        if (IDText1.getText().isEmpty() || nameText1.getText().isEmpty() ||
                astistText1.getText().isEmpty() || ComposedText1.getText().isEmpty() ||
                ProducerText1.getText().isEmpty() || data.path == null ||
                data.path1 == null || data.id == 0) {

            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Message");
            alert.setHeaderText(null);
            alert.setContentText("Please fill all blank fields");
            alert.showAndWait();
        } else {
            alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirmation Message");
            alert.setHeaderText(null);
            alert.setContentText("Are you sure you want to DELETE Product ID " + IDText.getText() + "?");
            Optional<ButtonType> option = alert.showAndWait();

            if (option.isPresent() && option.get() == ButtonType.OK) {
                String deleteData = "DELETE FROM product2 WHERE id = ?";
                connect = database.connectionDb(); // Get a new connection

                try {
                    if (connect != null && !connect.isClosed()) {
                        prepare = connect.prepareStatement(deleteData);
                        prepare.setInt(1, data.id);
                        prepare.executeUpdate();

                        alert = new Alert(Alert.AlertType.INFORMATION);
                        alert.setTitle("Information Message");
                        alert.setHeaderText(null);
                        alert.setContentText("Successfully Deleted!");
                        alert.showAndWait();

                        musicshowData1();
                        musicCleanBtn1();
                    } else {
                        alert = new Alert(Alert.AlertType.ERROR);
                        alert.setTitle("Error Message");
                        alert.setHeaderText(null);
                        alert.setContentText("Connection to the database failed.");
                        alert.showAndWait();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                } finally {
                    try {
                        if (prepare != null) prepare.close();
                        if (connect != null) connect.close();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            } else {
                alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Information Message");
                alert.setHeaderText(null);
                alert.setContentText("Cancelled");
                alert.showAndWait();
            }
        }
    }


    public void musicSelectData1() {
        Product product2 = home_tableView1.getSelectionModel().getSelectedItem();
        int num = home_tableView1.getSelectionModel().getSelectedIndex();
        if ((num - 1) < -1) return;
        IDText1.setText(product2.getMusicid());
        nameText1.setText(product2.getMusicname());
        astistText1.setText(product2.getMusicartist());
        ComposedText1.setText(product2.getMusiccomposed());
        ProducerText1.setText(product2.getMusicproducter());
        data.path = product2.getImage();
        String path = "File:" + product2.getImage();
        data.path1 = product2.getLinkmusic();
        String path1 = "File1:" + product2.getLinkmusic();
        data.date = String.valueOf(product2.getDate());
        data.id = product2.getId();
        images = new Image("File:" + data.path, 140, 127, false, true);
        linkMusic1.setText(data.path1);
        imageView1.setImage(images);


    }



    private ObservableList<Product> clientGetData1() {
        String sql = "SELECT * FROM product2 ";
        ObservableList<Product> listData = FXCollections.observableArrayList();
        connect = database.connectionDb();
        try {
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();
            Product product2;
            while (result.next()) {
                product2 = new Product(result.getInt("id"),
                        result.getString("prod_id1"),
                        result.getString("prod_name1"),
                        result.getString("prod_artist1"),
                        result.getString("prod_composed1"),
                        result.getString("prod_producter1"),
                        result.getString("linkmusic1"),
                        result.getString("image1"),
                        result.getDate("date1")

                );
                listData.add(product1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return listData;
    }


    @FXML
    private GridPane grif_admin1;
    private ObservableList<Product> cardListData1 = FXCollections.observableArrayList();

    @FXML
    public void menuDisplayCard1() {
        cardListData1.clear();
        cardListData1.addAll(clientGetData1());
        int row = 0;
        int column = 0;
        grif_admin1.getChildren().clear();
        grif_admin1.getRowConstraints().clear();
        grif_admin1.getColumnConstraints().clear();
        for (int q = 0; q < cardListData1.size(); q++) {
            try {
                FXMLLoader loader = new FXMLLoader();
                loader.setLocation(getClass().getResource("/Client/cardDB1.fxml"));
                AnchorPane pane = loader.load();
                cardDB cardC = loader.getController();
                cardC.setData(cardListData1.get(q), false);

                if (column == 3) {
                    column = 0;
                    row += 1;
                }
               grif_admin1.add(pane, column++, row);
                GridPane.setMargin(pane, new Insets(10));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    public ObservableList<Product> musicdatalist() {
        ObservableList<Product> listData = FXCollections.observableArrayList();
        String sql = "SELECT * FROM product1";
        connect = database.connectionDb();
        try {
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();
            while (result.next()) {
                Product product = new Product(result.getInt("id"), result.getString("prod_id"), result.getString("prod_name"),
                        result.getString("prod_artist"), result.getString("prod_composed"),
                        result.getString("prod_producter"), result.getString("linkmusic"), result.getString("image"),
                        result.getDate("date"));
                listData.add(product);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (result != null) result.close();
                if (prepare != null) prepare.close();
                if (connect != null) connect.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return listData;
    }

    private ObservableList<Product> musiclistData;

    public void musicshowData() {
        musiclistData = musicdatalist();
        col_IDTable.setCellValueFactory(new PropertyValueFactory<>("musicid"));
        col_name.setCellValueFactory(new PropertyValueFactory<>("musicname"));
        col_main_artist.setCellValueFactory(new PropertyValueFactory<>("musicartist"));
        col_Composed.setCellValueFactory(new PropertyValueFactory<>("musiccomposed"));
        col_producer.setCellValueFactory(new PropertyValueFactory<>("musicproducter"));
        home_tableView.setItems(musiclistData);
    }

    public void musicImportBtn() {
        FileChooser openFile = new FileChooser();
        openFile.getExtensionFilters().add(new FileChooser.ExtensionFilter("Open Image File", "*.png", "*.jpg"));
        File file = openFile.showOpenDialog(addSongForm.getScene().getWindow());
        if (file != null) {
            data.path = file.getAbsolutePath();
            images = new Image(file.toURI().toString(), 140, 127, false, true);
            imageView.setImage(images);
        }
    }

    public void musicImportBtn1() {
        FileChooser openFile = new FileChooser();
        openFile.getExtensionFilters().add(new FileChooser.ExtensionFilter("*MP3", "*.mp3"));
        File file1 = openFile.showOpenDialog(addSongForm.getScene().getWindow());
        if (file1 != null) {
            data.path1 = file1.getAbsolutePath();
            media = new Media(file1.toURI().toString());
            mediaPlayer = new MediaPlayer(media);
            linkMusic.setText(file1.getAbsolutePath());
        }
    }

    public void musicaddBtn() {
        if (IDText.getText().isEmpty() || nameText.getText().isEmpty() || astistText.getText().isEmpty() || ComposedText.getText().isEmpty() || ProducerText.getText().isEmpty()
                || data.path == null || linkMusic.getText().isEmpty()) {
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Message");
            alert.setHeaderText(null);
            alert.setContentText("Please fill all blank fields");
            alert.showAndWait();
        } else {
            String checkMusicid = "SELECT prod_id FROM product1 WHERE prod_id = ?";
            connect = database.connectionDb();
            try {
                prepare = connect.prepareStatement(checkMusicid);
                prepare.setString(1, IDText.getText());
                result = prepare.executeQuery();
                if (result.next()) {
                    alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Error Message");
                    alert.setHeaderText(null);
                    alert.setContentText(IDText.getText() + " is already taken");
                    alert.showAndWait();
                } else {
                    String insertData = "INSERT INTO product1 (prod_id, prod_name, prod_artist, prod_composed, prod_producter, linkmusic, image, date) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
                    prepare = connect.prepareStatement(insertData);
                    prepare.setString(1, IDText.getText());
                    prepare.setString(2, nameText.getText());
                    prepare.setString(3, astistText.getText());
                    prepare.setString(4, ComposedText.getText());
                    prepare.setString(5, ProducerText.getText());
                    prepare.setString(6, linkMusic.getText());
                    String path = data.path;
                    path = path.replace("\\", "\\\\");
                    prepare.setString(7, path);
                    Date date = new Date();
                    java.sql.Date sqlDate = new java.sql.Date(date.getTime());
                    prepare.setDate(8, sqlDate);

                    prepare.executeUpdate();
                    alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("Successful Message");
                    alert.setHeaderText(null);
                    alert.setContentText(IDText.getText() + " was successfully added!");
                    alert.showAndWait();
                    musicshowData();
                    musiccleanBtn();
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                try {
                    if (result != null) result.close();
                    if (prepare != null) prepare.close();
                    if (connect != null) connect.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public void musiccleanBtn() {
        IDText.setText("");
        nameText.setText("");
        astistText.setText("");
        ComposedText.setText("");
        ProducerText.setText("");
        data.path1 = "";
        data.path = "";
        data.id = 0;
        imageView.setImage(null);
        linkMusic.setText("");
    }

    public void musicupdateBtn() {
        if (IDText.getText().isEmpty() || nameText.getText().isEmpty() ||
                astistText.getText().isEmpty() || ComposedText.getText().isEmpty() ||
                ProducerText.getText().isEmpty() || data.path == null ||
                data.path1 == null || data.id == 0) {

            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Message");
            alert.setHeaderText(null);
            alert.setContentText("Please fill all blank fields");
            alert.showAndWait();
        } else {
            String path = data.path.replace("\\", "\\\\");
            String path1 = data.path1.replace("\\", "\\\\");

            String updateData = "UPDATE product1 SET " +
                    "prod_id = ?, " +
                    "prod_name = ?, " +
                    "prod_artist = ?, " +
                    "prod_composed = ?, " +
                    "prod_producter = ?, " +
                    "linkmusic = ?, " +
                    "image = ?, " +
                    "date = ? " +
                    "WHERE id = ?";

            connect = database.connectionDb();
            try {
                alert = new Alert(Alert.AlertType.CONFIRMATION);
                alert.setTitle("Confirmation Message");
                alert.setHeaderText(null);
                alert.setContentText("Are you sure you want to UPDATE product1 ID: " + IDText.getText() + "?");
                Optional<ButtonType> option = alert.showAndWait();

                if (option.isPresent() && option.get() == ButtonType.OK) {
                    prepare = connect.prepareStatement(updateData);
                    prepare.setString(1, IDText.getText());
                    prepare.setString(2, nameText.getText());
                    prepare.setString(3, astistText.getText());
                    prepare.setString(4, ComposedText.getText());
                    prepare.setString(5, ProducerText.getText());
                    prepare.setString(6, path1);
                    prepare.setString(7, path);
                    prepare.setDate(8, java.sql.Date.valueOf(data.date));
                    prepare.setInt(9, data.id);

                    prepare.executeUpdate();

                    alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("Information Message");
                    alert.setHeaderText(null);
                    alert.setContentText("Successfully Updated!");
                    alert.showAndWait();

                    musicshowData();
                    musiccleanBtn();
                } else {
                    alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Error Message");
                    alert.setHeaderText(null);
                    alert.setContentText("Cancelled.");
                    alert.showAndWait();
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                try {
                    if (prepare != null) prepare.close();
                    if (connect != null) connect.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public void musicdelete() {
        if (IDText.getText().isEmpty() || nameText.getText().isEmpty() ||
                astistText.getText().isEmpty() || ComposedText.getText().isEmpty() ||
                ProducerText.getText().isEmpty() || data.path == null ||
                data.path1 == null || data.id == 0) {

            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Message");
            alert.setHeaderText(null);
            alert.setContentText("Please fill all blank fields");
            alert.showAndWait();
        } else {
            alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirmation Message");
            alert.setHeaderText(null);
            alert.setContentText("Are you sure you want to DELETE Product ID " + IDText.getText() + "?");
            Optional<ButtonType> option = alert.showAndWait();

            if (option.isPresent() && option.get() == ButtonType.OK) {
                String deleteData = "DELETE FROM product1 WHERE id = ?";
                connect = database.connectionDb(); // Get a new connection

                try {
                    if (connect != null && !connect.isClosed()) {
                        prepare = connect.prepareStatement(deleteData);
                        prepare.setInt(1, data.id);
                        prepare.executeUpdate();

                        alert = new Alert(Alert.AlertType.INFORMATION);
                        alert.setTitle("Information Message");
                        alert.setHeaderText(null);
                        alert.setContentText("Successfully Deleted!");
                        alert.showAndWait();

                        musicshowData();
                        musiccleanBtn();
                    } else {
                        alert = new Alert(Alert.AlertType.ERROR);
                        alert.setTitle("Error Message");
                        alert.setHeaderText(null);
                        alert.setContentText("Connection to the database failed.");
                        alert.showAndWait();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                } finally {
                    try {
                        if (prepare != null) prepare.close();
                        if (connect != null) connect.close();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            } else {
                alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Information Message");
                alert.setHeaderText(null);
                alert.setContentText("Cancelled");
                alert.showAndWait();
            }
        }
    }


    public void musicselectdata() {
        Product product2 = home_tableView.getSelectionModel().getSelectedItem();
        int num = home_tableView.getSelectionModel().getSelectedIndex();
        if ((num - 1) < -1) return;
        IDText.setText(product2.getMusicid());
        nameText.setText(product2.getMusicname());
        astistText.setText(product2.getMusicartist());
        ComposedText.setText(product2.getMusiccomposed());
        ProducerText.setText(product2.getMusicproducter());
        data.path = product2.getImage();
        String path = "File:" + product2.getImage();
        data.path1 = product2.getLinkmusic();
        String path1 = "File1:" + product2.getLinkmusic();
        data.date = String.valueOf(product2.getDate());
        data.id = product2.getId();
        images = new Image("File:" + data.path, 140, 127, false, true);
        linkMusic.setText(data.path1);
        imageView.setImage(images);


    }



    private ObservableList<Product> clientGetData() {
        String sql = "SELECT * FROM product1 ";
        ObservableList<Product> listData = FXCollections.observableArrayList();
        connect = database.connectionDb();
        try {
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();
            Product product1;
            while (result.next()) {
                product1 = new Product(result.getInt("id"),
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

        } catch (Exception e) {
            e.printStackTrace();
        }
        return listData;
    }


    @FXML
    private GridPane grif_admin;
    private ObservableList<Product> cardListData = FXCollections.observableArrayList();

    @FXML
    public void menuDisplayCard() {
        cardListData.clear();
        cardListData.addAll(clientGetData());
        int row = 0;
        int column = 0;
        grif_admin.getChildren().clear();
        grif_admin.getRowConstraints().clear();
        grif_admin.getColumnConstraints().clear();
        for (int q = 0; q < cardListData.size(); q++) {
            try {
                FXMLLoader loader = new FXMLLoader();
                loader.setLocation(getClass().getResource("/Client/cardDB1.fxml"));
                AnchorPane pane = loader.load();
                cardDB cardC = loader.getController();
                cardC.setData(cardListData.get(q), false);

                if (column == 3) {
                    column = 0;
                    row += 1;
                }
                grif_admin.add(pane, column++, row);
                GridPane.setMargin(pane, new Insets(10));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    public void switch1(ActionEvent event){
        if(event.getSource()==homeBtn){
            dashboardForm.setVisible(true);
            addSongForm.setVisible(false);
            addSongForm1.setVisible(false);
        }else if(event.getSource()==addBtn){
            dashboardForm.setVisible(false);
            addSongForm.setVisible(true);
            addSongForm1.setVisible(false);
        } else if(event.getSource()==searchBtn) {
            dashboardForm.setVisible(false);
            addSongForm.setVisible(false);
            addSongForm1.setVisible(true);
        }
    }

    public void lognoutAdmin() {
        try {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Error Message");
            alert.setHeaderText(null);
            alert.setContentText("Are you sure you want to logout?");
            Optional<ButtonType> option = alert.showAndWait();

            if (option.get().equals(ButtonType.OK)) {
                lognoutadmin.getScene().getWindow().hide();
                Parent root = FXMLLoader.load(getClass().getResource("/Login/signupAdmin.fxml"));
                Stage stage = new Stage();
                Scene scene = new Scene(root);
                stage.setTitle("login");
                stage.setScene(scene);
                stage.show();

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }




    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        musicshowData();
        musicshowData1();
        searchAdd.textProperty().addListener((observable, oldValue, newValue) -> {
            searchAdd(newValue);
        });
        searchS.textProperty().addListener((observable, oldValue, newValue) -> {
            searchS(newValue);
        });
        tableshowclient();
        dashboardCustomerChart();
        dashboardIncommeChart();
    }
}

