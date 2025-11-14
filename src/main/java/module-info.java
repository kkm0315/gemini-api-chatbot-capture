module com.gemini.desktopassistant {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.gemini.desktopassistant to javafx.fxml;
    exports com.gemini.desktopassistant;
}