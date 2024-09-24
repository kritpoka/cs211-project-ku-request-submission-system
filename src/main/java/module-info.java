module ku.cs {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires bcrypt;
    requires java.management;
    requires org.kordamp.ikonli.core;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.ikonli.remixicon;
    requires jdk.httpserver;
    requires com.dustinredmond.fxalert;
    requires jdk.jdi;
    requires org.apache.commons.lang3;
    requires jdk.jfr;

    // Controllers
    exports ku.cs.cs211671project;
    exports ku.cs.controllers.auth;
    exports ku.cs.controllers.students;
    exports ku.cs.controllers.accounts;
    exports ku.cs.controllers.admins.dasboards;
    exports ku.cs.controllers.admins.users;
    exports ku.cs.controllers.admins.faculties;
    exports ku.cs.controllers.admins.departments;
    exports ku.cs.controllers.admins.staffs;
    exports ku.cs.controllers.departments;
    exports ku.cs.controllers.faculties;

    //Models
    exports ku.cs.models.users.roles;
    exports ku.cs.models.faculties;
    exports ku.cs.models.departments;
    exports ku.cs.models.requests.types;

    //Base
    opens ku.cs.models.users.roles to javafx.base;
    opens ku.cs.models.faculties to javafx.base;
    opens ku.cs.models.departments to javafx.base;
    opens ku.cs.models.requests.types to javafx.base;

    opens ku.cs.cs211671project to javafx.fxml;
    opens ku.cs.controllers.auth to javafx.fxml;
    opens ku.cs.controllers.students to javafx.fxml;
    opens ku.cs.controllers.accounts to javafx.fxml;
    opens ku.cs.controllers.advisors to javafx.fxml;
    opens ku.cs.controllers.admins.users to javafx.fxml;
    opens ku.cs.controllers.admins.dasboards to javafx.fxml;
    opens ku.cs.controllers.admins.faculties to javafx.fxml;
    opens ku.cs.controllers.admins.departments to javafx.fxml;
    opens ku.cs.controllers.admins.staffs to javafx.fxml;
    opens ku.cs.controllers.components.navbar to javafx.fxml;
    opens ku.cs.controllers.departments to javafx.fxml;
    opens ku.cs.controllers.faculties to javafx.fxml;
    exports ku.cs.models.users.types;
    opens ku.cs.models.users.types to javafx.base;
}