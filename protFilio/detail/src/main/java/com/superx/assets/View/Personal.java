package com.superx.assets.View;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;

public class Personal extends Application {

    @Override
    public void start(Stage St) throws Exception {
        Image img=new Image("Assets\\Image\\pavan.jpeg");
        ImageView imageView=new ImageView(img);
        imageView.setFitHeight(600);
        imageView.setFitWidth(500);

        Text Title=new Text("My Information");
        Title.setTextAlignment(TextAlignment.CENTER);
        Title.setStyle("-fx-font-weight:bold;-fx-font-size:24px");

        Text name =new Text("Name : ");
        name.setStyle("-fx-font-size:20px;-fx-fill:Blue;-fx-font-weight:bold");
        Text name1=new Text("Pavan Bharat Taware");
        name1.setStyle("-fx-font-size:16px");
        HBox hb1=new HBox(20,name,name1);

        Text clg =new Text("College Name : ");
        clg.setStyle("-fx-font-size:20px;-fx-fill:Blue;-fx-font-weight:bold");
        Text clg1=new Text("Sinhgad Academy of Enginering Pune");
        clg1.setStyle("-fx-font-size:16px");
        HBox hb2=new HBox(20,clg,clg1);

        Text SGP =new Text("CGP/SGP :");
        SGP.setStyle("-fx-font-size:20px;-fx-fill:Blue;-fx-font-weight:bold");
        Text CGP=new Text("7.85");
        CGP.setStyle("-fx-font-size:16px");
        HBox hb3=new HBox(20,SGP,CGP);

        Text Acad =new Text("Academic Year : ");
        Acad.setStyle("-fx-font-size:20px;-fx-fill:Blue;-fx-font-weight:bold");
        Text year=new Text("2027");
        year.setStyle("-fx-font-size:16px");
        HBox hb4=new HBox(20,Acad,year);

        Text Branchname =new Text("BranchName : ");
        Branchname.setStyle("-fx-font-size:20px;-fx-fill:Blue;-fx-font-weight:bold");
        Text Branch=new Text("Computer Enginear");
        Branch.setStyle("-fx-font-size:16px");
        HBox hb5=new HBox(Branchname,Branch);

        Text About=new Text("About your Self :");
        About.setStyle("-fx-font-size:20px;-fx-fill:Blue;-fx-font-weight:bold");
        Text self=new Text("My name is Pavan Bharat Taware,\n and I am a Bachelor of Engineering (B.E.) student.\n I am passionate about Backend Development,\n Java, Python, Artificial Intelligence, and Machine Learning.");
        self.setStyle("-fx-font-size:16px");
        HBox hb6 = new HBox(About,self);



        
        
        
        
        VBox vb2= new VBox(10,Title,hb1,hb2,hb3,hb4,hb5,hb6);
        vb2.setPadding(new Insets(50));
        vb2.setStyle("-fx-border-color:Gray;-fx-background-color: #cab6b6");
        vb2.setSpacing(30);

        VBox vb1=new VBox(imageView);
        vb1.setPadding(new Insets(50));
        vb1.setStyle("-fx-border-color:Gray;-fx-background-color: #cab6b6");
        HBox hb=new HBox(10,vb1,vb2);
        hb.setPadding(new Insets(50));




        Scene sc = new Scene(hb,1400,800);
        St.setScene(sc);
        St.show();


        
    }
    
}
