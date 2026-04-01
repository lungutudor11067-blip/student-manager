module com.example.studentmanagernou {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.studentmanagernou to javafx.fxml;
    exports com.example.studentmanagernou;
}