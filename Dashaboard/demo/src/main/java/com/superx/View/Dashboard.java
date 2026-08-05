package com.superx.View;

import com.superx.Model.Employee;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Dashboard extends Application {

    @Override
    public void start(Stage St) throws Exception {
        BorderPane borderPane=new BorderPane();
        borderPane.setStyle("-fx-background-color:Black");

        Text text=new Text("Dashboard");
        text.setStyle("-fx-font-size24px;-fx-font-weight:bold;-fx-fill: #ffff");
        borderPane.setTop(text);

        ListView<String> listView=new ListView<>();
        listView.getItems().addAll("Dashboard","Students List","colleges");
        borderPane.setLeft(listView);

        listView.setStyle("-fx-text-fill: #ffff;-fx-font-size:16px;");

        listView.setOnMouseClicked(event ->{
            String seletcedItem=listView.getSelectionModel().getSelectedItem();
            System.out.println(seletcedItem);

            if(seletcedItem.equals("Dashboard")){
                System.out.println("Dashbord");
            }else if(seletcedItem.equals("Students List")){
                System.out.println("Students List");

            }else if(seletcedItem.equals("colleges")){
                System.out.println("colleges");
            }
        });

        TableView<Employee> tableView=new TableView<>();
        tableView.setStyle("-fx-background-color: #000000;-fx-text-fill: #ffff ");

        TableColumn<Employee,Integer>idColumn=new TableColumn<>("ID");
        idColumn.setPrefWidth(100);
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        tableView.getColumns().add(idColumn);

        TableColumn<Employee,String>nameColumn=new TableColumn<>("Name");
        nameColumn.setPrefWidth(250);
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("Name"));
        tableView.getColumns().add(nameColumn);

        TableColumn<Employee,Double>salaryColumn=new TableColumn<>("Salary");
        salaryColumn.setPrefWidth(250);
        salaryColumn.setCellValueFactory(new PropertyValueFactory<>("Salary"));
        tableView.getColumns().add(salaryColumn);


        tableView.getItems().addAll(
            new Employee(1,"Rohit",50000),
            new Employee(2, "Virat", 06000),
            new Employee(3, "Ms", 540000)
        );

        tableView.setOnMouseClicked(event ->{
            Employee SelectedEmployee=tableView.getSelectionModel().getSelectedItem();
            System.out.println(SelectedEmployee.getName());

        });


        borderPane.setCenter(tableView);





        Text CopyrightText=new Text("@ 2026 Core2web. All rights reversed");
        CopyrightText.setStyle("-fx-font-size:20px;-fx-fill: #ffff");

        borderPane.setBottom(CopyrightText);

        Scene sc= new Scene(borderPane,1200,700);

        St.setScene(sc);
        St.show();

       

        
    }
    
}
