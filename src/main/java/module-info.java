module com.ideador.fwrevjava {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.ideador.fwrevjava to javafx.fxml;
    exports com.ideador.fwrevjava;
}