package com.form.View;

import javax.imageio.stream.IIOByteBuffer;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.Labeled;
import javafx.scene.control.PasswordField;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Assignment extends Application {

    @Override
    public void start(Stage Form) throws Exception {
      
        Label outputText = new Label();
        Image img=new Image("assets/image/image.png");
        ImageView imgView=new ImageView(img);
        imgView.setFitHeight(200);
        imgView.setFitWidth(200);

        Image icon = new Image("assets\\icon\\image.png");
        Form.getIcons().add(icon);


        Text text=new Text("Welcome to core2web");
        text.setStyle("-fx-font-size: 20px; -fx-fill: blue;-fx-font-weight: bold");

        TextField nameField = new TextField();
        nameField.setPromptText("Enter your name");
        nameField.setFocusTraversable(false);
        

        TextField emailField = new TextField();
        emailField.setPromptText("Enter your email");
        emailField.setFocusTraversable(false);
        

        TextField phonenumberField = new TextField();
        phonenumberField.setPromptText("Enter your phone number");
        phonenumberField.setFocusTraversable(false);

        ToggleGroup genderGroup = new ToggleGroup();
        RadioButton maleRadioButton = new RadioButton("Male");
        maleRadioButton.setStyle("-fx-text-fill: white;");
        RadioButton femaleRadioButton = new RadioButton("Female");
        femaleRadioButton.setStyle("-fx-text-fill: white;");
        RadioButton otherRadioButton = new RadioButton("Other");
        otherRadioButton.setStyle("-fx-text-fill: white;");
        maleRadioButton.setToggleGroup(genderGroup);
        femaleRadioButton.setToggleGroup(genderGroup);
        otherRadioButton.setToggleGroup(genderGroup);

        TextArea addressField = new TextArea();
        addressField.setPromptText("Enter your address");
        addressField.setFocusTraversable(false);

        PasswordField password = new PasswordField();
        password.setPromptText("Enter your password");
        password.setFocusTraversable(false);

        CheckBox checkBox = new CheckBox("I agree to the terms and conditions");
        checkBox.setStyle("-fx-text-fill: white;");

        Button submitButton = new Button("Submit");
        submitButton.setStyle("-fx-text-fill: white; -fx-background-color: blue;");
        submitButton.setOnAction(event->{
            String name=nameField.getText();
            String email=emailField.getText();
            String phone=phonenumberField.getText();

            String Gender="";

            if(maleRadioButton.isSelected()){
                Gender="male";
            }else if(femaleRadioButton.isSelected()){
                Gender="female";

            }else if(otherRadioButton.isSelected()){
                Gender="other";
            }

            String address=addressField.getText();
            String Password=password.getText();
            boolean termsAccepted=checkBox.isSelected();

            
            outputText.setText("Name: "+name+"\nEmail: "+email+"\nPhone Number: "+phone+"\nGender: "+Gender+"\nAddress: "+address+"\nPassword: "+Password+"\nTerms Accepted: "+termsAccepted);
            outputText.setStyle("-fx-text-fill: white; -fx-font-size: 16px;");

        });
        




        

        VBox vb1=new VBox(20);
        vb1.getChildren().addAll(imgView, text,outputText);
        vb1.setSpacing(20);
        vb1.setAlignment(Pos.CENTER);
        vb1.setStyle("-fx-background-color: Black;");
        

        VBox vb2=new VBox(20,nameField,emailField,phonenumberField,maleRadioButton,femaleRadioButton,otherRadioButton,addressField,password,checkBox,submitButton);
        vb2.setStyle("-fx-background-color: Black;");
        vb2.setAlignment(Pos.CENTER);
        //ScrollPane scrollPane = new ScrollPane(vb2);
        //scrollPane.setFitToWidth(true);

        HBox hb1=new HBox(20,vb1,vb2);
        hb1.setStyle("-fx-background-color: Black;");
        hb1.setAlignment(Pos.CENTER);
        hb1.setSpacing(100);

        




        Scene sc=new Scene(hb1,1200,800);
        Form.setTitle("Google Form Core2web Super-x");

        Form.setScene(sc);
        Form.show();

        
    }
    
}
