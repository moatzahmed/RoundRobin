module com.example.roundrobinschedule {
    requires javafx.controls;
    requires javafx.fxml;
            
            requires com.dlsc.formsfx;
                        
    opens com.example.roundrobinschedule to javafx.fxml;
    exports com.example.roundrobinschedule;
}