package ku.cs.models.faculties;

public class Department {
    private String code;
    private String name;
    private String facultyCode;

    public Department(String code, String name, String facultyCode) {
        this.code = code;
        this.name = name;
        this.facultyCode = facultyCode;
    }

    public String getCode() {
        return code;
    }

    public String getFacultyCode() {
        return facultyCode;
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

    public void setFacultyCode(String facultyCode) {
        this.facultyCode = facultyCode;
    }

    public boolean isCode(String code) {
        return this.code.equals(code);
    }

    public boolean isName(String name){
        return this.name.equals(name);
    }

    public boolean isFacultyCode(String facultyCode) {
        return this.facultyCode.equals(facultyCode);
    }

    public boolean isDepartmentNameContains(String name) {
        return this.name.contains(name);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Department other))
            return false;

        return this.code.equals(other.getCode());
    }

    @Override
    public String toString() {
        return String.format("%s %s %s", code, name, facultyCode);
    }
}
