module com.example._3d_modeling_object {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example._3d_modeling_object to javafx.fxml;
    exports com.example._3d_modeling_object;
}