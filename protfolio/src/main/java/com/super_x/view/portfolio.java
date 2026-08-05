package com.super_x.view;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class portfolio extends Application{

    @Override
    public void start(Stage portfolioStage) throws Exception {


        ImageView image = new ImageView(new Image("assets\\image\\kishor.jpg"));
        image.setFitHeight(450);
        image.setFitWidth(300);
        //image.setRotate(20);

        Text profileImg = new Text("Profile Picture");
        profileImg.setStyle("-fx-font-size : 16px;-fx-fill:Black;");

        VBox left  = new VBox(20,profileImg,image);
        left.setPadding(new Insets(50));
        left.setAlignment(Pos.CENTER);
        left.setStyle("-fx-border-color : Gray ;-fx-border-radius:10px;-fx-background-Color: #bacbc1");

        Text title = new Text("My Information");
        title.setStyle("-fx-font-size : 24px;-fx-fill:Black; -fx-font-weight:bold");

        Text n1 = new Text("Name");
        n1.setStyle("-fx-font-size : 20px;-fx-fill:Black;");

        TextField NameField = new TextField();
        NameField.setPromptText("Your Name: ");
        NameField.setFocusTraversable(false);

        VBox nBox = new VBox(5,n1,NameField);

        Text name = new Text("Name :");
        name.setStyle("-fx-font-size : 20px;-fx-fill:Black; -fx-font-weight:bold");
        Text name1 = new Text("Kishor Macchindra Kalane");
        name1.setStyle("-fx-font-size : 16px;-fx-fill:Black;");
        HBox nameBox = new HBox(10,name,name1);

        Text clg1 = new Text("College Name: ");
        clg1.setStyle("-fx-font-size : 20px;-fx-fill:Black; -fx-font-weight:bold");
        Text clg2 = new Text("Sinhgad Academy of Engineeing Kondhwa");
        clg2.setStyle("-fx-font-size : 16px;-fx-fill:Black;");
        HBox clgBox = new HBox(10,clg1,clg2);

        Text cgpa1 = new Text("CGPA/SGPA: ");
        cgpa1.setStyle("-fx-font-size : 20px;-fx-fill:Black; -fx-font-weight:bold");
        Text cgpa2 = new Text("9.29");
        cgpa2.setStyle("-fx-font-size : 16px;-fx-fill:Black;");
        HBox cgpaBox = new HBox(10,cgpa1,cgpa2);

        Text acad1 = new Text("Academic Year: ");
        acad1.setStyle("-fx-font-size : 20px;-fx-fill:Black; -fx-font-weight:bold");
        Text acad2 = new Text("BE");
        acad2.setStyle("-fx-font-size : 16px;-fx-fill:Black;");
        HBox acadBox = new HBox(10,acad1,acad2);

        Text branch1 = new Text("Branch: ");
        branch1.setStyle("-fx-font-size : 20px;-fx-fill:Black; -fx-font-weight:bold");
        Text branch2 = new Text("Computer Engineering");
        branch2.setStyle("-fx-font-size : 16px;-fx-fill:Black;");
        HBox branchBox = new HBox(10,branch1,branch2);

        Text goal1 = new Text("Goals :");
        goal1.setStyle("-fx-font-size : 20px;-fx-fill:Black; -fx-font-weight:bold");
        Text goal2 = new Text("Become a java Backend Developer and \nplaced in good Company");
        goal2.setStyle("-fx-font-size : 16px;-fx-fill:Black;");
        HBox goalBox = new HBox(10,goal1,goal2);

        Text skill1 = new Text("Skills :");
        skill1.setStyle("-fx-font-size : 20px;-fx-fill:Black; -fx-font-weight:bold");
        Text skill2 = new Text("Java Developer, React, knowedge pf JVM, Git Github");
        skill2.setStyle("-fx-font-size : 16px;-fx-fill:Black;");
        HBox skillBox = new HBox(10,skill1,skill2);

        Text achieve1 = new Text("Achievements :");
        achieve1.setStyle("-fx-font-size : 20px;-fx-fill:Black; -fx-font-weight:bold");
        Text achieve2 = new Text("No Achievements");
        achieve2.setStyle("-fx-font-size : 16px;-fx-fill:Black;");
        HBox achieveBox = new HBox(10,achieve1,achieve2);

        Text cert1 = new Text("Certificates :");
        cert1.setStyle("-fx-font-size : 20px;-fx-fill:Black; -fx-font-weight:bold");
        Text cert2 = new Text("InternShip Completion Certificate");
        cert2.setStyle("-fx-font-size : 16px;-fx-fill:Black;");
        HBox certBox = new HBox(10,cert1,cert2);

        Text ay1 = new Text("About YourSelf: ");
        ay1.setStyle("-fx-font-size : 20px;-fx-fill:Black; -fx-font-weight:bold");
        Text ay2 = new Text("My name is Kishor Macchindra Kalane\nStudied in 4th year Computer Engineering.\n I am pursuing Bachlors Engineering.");
        ay2.setStyle("-fx-font-size : 16px;-fx-fill:Black;");
        HBox ayBox = new HBox(10,ay1,ay2);

        VBox right = new VBox(30,title,nBox,nameBox,clgBox,cgpaBox,acadBox,branchBox,goalBox,skillBox,certBox,achieveBox,ayBox);
        ScrollPane sp = new ScrollPane(right);
        sp.setFitToWidth(true);

        right.setPadding(new Insets(50));
        right.setStyle("-fx-border-color : Gray ;-fx-background-Color: #bacbc1");

        HBox hb = new HBox(100,left,sp);
        hb.setPadding(new Insets(20));
        hb.setAlignment(Pos.CENTER);

        
        Scene sc = new Scene(hb,1200,700);

        portfolioStage.setScene(sc);
        portfolioStage.setTitle("PortFolio");
        portfolioStage.show();
    }
    
}
