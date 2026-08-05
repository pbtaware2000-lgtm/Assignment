package com.super_x.View;

import com.super_x.Model.Player;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class PlayerDashBoard extends Application {

    @Override
    public void start(Stage myStage) throws Exception {

        Text title = new Text("IPL PLAYERS");
        title.setStyle("-fx-font-size:35px; -fx-font-weight:bold");

        Text subtitle = new Text("Add IPL Players");
        subtitle.setStyle("-fx-font-size:24px");

        ImageView iplImageView =new ImageView(new Image("assets\\images\\Mumbai-Indians.jpg"));
        iplImageView.setFitHeight(300);
        iplImageView.setFitWidth(700);
        TextField nameField = new TextField();
        nameField.setPromptText("Enter Player name");
        nameField.setFocusTraversable(false);

        TextField jersyNoField = new TextField();
        jersyNoField.setPromptText("Enter Player jersyNo");
        jersyNoField.setFocusTraversable(false);

        TextField teamNameField = new TextField();
        teamNameField.setPromptText("Enter team name");
        teamNameField.setFocusTraversable(false);


        BorderPane borderPane = new BorderPane();
        // borderPane.setStyle("-fx-border-Color:Red");

        TableView<Player> tableView = new TableView<>();
        tableView.setStyle("-fx-backgrount-color: #ffffff;-fx-fill: #030303");

        TableColumn<Player, String> nameColumn = new TableColumn<>("Name");
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameColumn.setPrefWidth(400);
        tableView.getColumns().add(nameColumn);

        TableColumn<Player,Integer> jersyNoColumn = new TableColumn<>("Jersy NO");
        jersyNoColumn.setCellValueFactory(new PropertyValueFactory<>("JersyNo"));
        jersyNoColumn.setPrefWidth(400);
        tableView.getColumns().add(jersyNoColumn);

        TableColumn<Player, String> teamColumn = new TableColumn<>("Team");
        teamColumn.setCellValueFactory(new PropertyValueFactory<>("Team"));
        teamColumn.setPrefWidth(400);
        tableView.getColumns().add(teamColumn);

        Button submitButton = new Button("Add");
        submitButton.setOnAction(event->{
            String name=nameField.getText();
            int jersyNO = Integer.parseInt(jersyNoField.getText());
            String teamName=teamNameField.getText();
                tableView.getItems().addAll(
                    new Player(name,jersyNO,teamName)
            );
        });

        HBox hb = new HBox(10,nameField,jersyNoField,teamNameField,submitButton);

        hb.setAlignment(Pos.CENTER);

        borderPane.setCenter(tableView);

        // tableView.getItems().addAll(
        //     new Player("Rohit Sharma",45,"MI"),
        //     new Player("MS Dhoni",7,"CSK"),
        //     new Player("Virat Kohli", 18, "RCB")
        // );

        VBox vb = new VBox(20,title,subtitle,iplImageView,hb,borderPane);
        vb.setStyle("-fx-border-color:Black");
        vb.setAlignment(Pos.CENTER);

        Scene sc = new Scene(vb,1200,750);
        myStage.setScene(sc);
        
        myStage.setTitle("Player Record");
        myStage.show();
    }
    
}
