package com.example;

import java.util.ArrayList;
import java.util.List;

import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class MainController {

    @FXML
    private TableColumn<Employee, String> cityCol;

    @FXML
    private TableView<Employee> employeeTable;

    @FXML
    private TableColumn<Employee, Integer> idCol;

    @FXML
    private TableColumn<Employee, String> nameCol;

    @FXML
    private TableColumn<Employee, Integer> salaryCol;

    @FXML 
    void initialize(){
        System.out.println("Működik...");
        
        // a mezők összekötése:
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        cityCol.setCellValueFactory(new PropertyValueFactory<>("city"));
        salaryCol.setCellValueFactory(new PropertyValueFactory<>("salary"));

        List<Employee> employeeList = new ArrayList<>(); //ezek vag yfjlból, DB-ből, vagy rest apiból
        employeeList.add(new Employee(1, "Erős István", "Szeged", 395));
        employeeList.add(new Employee(2, "Lovas Viktor", "Budapest", 400));
        employeeList.add(new Employee(3, "Antal Béla", "Budapest", 500));
        employeeList.add(new Employee(4, "Gál András", "Budapest", 400));
        employeeList.add(new Employee(5, "Nagy Ádám", "Budapest", 400));
        
        employeeTable.getItems().addAll(employeeList);
        
    }

}
