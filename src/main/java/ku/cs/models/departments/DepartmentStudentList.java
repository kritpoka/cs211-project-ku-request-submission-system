package ku.cs.models.departments;

import ku.cs.services.datasources.departments.StudentListDatasource;
import ku.cs.services.datasources.faculties.DepartmentListDatasource;

import java.util.ArrayList;

public class DepartmentStudentList {
    private ArrayList<DepartmentStudent> departmentStudents;
    private StudentListDatasource datasource;

    public DepartmentStudentList(){
        datasource = new StudentListDatasource(
                "data/departments",
                "department-student-list.csv"
        );
        departmentStudents = datasource.read();
    }

    public void save(){
        datasource.write(departmentStudents);
    }

    public ArrayList<DepartmentStudent> getRequests() {
        return departmentStudents;
    }
}
