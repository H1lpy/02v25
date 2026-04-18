module ru.demo.sessia25 {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.hibernate.orm.core;
    requires jakarta.persistence;
    requires java.desktop;
    requires java.naming;

    opens ru.demo.sessia25 to javafx.fxml;
    exports ru.demo.sessia25;
    opens ru.demo.sessia25.model to org.hibernate.orm.core, javafx.base;
}