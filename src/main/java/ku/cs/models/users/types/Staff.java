package ku.cs.models.users.types;


public interface Staff {
    String getFacultyCode();
    String getDepartmentCode();
    void setFacultyCode(String facultyCode);
    void setDepartmentCode(String departmentCode);
    boolean isFacultyCode(String facultyCode);
    boolean isDepartmentCode(String departmentCode);
}
