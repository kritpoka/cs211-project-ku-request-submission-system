package ku.cs.controllers.students;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import ku.cs.services.FXRouter;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Objects;

public class CreateRequestFormController {
    public MenuButton RequestSelectionMenu;
    @FXML private Label requestTypeLable;
    @FXML private TextField studentIdTextField;
    @FXML private TextField firstNameTextField;
    @FXML private TextField lastNameTextField;
    @FXML private TextField numberTextField;
    @FXML private TextField reasonTextField;
    @FXML private TextField emailTextField;
    @FXML private Label ReasonLabel;
    @FXML private Pane TermPane;
    @FXML private Pane YearPane;
    @FXML private Pane AddressPane;
    @FXML private Pane SemPane;
    @FXML private TextField TermTextfield;
    @FXML private TextField YearTextField;
    @FXML private TextField AddressTextField;
    @FXML private TextField SemTextField;
    public void initialize() {
        requestTypeLable.setText("ประเภทคำร้อง : -");
        TermPane.setVisible(false);
        YearPane.setVisible(false);
        AddressPane.setVisible(false);
        SemPane.setVisible(false);
    }
    public void onClickAddRequest() throws IOException {
        String studentId = studentIdTextField.getText();
        String firstName = firstNameTextField.getText();
        String lastName = lastNameTextField.getText();
        String number = numberTextField.getText();
        String reason = reasonTextField.getText();
        String email = emailTextField.getText();

        if (studentId.isEmpty() || firstName.isEmpty() || lastName.isEmpty() || number.isEmpty() || reason.isEmpty() || email.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("ข้อมูลไม่ครบ");
            alert.setHeaderText(null);
            alert.setContentText("กรุณากรอกข้อมูลให้ครบทุกช่อง");
            alert.showAndWait();
            return;
        }

        String selectedRequestType = requestTypeLable.getText().replace("ประเภทคำร้อง : ", "").trim();
        String filePath = "";
        if (selectedRequestType.equals("-")) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("ประเภทคำร้องไม่ถูกต้อง");
            alert.setHeaderText(null);
            alert.setContentText("กรุณาเลือกประเภทคำร้องที่ถูกต้อง");
            alert.showAndWait();
            return;
        }

        switch (selectedRequestType) {
            case "ลงทะเบียนเรียนล่าช้า":
                filePath = "data/requests/late-registration-list.csv";
                break;
            case "ลาพักการศึกษา":
                filePath = "data/requests/leave-absence-list.csv";
                break;
            case "ผ่อนผันค่าธรรมเนียมการศึกษา":
                filePath = "data/requests/postpone-tuition-list.csv";
                break;
            default:
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("ประเภทคำร้องไม่ถูกต้อง");
                alert.setHeaderText(null);
                alert.setContentText("กรุณาเลือกประเภทคำร้องที่ถูกต้อง");
                alert.showAndWait();
                return;
        }

        if (selectedRequestType.equals("ผ่อนผันค่าธรรมเนียมการศึกษา")) {
            String term = TermTextfield.getText();
            String year = YearTextField.getText();
            if (term.isEmpty() || year.isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("ข้อมูลไม่ครบ");
                alert.setHeaderText(null);
                alert.setContentText("กรุณากรอกข้อมูลเทอมและปีการศึกษาให้ครบ");
                alert.showAndWait();
                return;
            }
        } else if (selectedRequestType.equals("ลาพักการศึกษา")) {
            String address = AddressTextField.getText();
            String sem = SemTextField.getText();
            if (address.isEmpty() || sem.isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("ข้อมูลไม่ครบ");
                alert.setHeaderText(null);
                alert.setContentText("กรุณากรอกข้อมูลที่อยู่และภาคการศึกษาให้ครบ");
                alert.showAndWait();
                return;
            }
        }

        // เขียนข้อมูลลงไฟล์ CSV
        try (FileWriter fileWriter = new FileWriter(filePath, true)) {
            if (selectedRequestType.equals("ผ่อนผันค่าธรรมเนียมการศึกษา")) {
                String term = TermTextfield.getText();
                String year = YearTextField.getText();
                fileWriter.append(String.join(",", studentId, firstName, lastName, number, reason, term, year, email));
                fileWriter.append("\n");
            } else if (selectedRequestType.equals("ลงทะเบียนเรียนล่าช้า")) {
                fileWriter.append(String.join(",", studentId, firstName, lastName, number, reason, email));
                fileWriter.append("\n");
            } else if (selectedRequestType.equals("ลาพักการศึกษา")) {
                String address = AddressTextField.getText();
                String sem = SemTextField.getText();
                fileWriter.append(String.join(",", studentId, firstName, lastName, number, reason, address, sem, email));
                fileWriter.append("\n");
            }

            // แสดงข้อความยืนยัน
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("สำเร็จ");
            alert.setHeaderText(null);
            alert.setContentText("คำร้องถูกบันทึกเรียบร้อยแล้ว");
            alert.showAndWait();
            onClickClear();
        } catch (IOException e) {
            e.printStackTrace();
            // แสดงข้อความแสดงข้อผิดพลาดถ้าไม่สามารถเขียนไฟล์ได้
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("ข้อผิดพลาดในการบันทึก");
            alert.setHeaderText(null);
            alert.setContentText("ไม่สามารถบันทึกคำร้องได้");
            alert.showAndWait();
        }
    }


    @FXML
    private void handleMenuAction(javafx.event.ActionEvent event) {
        MenuItem menuItem = (MenuItem) event.getSource();
        String selectedRequestType = menuItem.getText();
        requestTypeLable.setText("ประเภทคำร้อง : " + selectedRequestType);
        if (Objects.equals(selectedRequestType, "ผ่อนผันค่าธรรมเนียมการศึกษา")) {
            TermPane.setVisible(true);
            YearPane.setVisible(true);
            SemPane.setVisible(false);
            AddressPane.setVisible(false);
            reasonTextField.setPrefHeight(60);
            reasonTextField.setLayoutY(80);
            ReasonLabel.setLayoutY(55);
        } else if (Objects.equals(selectedRequestType, "ลงทะเบียนเรียนล่าช้า")) {
            TermPane.setVisible(false);
            YearPane.setVisible(false);
            SemPane.setVisible(false);
            AddressPane.setVisible(false);
            reasonTextField.setPrefHeight(120);
            reasonTextField.setLayoutY(20);
            ReasonLabel.setLayoutY(-10);
        } else if (Objects.equals(selectedRequestType,"ลาพักการศึกษา")) {
            SemPane.setVisible(true);
            AddressPane.setVisible(true);
            TermPane.setVisible(false);
            YearPane.setVisible(false);
            reasonTextField.setPrefHeight(60);
            reasonTextField.setLayoutY(80);
            ReasonLabel.setLayoutY(55);
        }
    }

    @FXML
    private void onClickClear() throws IOException {
        studentIdTextField.clear();
        firstNameTextField.clear();
        lastNameTextField.clear();
        numberTextField.clear();
        reasonTextField.clear();
        emailTextField.clear();
        if (TermPane.isVisible()){
            TermTextfield.clear();
        }
        if (YearPane.isVisible()){
            YearTextField.clear();
        }
        if (AddressPane.isVisible()){
            AddressTextField.clear();
        }
        if (SemPane.isVisible()){
            SemTextField.clear();
        }
    }
}
