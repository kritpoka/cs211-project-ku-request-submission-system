package ku.cs.models.requests.types;

public class Request {
    private String firstName;
    private String lastName;
    private String studentId;
    private String level;
    private String phone;
    private String faculty;
    private String department;
    private String advisor;
    private String email;
    private String date;

    public Request(String firstName, String lastName, String studentId, String level, String phone, String faculty, String department, String advisor, String email, String date) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.studentId = studentId;
        this.level = level;
        this.phone = phone;
        this.faculty = faculty;
        this.department = department;
        this.advisor = advisor;
        this.email = email;
        this.date = date;
    }

    public String getAdvisor() { return advisor;}

    public String getFirstName() { return firstName; }

    public String getLastName() { return lastName; }

    public String getStudentId() { return studentId; }

    public String getLevel() { return level; }

    public String getPhone() { return phone; }

    public String getFaculty() { return faculty; }

    public String getDepartment() { return department; }

    public String getEmail() { return email; }

    public String getDate() { return date; }
}


