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

import java.io.*;
import java.net.MalformedURLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

public class PDFWriter {
    private final PdfDocument pdf;
    private final Document document;
    private final PdfFont font;
    private final Map<String, PdfFormField> fields;
    private final PdfAcroForm form;

    public PDFWriter(String src, String dest) {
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
        fields.get(key).setReadOnly(true);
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
            field.setReadOnly(true);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    public void writeHeaderRequestForm(Request request) {
        Student student = request.getStudent();
        Date date = new Date(request.getUpdatedAt());

        write("DEAR_ADVISOR_NAME", student.getAdvisor().getFullName());
        write("FULL_NAME", request.getStudent().getFullName());

        String[] studentId = student.getStudentId().split("");
        for (int i = 1; i <= 10; ++i) {
            write("STD_ID_" + i, studentId[i - 1]);
        }

        write("ACADEMIC_LEVEL", request.getAcademicLevel().toString());
        write("FACULTY_NAME", student.getFaculty().getName());
        write("DEPARTMENT_NAME", student.getDepartment().getName());
        write("PHONE_NUMBER", request.getPhoneNumber());
        write("REASON", request.getReason());
        write("DAY", new SimpleDateFormat("dd").format(date));
        write("MONTH", new SimpleDateFormat("MM").format(date));
        write("YEAR", new SimpleDateFormat("yyyy").format(date));

        if (fields.get("SIGN_DAY") != null) {
            write("SIGN_DAY", new SimpleDateFormat("dd").format(date));
            write("SIGN_MONTH", new SimpleDateFormat("MM").format(date));
            write("SIGN_YEAR", new SimpleDateFormat("yyyy").format(date));
        }
    }

    public void merge(PdfDocument other) {
        PdfMerger merger = new PdfMerger(pdf);
        merger.merge(other, 1, other.getNumberOfPages());
        merger.close();
        other.close();
    }

    public void close() {
        pdf.close();
    }
}
