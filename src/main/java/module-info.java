module edu.utsa.cs3443.terrabase {
    requires javafx.controls;
    requires javafx.fxml;


    opens edu.utsa.cs3443.terrabase to javafx.fxml;
    exports edu.utsa.cs3443.terrabase;
}