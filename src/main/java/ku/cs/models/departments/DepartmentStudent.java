package ku.cs.models.departments;

public class DepartmentStudent {
    private String studentId;
    private String name;
    private String email;
    private String department;
    private String advisor;

    public DepartmentStudent(String studentId, String name, String email, String department, String advisor) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.department = department;
        this.advisor = advisor;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setAdvisor(String advisor) {
        this.advisor = advisor;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getDepartment() {
        return department;
    }

    public String getAdvisor() {
        return advisor;
    }
}
