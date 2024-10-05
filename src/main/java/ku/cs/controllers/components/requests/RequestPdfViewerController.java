package ku.cs.controllers.components.requests;

import com.dlsc.pdfviewfx.PDFView;
import javafx.fxml.FXML;
import javafx.scene.layout.VBox;

import java.io.File;

public class RequestPdfViewerController {
    @FXML private VBox Viewer;

    PDFView pdfViewer = new PDFView();

    public void init(File file) {
        pdfViewer.load(file);
        Viewer.getChildren().add(pdfViewer);
    }
}
