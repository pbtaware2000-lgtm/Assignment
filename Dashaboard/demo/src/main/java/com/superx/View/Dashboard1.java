package com.superx.View;

import javax.imageio.plugins.tiff.TIFFDirectory;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.scene.layout.BorderPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Dashboard1 extends Application{

    @Override
    public void start(Stage St) throws Exception {
        BorderPane borderPane=new BorderPane();
        //borderPane.setStyle("-fx-background-color:Black");

        ListView<String> listView=new ListView<>();
        listView.getItems().addAll("Red","Blue","Black","Yellow");
        borderPane.setLeft(listView);

        Text t1=new Text("Red");
        t1.setStyle("-fx-fill:white;-fx-font-weight:bold;-fx-font-size:20px");

        Text t2=new Text("Blue");
        t2.setStyle("-fx-fill:white;-fx-font-weight:bold;-fx-font-size:20px");

        Text t3=new Text("Black");
        t3.setStyle("-fx-fill:white;-fx-font-weight:bold;-fx-font-size:20px");

        Text t4=new Text("Yellow");
        t4.setStyle("-fx-fill:white;-fx-font-weight:bold;-fx-font-size:20px");

        listView.setOnMouseClicked(event ->{
            String selectedItem=listView.getSelectionModel().getSelectedItem();



            if(selectedItem.equals("Red")){
                System.out.println("Red");
                borderPane.setStyle("-fx-background-color:Red");
                borderPane.setCenter(t1);
            }else if(selectedItem.equals("Blue")){
                System.out.println("Blue");
                borderPane.setStyle("-fx-background-color:Blue");
                borderPane.setCenter(t2);

            }else if(selectedItem.equals("Black")){
                System.out.println("Black");
                borderPane.setStyle("-fx-background-color:Black");
                borderPane.setCenter(t3);


            }else if(selectedItem.equals("Yellow")){
                System.out.println("Yellow");
                borderPane.setStyle("-fx-background-color:Yellow");
                borderPane.setCenter(t4);
            }
        });

        Scene sc =new Scene(borderPane,1200,800);
        St.setScene(sc);
        St.show();


    }
    
}
