module com.jkesle.javafx {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.base;

    opens com.jkesle.javafx.views to javafx.fxml;
    exports com.jkesle.javafx;
}
