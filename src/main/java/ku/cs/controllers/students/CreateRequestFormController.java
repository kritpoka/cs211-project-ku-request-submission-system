package ku.cs.controllers.students;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.Pane;
import ku.cs.models.requests.enums.RequestType;
import ku.cs.models.users.UserList;
import ku.cs.models.users.roles.Student;
import ku.cs.services.Credential;
import ku.cs.services.Utils;

import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashMap;

public class CreateRequestFormController {
    @FXML Pane RequestFormPane;
    @FXML MenuButton RequestTypeMenuButton;

    private HashMap<String, RequestType> requestTypes = new LinkedHashMap<>();

    private UserList userList;
    private Student student;

    @FXML
    public void initialize() {
        userList = new UserList();
        student = (Student)userList.findByUsername(Credential.getUsername());

        setRequestTypeMenuButton();
        setRequestFormPane(RequestType.LATE_REGISTRATION);
    }

    private void setRequestTypeMenuButton() {
        EventHandler<ActionEvent> event = new EventHandler<ActionEvent>() {
            public void handle(ActionEvent e) {
                String key = ((MenuItem)e.getSource()).getText();

                setRequestFormPane(requestTypes.get(key));
            }
        };

        for (RequestType type : RequestType.values()) {
            String label = Utils.getRequestTypeLabel(type);
            MenuItem menuItem = new MenuItem(label);

            menuItem.setOnAction(event);
            requestTypes.put(label, type);
            RequestTypeMenuButton.getItems().add(menuItem);
        }
    }

    private void setRequestFormPane(RequestType type) {
        RequestTypeMenuButton.setText(Utils.getRequestTypeLabel(type));

        String path = "/ku/cs/views/students/request-forms/";

        RequestFormPane.getChildren().clear();

        try {
            if (student.getAdvisor() == null) {
                path = "/ku/cs/components/requests/no-advisor-view.fxml";
            } else {
                switch (type) {
                    case LATE_REGISTRATION:
                        path += "late-registration-view.fxml";
                        break;

                    case LEAVE_OF_ABSENCE:
                        path += "leave-of-absence-view.fxml";
                        break;

                    case OVER_CREDIT_REGISTRATION:
                        path += "over-credit-registration-view.fxml";
                        break;
                }
            }

            RequestFormPane.getChildren().add(
                    FXMLLoader.load(getClass().getResource(path))
            );
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
