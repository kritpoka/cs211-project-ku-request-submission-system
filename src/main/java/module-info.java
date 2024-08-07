module ku.cs {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;

    exports ku.cs.cs211671project;
    exports ku.cs.controllers.auth;
    exports ku.cs.controllers.student;
    exports ku.cs.controllers.accounts;

    opens ku.cs.cs211671project to javafx.fxml;
    opens ku.cs.controllers.auth to javafx.fxml;
    opens ku.cs.controllers.accounts to javafx.fxml;
    opens ku.cs.controllers.components.navbar to javafx.fxml;
}