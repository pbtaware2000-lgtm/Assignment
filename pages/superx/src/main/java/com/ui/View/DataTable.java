package com.ui.View;




import com.ui.Model.Player;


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
//import javafx.stage.Stage;

public class DataTable {

    private Scene DataTableScene;

    Scene getSceneDataTable(Runnable callback){
        BorderPane borderPane=new BorderPane();
        TableView<Player>tableView=new TableView<>();


        TableColumn<Player,Integer>jerColumn=new TableColumn<>("jerNo");
        jerColumn.setPrefWidth(400);
        jerColumn.setCellValueFactory(new PropertyValueFactory<>("jerNo"));
        // jerColumn.getColumns().add(jerColumn);

        TableColumn<Player,String>nameColumn=new TableColumn<>("Name");
        nameColumn.setPrefWidth(400);
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("Name"));
        // tableView.getColumns().add(nameColumn);

        TableColumn<Player,String>TeamNameColumn=new TableColumn<>("TeamName");
        TeamNameColumn.setPrefWidth(400);
        TeamNameColumn.setCellValueFactory(new PropertyValueFactory<>("TeamName"));
        tableView.getColumns().addAll(jerColumn,nameColumn,TeamNameColumn);

        // tableView.getItems().addAll(
        //     // new player(45, "Rohit", "MumbaiIndians"),
        //     // new player(18, "Virat","RCB" ),
        //     // new player(7, "MSD", "CSK"),
        //     // new player(63, "SuryaDada", "MI")
        // );

        TextField JerNoField=new TextField();
        JerNoField.setPromptText("Enter jerNo. :");
        JerNoField.setFocusTraversable(false);

        TextField nameFild=new TextField();
        nameFild.setPromptText("Enter Player Name:");
        nameFild.setFocusTraversable(false);

        TextField TeamNameField=new TextField();
        TeamNameField.setPromptText("Enter Team Name:");
        TeamNameField.setFocusTraversable(false);

        




        Button submitButton = new Button("Add");
        submitButton.setStyle("-fx-background-color: green;-fx-text-fill : white;");
        submitButton.setFocusTraversable(false);
        submitButton.setOnAction(event->{
            String name=nameFild.getText();
            int jerNo = Integer.parseInt(JerNoField.getText());
            String TeamName=TeamNameField.getText();
                tableView.getItems().add(new Player(jerNo,name,TeamName)
            );
            
        });

        Button backtoHome = new Button("Back");
        backtoHome.setStyle("-fx-background-color:Blue;-fx-text-fill:white");
        backtoHome.setOnAction(event->{
            callback.run();
        });


        HBox hb=new HBox(20,JerNoField,nameFild,TeamNameField,submitButton,backtoHome);
        hb.setAlignment(Pos.CENTER);
        





        

        borderPane.setCenter(tableView);

        Text t1=new Text("IPL PLAYERS");
        t1.setStyle("-fx-font-size:35px;-fx-font-weight:bold");

        Text t2=new Text("Add IPL Plyaers");
        t2.setStyle("-fx-font-size:25px;-fx-font-weight:bold");
        
        Image ima=new Image("assets\\Image\\image copy.png");
        ImageView imageView=new ImageView(ima);
        imageView.setFitWidth(600);
        imageView.setFitHeight(300);
        

        VBox vb=new VBox(t1,t2,imageView,hb,borderPane);
        vb.setAlignment(Pos.CENTER);
        vb.setSpacing(10);
        

        


        Scene sc=new Scene(vb,1200,800);
        //DataTable=sc;
        



        return sc;
    }
}