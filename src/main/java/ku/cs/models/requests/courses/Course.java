package ku.cs.models.requests.courses;

public class Course {
    private String id;
    private String code;
    private String lecturer;
    private String requestId;

    public Course(String id, String code, String lecturer, String requestId) {
        this.id = id;
        this.code = code;
        this.lecturer = lecturer;
        this.requestId = requestId;
    }

    public String getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public String getLecturer() {
        return lecturer;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public boolean isId(String id) {
        return this.id.equals(id);
    }

    public boolean isCode(String code) {
        return this.code.equals(code);
    }
}
