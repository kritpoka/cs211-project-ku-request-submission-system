package ku.cs.models.users.roles;

import ku.cs.models.faculties.Department;
import ku.cs.models.faculties.Faculty;
import ku.cs.models.users.enums.ApproverRole;
import ku.cs.services.Utils;

public class Approver {
    private String id;
    private String firstName;
    private String lastName;
    private ApproverRole role;
    private Faculty faculty;
    private Department department;
    private String fullName;

    public Approver(String id, String firstName, String lastName, ApproverRole role, Faculty faculty, Department department) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.role = role;
        this.faculty = faculty;
        this.department = department;
        this.fullName = firstName + " " + lastName;
    }

    public String getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public ApproverRole getRole() {
        return role;
    }

    public String getRoleLabel() {
        return switch (this.getRole()) {
            case DEAN -> "คณบดีคณะ" + faculty.getName();
            case DEPUTY_DEAN -> "รองคณบดีคณะ" + faculty.getName();
            case ACTING_DEAN -> "รักษาการณ์แทนคณบดี" + faculty.getName();
            case DEPARTMENT_HEAD -> "หัวหน้าภาควิชา" + department.getName();
            case DEPUTY_DEPARTMENT_HEAD -> "รองหัวหน้าภาควิชา" + department.getName();
            case ACTING_DEPARTMENT_HEAD -> "รักษาการณ์แทนหัวหน้าภาควิชา" + department.getName();
            default -> "ไม่สามารถระบุได้";
        };
    }

    public Faculty getFaculty() {
        return faculty;
    }

    public Department getDepartment() {
        return department;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setRole(ApproverRole role) {
        this.role = role;
    }

    public boolean isId(String id) {
        return this.id.equals(id);
    }

    public boolean isFullNameContain(String fullName){
        return this.fullName.contains(fullName);
    }
    public boolean isFirstName(String firstName) {
        return this.firstName.equals(firstName);
    }

    public boolean isLastName(String lastName) {
        return this.lastName.equals(lastName);
    }

    public boolean isFullNameContains(String fullName) {
        return this.firstName.contains(fullName) || this.lastName.contains(fullName);
    }
}
