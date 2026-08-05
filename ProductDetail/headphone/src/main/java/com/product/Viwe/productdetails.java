package com.product.Viwe;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class productdetails extends Application {

    @Override
    public void start(Stage myStage) throws Exception {
        
        ImageView image = new ImageView(new Image("assets\\Image\\WhatsApp Image 2026-08-03 at 11.02.04 PM.jpeg"));
        image.setFitHeight(500);
        image.setFitWidth(450);

        VBox left  = new VBox(image);
        left.setPadding(new Insets(50));
        left.setStyle("-fx-border-color : Gray ;-fx-border-radius:10px;");

        Text t1 = new Text("Wireless HeadPhones");
        t1.setStyle("-fx-font-size : 35px;-fx-fill:Blue; -fx-font-weight:bold");
        
        Text d1 = new Text("Product Description: ");
        d1.setStyle("-fx-font-size: 24px; -fx-fill: Purple; -fx-font-weight: bold");
        Text d2 = new Text("High quality wireless headPhones\n with deep bass and clear sound");
        d2.setStyle("-fx-font-size : 18px");
        HBox desc = new HBox(10,d1,d2);

        Text p1 = new Text("Price: ");
        p1.setStyle("-fx-font-size: 24px; -fx-fill: Purple; -fx-font-weight: bold");
        Text p2 = new Text("₹ 1,499");
        p2.setStyle("-fx-font-size : 24px; -fx-fill: Green;-fx-font-weight:bold");
        HBox price = new HBox(170,p1,p2);

        Text r1 = new Text("Rating: ");
        r1.setStyle("-fx-font-size: 24px; -fx-fill: Purple; -fx-font-weight: bold");
        Text r2 = new Text("4.6 (256 Reviews)");
        r2.setStyle("-fx-font-size : 18px");
        HBox rating = new HBox(160,r1,r2);

        Text b1 = new Text("Brand: ");
        b1.setStyle("-fx-font-size: 24px; -fx-fill: Purple; -fx-font-weight: bold");
        Text b2 = new Text("SONIC");
        b2.setStyle("-fx-font-size : 18px");
        HBox brand = new HBox(170,b1,b2);

        Text c1 = new Text("Category: ");
        c1.setStyle("-fx-font-size: 24px; -fx-fill: Purple; -fx-font-weight: bold");
        Text c2 = new Text("Electronics");
        c2.setStyle("-fx-font-size : 18px");
        HBox category = new HBox(135,c1,c2);

        VBox right = new VBox(40,t1,desc,price,rating,brand,category);
        right.setPadding(new Insets(30));

        HBox hb = new HBox(100,left,right);
        hb.setPadding(new Insets(20));

        Image img = new Image("assets\\Image\\WhatsApp Image 2026-08-03 at 11.02.04 PM.jpeg");

        Scene sc = new Scene(hb,1400,700);
        myStage.getIcons().add(img);
        myStage.setScene(sc);
        myStage.setTitle("Product Details");
        myStage.show();
        
    }
    
}