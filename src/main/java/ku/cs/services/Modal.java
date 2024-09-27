package ku.cs.services;

import com.dustinredmond.fxalert.AlertBuilder;
import com.dustinredmond.fxalert.FXAlert;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.IOException;

public class Modal {
    public static AlertBuilder modal;

    public static Stage getStage() {
        return ((Stage) modal
                .getAlert()
                .getDialogPane()
                .getScene()
                .getWindow());
    }

    public static void create(String path) {
        modal = new AlertBuilder(Alert.AlertType.NONE);

        modal.withStageStyle(StageStyle.DECORATED);
        modal.getAlert().getDialogPane().getChildren().clear();

        try {
            Node content = FXMLLoader.load(Modal.class.getResource(path));

            modal.withContent(content);
            modal.show();
        } catch (NullPointerException e) {
            FXAlert.showException(e, "เกิดข้อผิดพลาด (Modality)", "");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void close() {
        getStage().close();
        modal = null;
    }
}
