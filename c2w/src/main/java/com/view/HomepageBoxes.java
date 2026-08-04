package com.view;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class HomepageBoxes extends Application {
    @Override
    public void start(Stage Stsge1) {
        
        
       
        Stsge1.setTitle("Programming Language & Frameworks!");
        Label label = new Label("Programming Language and Frameworks!");
        label.styleProperty().set("-fx-font-size: 35px; -fx-font-weight: bold; -fx-text-fill: #333;");
        Stsge1.getIcons().add(new Image("assest\\icon\\image.png"));


        Text t1 = new Text("Languages");
        t1.setStyle("-fx-font-size: 35px; -fx-font-weight: bold;");

        Image img1 = new Image("assest\\image\\javaIcon.jpg");
        ImageView imageView1 = new ImageView(img1);
        imageView1.setFitWidth(50);
        imageView1.setFitHeight(50);

        Text t11 = new Text("Java");
        t11.setStyle("-fx-font-size: 20px; -fx-font-weight:bold;");
        
        Image img2 = new Image("assest\\image\\pythonlogo.png");
        ImageView imageView2 = new ImageView(img2);
        imageView2.setFitWidth(50);
        imageView2.setFitHeight(50);

        Text t12 = new Text("Python");
        t12.setStyle("-fx-font-size: 20px;-fx-font-weight: bold;");

        Image img3 = new Image("assest\\image\\jsIcon.jpg");
        ImageView imageView3 = new ImageView(img3);
        imageView3.setFitWidth(50);
        imageView3.setFitHeight(50);

        Text t13 = new Text("JavaScript");
        t13.setStyle("-fx-font-size: 20px; -fx-font-weight:bold;");

        Image img4 = new Image("assest\\image\\c#icon.png");
        ImageView imageView4 = new ImageView(img4);
        imageView4.setFitWidth(50);
        imageView4.setFitHeight(50);

        Text t14 = new Text("C#");
        t14.setStyle("-fx-font-size: 20px; -fx-font-weight:bold;");

        HBox Hb11 = new HBox(20,imageView1,t11);
        Hb11.setAlignment(Pos.CENTER_LEFT);
        Hb11.setPrefSize(200, 50);
        Hb11.setStyle("-fx-border-color :Gray;-fx-border-width: 3px;-fx-background-color: #fdfbfb;");

        HBox Hb12 = new HBox(20,imageView2,t12);
        Hb12.setAlignment(Pos.CENTER_LEFT);
        Hb12.setPrefSize(200, 50);
        Hb12.setStyle("-fx-border-color : Gray;-fx-border-width: 3px;-fx-background-color: #fdfbfb; ");

        HBox Hb13 = new HBox(20,imageView3,t13);
        Hb13.setAlignment(Pos.CENTER_LEFT);
        Hb13.setPrefSize(200, 50);
        Hb13.setStyle("-fx-border-color : Gray;-fx-border-width: 3px;-fx-background-color: #fdfbfb;");

        HBox Hb14 = new HBox(20,imageView4,t14);
        Hb14.setAlignment(Pos.CENTER_LEFT);
        Hb14.setPrefSize(200, 50);
        Hb14.setStyle("-fx-border-color : Gray;-fx-border-width: 3px;-fx-background-color: #fdfbfb;");

        VBox Vb1 = new VBox(10,t1,Hb11,Hb12,Hb13,Hb14);
        Vb1.setAlignment(Pos.CENTER);
        VBox.setMargin(Hb11,new Insets(0, 10, 30, 10));
        VBox.setMargin(Hb12,new Insets(0, 10, 30, 10));
        VBox.setMargin(Hb13,new Insets(0, 10, 30, 10));
        VBox.setMargin(Hb14,new Insets(0, 10, 30, 10));

        
        Text t2 = new Text("Frameworks");
        t2.setStyle("-fx-font-size: 35px; -fx-font-weight: bold; -fx-text-fill: #333;");

        Image img5 = new Image("assest\\image\\sbicon.png");
        ImageView imageView5 = new ImageView(img5);
        imageView5.setFitWidth(50);
        imageView5.setFitHeight(50);

        Text t21 = new Text("Spring Boot");
        t21.setStyle("-fx-font-size: 20px; -fx-font-weight:bold;");

        Image img6 = new Image("assest\\image\\djicon.png");
        ImageView imageView6 = new ImageView(img6);
        imageView6.setFitWidth(50);
        imageView6.setFitHeight(50);

        Text t22 = new Text("Django");
        t22.setStyle("-fx-font-size: 20px; -fx-font-weight:bold;");

        Image img7 = new Image("assest\\image\\reacticon.png");
        ImageView imageView7 = new ImageView(img7);
        imageView7.setFitWidth(50);
        imageView7.setFitHeight(50);

        Text t23 = new Text("React");
        t23.setStyle("-fx-font-size: 20px; -fx-font-weight:bold;");

        Image img8 = new Image("assest\\image\\dotneticon.png");
        ImageView imageView8 = new ImageView(img8);
        imageView8.setFitWidth(50);
        imageView8.setFitHeight(50);

        Text t24 = new Text(".NET");
        t24.setStyle("-fx-font-size: 20px; -fx-font-weight:bold;");
        
        HBox Hb21 = new HBox(20,imageView5,t21);
        Hb21.setAlignment(Pos.CENTER_LEFT);
        Hb21.setPrefSize(200, 50);
        Hb21.setStyle("-fx-border-color : Gray;-fx-border-width: 3px;-fx-background-color: #fdfbfb;");

        HBox Hb22 = new HBox(20,imageView6,t22);
        Hb22.setAlignment(Pos.CENTER_LEFT);
        Hb22.setPrefSize(200, 50);
        Hb22.setStyle("-fx-border-color : Gray;-fx-border-width: 3px;-fx-background-color: #fdfbfb;");

        HBox Hb23 = new HBox(20,imageView7,t23);
        Hb23.setAlignment(Pos.CENTER_LEFT);
        Hb23.setPrefSize(200, 50);
        Hb23.setStyle("-fx-border-color : Gray;-fx-border-width: 3px;-fx-background-color: #fdfbfb;");

        HBox Hb24 = new HBox(20,imageView8,t24);
        Hb24.setAlignment(Pos.CENTER_LEFT);
        Hb24.setPrefSize(200, 50);
        Hb24.setStyle("-fx-border-color : Gray;-fx-border-width: 3px;-fx-background-color: #fdfbfb;");

        VBox Vb2 = new VBox(10,t2,Hb21,Hb22,Hb23,Hb24);
        Vb2.setAlignment(Pos.CENTER);


        VBox.setMargin(Hb21,new Insets(0, 10, 30, 10));
        VBox.setMargin(Hb22,new Insets(0, 10, 30, 10));
        VBox.setMargin(Hb23,new Insets(0, 10, 30, 10));
        VBox.setMargin(Hb24,new Insets(0, 10, 30, 10));
        
        HBox Hb1 = new HBox(100,Vb1,Vb2);
        Hb1.setStyle("-fx-border-color : Gray;-fx-border-width: 3px;-fx-border-radius: 10px;-fx-background-color: #e1caca;");

        Hb1.setSpacing(100);
        Hb1.setPadding(new Insets(10, 0, 0, 0));
        Hb1.setAlignment(Pos.CENTER);
        Hb1.setMaxWidth(600);

        VBox Vb3 = new VBox(label,Hb1);
        Vb3.setSpacing(20);
        Vb3.setAlignment(Pos.TOP_CENTER);
    

        Scene sc = new Scene(Vb3,1200, 800);
        Stsge1.setScene(sc);
        //Stsge1.setScene(scene);
        Stsge1.show();
    }
    
}
