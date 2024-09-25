package ku.cs.models.departments;

public class DepartmentRequest {
    private String studentId;
    private String name;
    private String requestType;
    private String requestStatus;
    private String advisor;
    private String dateTime;

    public DepartmentRequest(String studentId, String name, String requestType, String requestStatus, String advisor, String dateTime) {
        this.studentId = studentId;
        this.name = name;
        this.requestType = requestType;
        this.requestStatus = requestStatus;
        this.advisor = advisor;
        this.dateTime = dateTime;
    }

    public boolean isUsername(String studentId) {
        return this.studentId.equals(studentId);
    }

    public boolean isName(String name){
        return this.name.equals(name);
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setRequestType(String requestType) {
        this.requestType = requestType;
    }

    public void setRequestStatus(String requestStatus) {
        this.requestStatus = requestStatus;
    }

    public void setAdvisor(String advisor) {
        this.advisor = advisor;
    }

    public void setDateTime(String dateTime) {
        this.dateTime = dateTime;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getRequestType() {
        return requestType;
    }

    public String getRequestStatus() {
        return requestStatus;
    }

    public String getAdvisor() {
        return advisor;
    }

    public String getDateTime() {
        return dateTime;
    }
}
