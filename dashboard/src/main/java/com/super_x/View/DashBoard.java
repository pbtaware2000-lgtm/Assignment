package com.super_x.View;

import com.super_x.Model.Employees;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.ListView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class DashBoard extends Application {

    @Override
    public void start(Stage stage) throws Exception {
     

        

        BorderPane borderPane = new BorderPane();
        borderPane.setStyle("-fx-background-color:Black");

        Text dashboard = new Text("DashBoard");
        dashboard.setStyle("-fx-fill:White");
        borderPane.setTop(dashboard);

        ListView<String> listView = new ListView<>();
        listView.getItems().addAll("DashBoard","Student List","College List");
        borderPane.setLeft(listView);

        listView.setOnMouseClicked(event->{
            String selectedItem = listView.getSelectionModel().getSelectedItem();
            System.out.println(selectedItem);

            if(selectedItem.equals("DashBord")){
                System.out.println("DashBoard");
                borderPane.setCenter(dashboard);
            }else if(selectedItem.equals("Student List")){
                System.out.println("Student List");
            }else{
                System.out.println("CollegeList");
            }

        });


        TableView<Employees> tableView = new TableView<>();
        tableView.setStyle("-fx-backgrount-color: #ffffff;-fx-fill: #030303");

        TableColumn<Employees, Integer> idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        idColumn.setPrefWidth(100);
        tableView.getColumns().add(idColumn);

        TableColumn<Employees,String> nameColumn = new TableColumn<>("name");
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("Name"));
        nameColumn.setPrefWidth(250);
        tableView.getColumns().add(nameColumn);

        TableColumn<Employees, Double> salaryColumn = new TableColumn<>("Salary");
        salaryColumn.setCellValueFactory(new PropertyValueFactory<>("Salary"));
        salaryColumn.setPrefWidth(250);
        tableView.getColumns().add(salaryColumn);

        borderPane.setCenter(tableView);

        tableView.getItems().addAll(
            new Employees(1,"Rohit Sharma",500000),
            new Employees(2,"MS Dhoni",600000),
            new Employees(3,"Virat Kohli",25000)
        
    
        );

        tableView.setOnMouseClicked(event->{
            Employees selectedEmployees = tableView.getSelectionModel().getSelectedItem();
            System.out.println(selectedEmployees.getName());

        });



        Text copyright = new Text("© 2026 core2Web, All rights Reserved.");
        copyright.setStyle("-fx-fill:White");
        Hyperlink ln = new Hyperlink("Core2Web.in");
        ln.setStyle("-fx-fill:White");
        HBox bot = new HBox(30,copyright,ln);
        borderPane.setBottom(bot);
      
        Scene sc = new Scene(borderPane,1200,750);
        stage.setScene(sc);
        stage.setTitle("DashBoard");
        stage.show();
    }
    
}
