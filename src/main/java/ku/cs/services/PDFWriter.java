package ku.cs.services;

import com.itextpdf.forms.PdfAcroForm;
import com.itextpdf.forms.fields.PdfFormField;
import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.pdf.PdfArray;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfReader;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.kernel.utils.PdfMerger;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Image;
import ku.cs.models.requests.types.Request;
import ku.cs.models.users.roles.Student;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

public class PDFWriter {
    private final PdfDocument pdf;
    private final Document document;
    private final PdfFont font;
    private final Map<String, PdfFormField> fields;
    private final PdfAcroForm form;

    private File file;
    private boolean requireToSwapFile = false;
    private final String FILE_SWAPPER_EXTENSION = ".swap";

    public PDFWriter(String src, String dest) {
        file = new File(src);

        if (src.equals(dest)) {
            requireToSwapFile = true;
            dest += FILE_SWAPPER_EXTENSION;
        }

        try {
            this.pdf = new PdfDocument(new PdfReader(src), new PdfWriter(dest));
            this.document = new Document(this.pdf);
            this.font = PdfFontFactory.createFont(
                    getClass().getResource("/fonts/THSarabunSPK-Regular.ttf").toString(),
                    PdfFontFactory.EmbeddingStrategy.FORCE_EMBEDDED
            );
            this.form = PdfAcroForm.getAcroForm(pdf, true);
            this.fields = form.getAllFormFields();
            this.pdf.addFont(font);

            for (PdfFormField field : fields.values()) {
                field.setFontAndSize(font, 14);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void write(String key, String value) {
        fields.get(key).setValue(value, true);
    }

    public void writeSignature(String key, File file) {
        try {
            PdfFormField field = fields.get(key);

            PdfArray position = field.getWidgets().getFirst().getRectangle();
            Image image = new Image(ImageDataFactory.create(file.toURI().toString()));

            image.setFixedPosition(
                    (float) position.getAsNumber(0).getValue(),
                    (float) position.getAsNumber(1).getValue()
            );
            image.scaleAbsolute(100, 16);
            document.add(image);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    public void writeHeaderRequestForm(Request request) {
        Student student = request.getStudent();
        Date date = new Date(request.getUpdatedAt());

        fields.get("DEAR_ADVISOR_NAME").setValue(student.getAdvisor().getFullName());
        fields.get("FULL_NAME").setValue(request.getStudent().getFullName());

        String[] studentId = student.getStudentId().split("");
        for (int i = 1; i <= 10; ++i) {
            fields.get("STD_ID_" + i).setValue(studentId[i - 1]);
        }

        fields.get("ACADEMIC_LEVEL").setValue(request.getAcademicLevel().toString());
        fields.get("FACULTY_NAME").setValue(student.getFaculty().getName());
        fields.get("DEPARTMENT_NAME").setValue(student.getDepartment().getName());
        fields.get("PHONE_NUMBER").setValue(request.getPhoneNumber());
        fields.get("REASON").setValue(request.getReason());
        fields.get("DAY").setValue(new SimpleDateFormat("dd").format(date));
        fields.get("MONTH").setValue(new SimpleDateFormat("MM").format(date));
        fields.get("YEAR").setValue(new SimpleDateFormat("yyyy").format(date));
    }

    public void merge(PdfDocument other) {
        PdfMerger merger = new PdfMerger(pdf);
        merger.merge(other, 1, other.getNumberOfPages());
        merger.close();
        other.close();
    }

    public void close() {
        form.flattenFields();
        pdf.close();

        if (requireToSwapFile) {
            try {
                Files.deleteIfExists(file.toPath());
                new File(file.toPath() + FILE_SWAPPER_EXTENSION)
                        .renameTo(file);

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

    }
}
