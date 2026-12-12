module cl.duoc.club_deportivo {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens cl.duoc.club_deportivo to javafx.fxml;
    opens cl.duoc.club_deportivo.controller to javafx.fxml;
    opens cl.duoc.club_deportivo.model to javafx.base;

    exports cl.duoc.club_deportivo;
    exports cl.duoc.club_deportivo.controller;
}
