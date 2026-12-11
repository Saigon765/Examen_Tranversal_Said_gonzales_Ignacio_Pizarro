module cl.duoc.club_deportivo {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens cl.duoc.club_deportivo to javafx.fxml;
    exports cl.duoc.club_deportivo;
    exports cl.duoc.club_deportivo.controller;
    opens cl.duoc.club_deportivo.controller to javafx.fxml;
}