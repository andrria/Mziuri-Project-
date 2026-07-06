module com.example.projappcarmaint {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.base;
    requires javafx.graphics;
    requires java.sql;
    requires jdk.jdi;
    requires java.net.http;
    requires org.json;
    requires java.desktop;
    requires java.compiler;
    requires org.jsoup;


    opens com.example.projappcarmaint to javafx.fxml;
    exports com.example.projappcarmaint;
}