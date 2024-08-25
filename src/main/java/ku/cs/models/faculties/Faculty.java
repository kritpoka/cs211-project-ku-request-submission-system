package ku.cs.models.faculties;

public class Faculty {
    private String code;
    private String name;

    public Faculty(String code, String name) {
        this.code = code;
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setName(String name) {
        this.name = name;
    }

    protected boolean isCode(String code) {
        return this.code.equals(code);
    }
}
