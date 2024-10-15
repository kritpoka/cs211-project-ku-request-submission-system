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
    requires kernel;
    requires forms;
    requires io;
    requires com.dlsc.pdfviewfx;
    requires layout;

    // Export Controllers
    exports ku.cs.cs211671project;
    exports ku.cs.controllers.auth;
    exports ku.cs.controllers.students;
    exports ku.cs.controllers.students.forms;
    exports ku.cs.controllers.accounts;
    exports ku.cs.controllers.admins.dashboards;
    exports ku.cs.controllers.admins.users;
    exports ku.cs.controllers.admins.faculties;
    exports ku.cs.controllers.admins.departments;
    exports ku.cs.controllers.admins.staffs;
    exports ku.cs.controllers.departments;
    exports ku.cs.controllers.faculties;
    exports ku.cs.controllers.components.navbar;
    exports ku.cs.controllers.components.requests;
<<<<<<< HEAD
    exports ku.cs.controllers.about;
=======
    exports ku.cs.controllers.components.requests.details;
>>>>>>> 315789d8e01b7fb46d650fbc94b70ed0bb886041

    // Export Models
    exports ku.cs.models.users.roles;
    exports ku.cs.models.users.interfaces;
    exports ku.cs.models.users.enums;
    exports ku.cs.models.faculties;
    exports ku.cs.models.requests;
    exports ku.cs.models.requests.types;
    exports ku.cs.models.requests.enums;
    exports ku.cs.models.requests.logging;
    exports ku.cs.models.admins;

    // Open Bases
    opens ku.cs.models.users.roles to javafx.base;
    opens ku.cs.models.users.interfaces to javafx.base;
    opens ku.cs.models.users.enums to javafx.base;
    opens ku.cs.models.faculties to javafx.base;
    opens ku.cs.models.requests to javafx.base;
    opens ku.cs.models.requests.types to javafx.base;
    opens ku.cs.models.requests.enums to javafx.base;
    opens ku.cs.models.requests.logging to javafx.base;

    // Open Controllers
    opens ku.cs.cs211671project to javafx.fxml;
    opens ku.cs.controllers.auth to javafx.fxml;
    opens ku.cs.controllers.students to javafx.fxml;
    opens ku.cs.controllers.accounts to javafx.fxml;
    opens ku.cs.controllers.advisors to javafx.fxml;
    opens ku.cs.controllers.admins.users to javafx.fxml;
    opens ku.cs.controllers.admins.dashboards to javafx.fxml;
    opens ku.cs.controllers.admins.faculties to javafx.fxml;
    opens ku.cs.controllers.admins.departments to javafx.fxml;
    opens ku.cs.controllers.admins.staffs to javafx.fxml;
    opens ku.cs.controllers.departments to javafx.fxml;
    opens ku.cs.controllers.faculties to javafx.fxml;
    opens ku.cs.controllers.students.forms to javafx.fxml;
    opens ku.cs.controllers.components.navbar to javafx.fxml;
    opens ku.cs.controllers.components.requests to javafx.fxml;
    opens ku.cs.controllers.components.requests.details to javafx.fxml;
    opens ku.cs.controllers.about to javafx.fxml;
}