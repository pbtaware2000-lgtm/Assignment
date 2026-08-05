package com.super_x.View;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.scene.layout.BorderPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class DashBoard1 extends Application{

    @Override
    public void start(Stage homeStage) throws Exception {
        
        BorderPane borderPane = new BorderPane();
        borderPane.setStyle("-fx-backgrouns-color:Red");
        
        ListView<String> listView = new ListView<>();
        listView.getItems().addAll("Red","Green","Purple","Orange");
        borderPane.setLeft(listView);

        Text text = new Text("Red");
        text.setStyle("-fx-fill:White; -fx-font-size:24px;-fx-font-weight:bold");
        Text text1 = new Text("Green");
        text1.setStyle("-fx-fill:White;-fx-font-size:24px;-fx-font-weight:bold");
        Text text2 = new Text("Purple");
        text2.setStyle("-fx-fill:White;-fx-font-size:24px;-fx-font-weight:bold");
        Text text3 = new Text("Orange");
        text3.setStyle("-fx-fill:White;-fx-font-size:24px;-fx-font-weight:bold");
        listView.setOnMouseClicked(event->{
            String selectedColour = listView.getSelectionModel().getSelectedItem();
            //System.out.println(selectedColour);

            if(selectedColour.equals("Red")){
                borderPane.setCenter(text);
                borderPane.setStyle("-fx-background-color:Red");
            }else if(selectedColour.equals("Green")){
                borderPane.setCenter(text1);
                borderPane.setStyle("-fx-background-color:Green");
            }else if(selectedColour.equals("Purple")){
                borderPane.setCenter(text2);
                borderPane.setStyle("-fx-background-color:Purple");
            }else{
                borderPane.setCenter(text3);
                borderPane.setStyle("-fx-background-color:Orange");
            }

        });



        Scene sc = new Scene(borderPane,1200,700);
        homeStage.setScene(sc);
        homeStage.setTitle("Colour Listview");
        homeStage.show();
        
    }
    
}
