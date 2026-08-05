package com.ui.View;


import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Homepage extends Application {
    public static Stage Homestage;
    private Scene HompageScene;

    @Override
    public void start(Stage st) {
        Homestage=st;

        Text title = new Text("Welcome to Core2Web");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        Image image = new Image("assets\\Image\\image.png");
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(400);
        imageView.setFitHeight(300);

        Button gotoFromPage=new Button("Go to FromPage");
        gotoFromPage.setStyle("-fx-background-color:Blue;-fx-text-fill:white");
        gotoFromPage.setOnAction(event ->{
        Formpage formpage=new Formpage();
        Runnable callBackAction=new Runnable(){
                public void run(){
                    backtoHomepage();

                }
            };
        Homestage.setScene(formpage.getScene(callBackAction));

        
            
        });

        Button gotoDataTable=new Button("Go To Data Table");
        gotoDataTable.setStyle("-fx-background-color:Blue;-fx-text-fill:white");
        gotoDataTable.setOnAction(innerevent ->{
            DataTable dataTable=new DataTable();
            Runnable callBack=new Runnable(){
                 public void run(){
                     backtoHomepage();

                 }
             };
            Homestage.setScene(dataTable.getSceneDataTable(callBack));
        });



        VBox vb = new VBox(10, imageView, title,gotoFromPage,gotoDataTable);
        vb.setAlignment(Pos.CENTER);

        Scene sc = new Scene(vb, 1200, 800);
        HompageScene=sc;

        Homestage.setTitle("Homepage");
        Homestage.setScene(HompageScene);
        Homestage.show();

        
    }
    public void backtoHomepage(){
        Homestage.setScene(HompageScene);
    }

   
}
