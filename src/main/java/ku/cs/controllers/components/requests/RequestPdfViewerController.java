package ku.cs.controllers.components.requests;

import com.dlsc.pdfviewfx.PDFView;
import com.dustinredmond.fxalert.FXAlert;
import javafx.fxml.FXML;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

public class RequestPdfViewerController {
    @FXML private VBox Viewer;

    private File initFile = null;
    private PDFView pdfViewer = new PDFView();

    public void init(File file) {
        initFile = file;
        pdfViewer.load(file);
        Viewer.getChildren().add(pdfViewer);
    }

    @FXML
    private void onClickExport() {
        try {
            FileChooser fileChooser = new FileChooser();

            String[] fileSplit = initFile.getName().split("\\.");
            String fileName = initFile.getName() + "." + fileSplit[fileSplit.length - 1];

            fileChooser.setInitialFileName(fileName);

            File file = fileChooser.showSaveDialog(null);
            if (file == null)
                return;

            long fileSizeInMB = (file.length() / 1024) / 1024;
            if (fileSizeInMB > 1) {
                FXAlert.showWarning("ไฟล์ขนาดเกิน 1 MB");
                return;
            }

            Files.copy(initFile.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            FXAlert.showException(e, "เกิดข้อผิดพลาดเกี่ยวกับอัพโหลดไฟล์", "");
        }
    }
}
