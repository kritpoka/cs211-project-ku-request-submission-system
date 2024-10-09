package ku.cs.controllers.departments;

import com.dustinredmond.fxalert.FXAlert;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import ku.cs.models.users.AdvisorList;
import ku.cs.models.users.UserList;
import ku.cs.models.users.roles.Advisor;
import ku.cs.models.users.roles.Student;
import ku.cs.services.FXRouter;
import ku.cs.services.converters.AdvisorNameConverter;


public class StudentDetailController {
    @FXML TextField StudentFirstName;
    @FXML TextField StudentLastName;
    @FXML TextField StudentEmail;
    @FXML TextField StudentId;
    @FXML ComboBox<Advisor> AdvisorComboBox;

    @FXML Label FirstNameErrorLabel;
    @FXML Label LastNameErrorLabel;
    @FXML Label EmailErrorLabel;
    @FXML Label StudentIdErrorLabel;

    private UserList userList;
    private Student student;
    private AdvisorList advisorList;

    @FXML
    public void initialize(){
        userList = new UserList();
        advisorList = new AdvisorList();

        String studentId = (String) FXRouter.getData();
        student = (Student)userList.findByStudentId(studentId);

        showStudent(student);
        setAdvisorComboBox();
    }

    private void showStudent(Student student) {
        StudentFirstName.setText(student.getFirstName());
        StudentLastName.setText(student.getLastName());
        StudentEmail.setText(student.getEmail());
        StudentId.setText(student.getStudentId());
    }

    private void setAdvisorComboBox(){
        AdvisorComboBox.getItems().clear();
        AdvisorComboBox.getItems().add(null);

        for(Advisor advisor : advisorList.getAdvisors()){
            AdvisorComboBox.getItems().add(advisor);
        }

        AdvisorComboBox.setConverter(new AdvisorNameConverter());

        AdvisorComboBox.getSelectionModel().select(student.getAdvisor());
    }

    @FXML
    private void onClickBack() throws Exception{
        FXRouter.goTo("department/student-list");
    }

    @FXML
    private void onClickSave() throws Exception{
        String firstName = StudentFirstName.getText();
        String lastName = StudentLastName.getText();
        String email = StudentEmail.getText();
        String id = StudentId.getText();
        Advisor advisor = AdvisorComboBox.getSelectionModel().getSelectedItem();

        if(firstName.isEmpty() || lastName.isEmpty() || email.isEmpty() || id.isEmpty()){
            FXAlert.showWarning("กรอกข้อมูลไม่ครบถ้วน");
            return;
        }

        student.setFirstName(firstName);
        student.setLastName(lastName);
        student.setEmail(email);
        student.setStudentId(id);
        student.setAdvisor(advisor);

        userList.saveAll();

        FXRouter.goTo("department/student-list");
    }
}
