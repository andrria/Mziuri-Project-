package com.example.projappcarmaint;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.sql.*;

public class StartScene0Controller {

    @FXML
    private TextField PasswordField;

    @FXML
    private TextField UserField;

    @FXML
    private Label infoLabel;

    @FXML
    void onEnter(ActionEvent event){
        String url = "jdbc:mysql://localhost:3306/sys";
        String user = UserField.getText();
        String password = PasswordField.getText();
        if(user.isEmpty() || password.isEmpty())
        {
            infoLabel.setText("Please fill in all fields");
            return;
        }
        try{
            Connection connection = DriverManager.getConnection(url, user, password);
            Statement statement = connection.createStatement();
            Utility.user = user;
            Utility.password = password;
            statement.execute("create database if not exists CarAppDB1");
            statement.execute("use CarAppDB1");
            statement.execute("create table if not exists users (" +
                    "id int primary key auto_increment," +
                    "first_name varchar(30) not null," +
                    "last_name varchar(30) not null," +
                    "email varchar(40) not null unique," +
                    "password varchar(30) not null," +
                    "role varchar(10) not null default 'user'," +
                    "last_login datetime" +
                    ")");
            statement.execute("create table if not exists login_history (" +
                    "id int primary key auto_increment," +
                    "user_id int not null," +
                    "login_time datetime not null," +
                    "foreign key(user_id) references users(id) on delete cascade" +
                    ")");
            statement.execute("create table if not exists cars (" +
                    "id int primary key auto_increment," +
                    "user_id int not null," +
                    "manufacturer varchar(20) not null," +
                    "model varchar(20) not null," +
                    "fuel_type varchar(20) not null," +
                    "current_mileage int not null," +
                    "foreign key(user_id) references users(id) on delete cascade" +
                    ")");

            statement.execute("create table if not exists maintenance (" +
                    "id int primary key auto_increment," +
                    "car_id int not null," +
                    "maintenance_name varchar(50) not null," +
                    "last_changed int not null," +
                    "next_change int not null," +
                    "foreign key(car_id) references cars(id) on delete cascade" +
                    ")");

            statement.execute("create table if not exists mileage_history (" +
                    "id int primary key auto_increment," +
                    "car_id int not null," +
                    "mileage int not null," +
                    "update_date date not null," +
                    "foreign key(car_id) references cars(id) on delete cascade" +
                    ")");
            PreparedStatement check = connection.prepareStatement(
                    "select count(*) from users");
            ResultSet resultSet = check.executeQuery();
            resultSet.next();
            if(resultSet.getInt(1) == 0){
                statement.execute("insert into users(first_name, last_name, email, password, role) " +
                        "values ('Admin', 'Adminishvili', 'admin@gmail.com', 'admin123', 'admin')");
                statement.execute("insert into users(first_name, last_name, email, password, role) " +
                        "values ('Nika', 'Nikoladze', 'nikolo1@gmail.com', 'paroli123', 'user')");
                statement.execute("insert into users(first_name, last_name, email, password, role) " +
                        "values ('Erekle', 'Erekleshvili', 'erekle2005@gmail.com', 'erekle2005', 'user')");
                statement.execute("insert into users(first_name, last_name, email, password, role) " +
                        "values ('Andria', 'Kavtaradze', 'andria@gmail.com', 'password1', 'user')");
                statement.execute("insert into users(first_name, last_name, email, password, role) " +
                        "values ('Gio', 'Modebuna', 'giorguna@gmail.com', 'password2', 'user')");
                statement.execute("insert into users(first_name, last_name, email, password, role) " +
                        "values ('Nia', 'Niashvili', 'nia2k10nia@gmail.com', 'Nia2010', 'user')");
                statement.execute("insert into users(first_name, last_name, email, password, role) " +
                        "values ('Luka', 'Japaridze', 'luka.japaridze@gmail.com', 'luka12348', 'user')");
                statement.execute("insert into users(first_name, last_name, email, password, role) " +
                        "values ('Ana', 'Ananishvili', 'ana1ananishvili@gmail.com', 'ana2025', 'user')");
                statement.execute("insert into users(first_name, last_name, email, password, role) " +
                        "values ('Saba', 'Sabaia', 'sabagamer1@gmail.com', 'saba9876', 'user')");
                statement.execute("insert into users(first_name, last_name, email, password, role) " +
                        "values ('Adminn', 'Adminadze', 'adminadze@gmail.com', 'admin999', 'admin')");
            }
            connection.close();
            Utility.changeScene(event, "Start/StartScene1.fxml");
        }catch (SQLException e){
            infoLabel.setText("Incorrect info, couldn't connect");
            e.printStackTrace();
        }catch (IOException e){
            infoLabel.setText("couldn't load scene");
            e.printStackTrace();
        }
    }
}
