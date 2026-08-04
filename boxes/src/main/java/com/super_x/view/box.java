package com.super_x.view;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class box extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        
        Text heading = new Text("Programming Language & Framework");
        heading.setStyle("-fx-font-size:35px; -fx-font-weight:bold;");

        Text Title = new Text("Language");
        Title.setStyle("-fx-font-size:20px; -fx-font-weight:bold;");

        Text frameTitle = new Text("Framework");
        frameTitle.setStyle("-fx-font-size:20px; -fx-font-weight:bold;");

        ImageView jImg = new ImageView(new Image("assets\\images\\javaicon.png"));
        jImg.setFitWidth(40);
        jImg.setFitHeight(40);

        Text javaText = new Text("Java");
        javaText.setStyle("-fx-font-size:18px; -fx-font-weight:bold;");

        HBox jBox = new HBox(20, jImg, javaText);
        jBox.setAlignment(Pos.CENTER_LEFT);
        jBox.setPadding(new Insets(10));
        jBox.setStyle("-fx-border-color:Gray; -fx-border-radius:10;-fx-border-width: 2px;");

        ImageView pImg = new ImageView(new Image("assets\\images\\pythonicom.png"));
        pImg.setFitWidth(40);
        pImg.setFitHeight(40);

        Text pythonText = new Text("Python");
        pythonText.setStyle("-fx-font-size:18px; -fx-font-weight:bold;");

        HBox pBox = new HBox(20, pImg, pythonText);
        pBox.setAlignment(Pos.CENTER_LEFT);
        pBox.setPadding(new Insets(10));
        pBox.setStyle("-fx-border-color:Gray; -fx-border-radius:10;-fx-border-width: 2px;");

        ImageView jsImg = new ImageView(new Image("assets\\images\\jsicon.png"));
        jsImg.setFitWidth(40);
        jsImg.setFitHeight(40);

        Text jsText = new Text("JavaScript");
        jsText.setStyle("-fx-font-size:18px; -fx-font-weight:bold;");

        HBox jsBox = new HBox(20, jsImg, jsText);
        jsBox.setAlignment(Pos.CENTER_LEFT);
        jsBox.setPadding(new Insets(10));
        jsBox.setStyle("-fx-border-color:Gray; -fx-border-radius:10;-fx-border-width: 2px;");

        ImageView cImg = new ImageView(new Image("assets\\images\\c#icon.png"));
        cImg.setFitWidth(40);
        cImg.setFitHeight(40);

        Text cText = new Text("C#");
        cText.setStyle("-fx-font-size:18px; -fx-font-weight:bold;");

        HBox cBox = new HBox(20, cImg, cText);
        cBox.setAlignment(Pos.CENTER_LEFT);
        cBox.setPadding(new Insets(10));
        cBox.setStyle("-fx-border-color:Gray; -fx-border-radius:10;-fx-border-width: 2px;");

        VBox left = new VBox(10,Title, jBox, pBox, jsBox, cBox);
        left.setAlignment(Pos.CENTER);

        ImageView sImg = new ImageView(new Image("assets\\images\\springbooticon.png"));
        sImg.setFitWidth(40);
        sImg.setFitHeight(40);

        Text spring = new Text("Spring Boot");
        spring.setStyle("-fx-font-size:18px;-fx-font-weight:bold;");

        HBox springBox = new HBox(20,sImg,spring);
        springBox.setPadding(new Insets(10));
        springBox.setStyle("-fx-border-color:Gray; -fx-border-radius:10;-fx-border-width: 2px;");

        ImageView dImg = new ImageView(new Image("assets\\images\\djangoicon.png"));
        dImg.setFitWidth(40);
        dImg.setFitHeight(40);

        Text django = new Text("Django");
        django.setStyle("-fx-font-size:18px;-fx-font-weight:bold;");

        HBox djangoBox = new HBox(20,dImg,django);
        djangoBox.setPadding(new Insets(10));
        djangoBox.setStyle("-fx-border-color:Gray; -fx-border-radius:10;-fx-border-width: 2px;");

        ImageView rImg = new ImageView(new Image("assets\\images\\reacticon.png"));
        rImg.setFitWidth(40);
        rImg.setFitHeight(40);

        Text react = new Text("React");
        react.setStyle("-fx-font-size:18px;-fx-font-weight:bold;");

        HBox reactBox = new HBox(20,rImg,react);
        reactBox.setPadding(new Insets(10));
        reactBox.setStyle("-fx-border-color:Gray; -fx-border-radius:10;-fx-border-width: 2px;");

        ImageView nImg = new ImageView(new Image("assets\\images\\.neticon.png"));
        nImg.setFitWidth(40);
        nImg.setFitHeight(40);

        Text dotnet = new Text(".Net");
        dotnet.setStyle("-fx-font-size:18px;-fx-font-weight:bold;");

        HBox netBox = new HBox(20,nImg,dotnet);
        netBox.setPadding(new Insets(10));
        netBox.setStyle("-fx-border-color:Gray; -fx-border-radius:10;-fx-border-width: 2px;");

        VBox right = new VBox(10, frameTitle, springBox, djangoBox, reactBox, netBox);
        right.setAlignment(Pos.CENTER);

        HBox content = new HBox(50, left, right);
        content.setMaxWidth(400);
        content.setPadding(new Insets(100));
        content.setStyle("-fx-border-color:Gray; -fx-border-radius:10;-fx-border-width: 3px");

        VBox vbx = new VBox(30, heading, content);
        vbx.setAlignment(Pos.TOP_CENTER);
        vbx.setPadding(new Insets(100));

        Image icon = new Image("assets\\icons\\javaicon.png");
        stage.getIcons().add(icon);
        Scene scene = new Scene(vbx, 1400, 800);
        stage.setScene(scene);
        stage.setTitle("Programming Language & Framework");
        stage.show();
        
    }
    
}
