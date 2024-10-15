package ku.cs.controllers.components.requests;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.VBox;
import ku.cs.controllers.components.requests.details.LateRegistrationDetailController;
import ku.cs.controllers.components.requests.details.LeaveOfAbsenceDetailController;
import ku.cs.controllers.components.requests.details.OverCreditRegistrationDetailController;
import ku.cs.models.requests.types.Request;

import java.io.IOException;

public class RequestFormDetailController {
    @FXML VBox Viewer;

    private Request request;

    public void init (Request request) {
        this.request = request;

        setFormDetail();
    }

    private void setFormDetail() {
        try {
            FXMLLoader loader = null;
            String path = "/ku/cs/components/requests/forms-detail/";
            Parent scene = null;

            switch (request.getType()) {
                case LATE_REGISTRATION:
                    loader = new FXMLLoader(getClass().getResource(
                            path + "late-registration-detail-view.fxml"
                    ));
                    scene = loader.load();

                    ((LateRegistrationDetailController)loader.getController()).init(request);
                    break;

                case LEAVE_OF_ABSENCE:
                    loader = new FXMLLoader(getClass().getResource(
                            path + "leave-of-absence-detail-view.fxml"
                    ));
                    scene = loader.load();

                    ((LeaveOfAbsenceDetailController)loader.getController()).init(request);
                    break;

                case OVER_CREDIT_REGISTRATION:
                    loader = new FXMLLoader(getClass().getResource(
                            path + "over-credit-registration-detail-view.fxml"
                    ));
                    scene = loader.load();

                    ((OverCreditRegistrationDetailController)loader.getController()).init(request);
                    break;
            }


            Viewer.getChildren().clear();
            if (loader != null)
                Viewer.getChildren().add(scene);

        } catch (
                IOException e) {
            throw new RuntimeException(e);
        }
    }
}
