module easv.demo1 {
    requires javafx.controls;
    requires javafx.fxml;


    opens easv.demo1 to javafx.fxml;
    exports easv.demo1;
}