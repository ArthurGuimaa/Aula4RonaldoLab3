module com.example.aula4ronaldo {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.aula4ronaldo to javafx.fxml;
    exports com.example.aula4ronaldo;
}