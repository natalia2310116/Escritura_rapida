module org.example.escritura_rapida {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.escritura_rapida to javafx.fxml;
    exports org.example.escritura_rapida;
}