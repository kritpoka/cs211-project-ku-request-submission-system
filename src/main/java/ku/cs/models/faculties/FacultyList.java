package ku.cs.models.faculties;

import ku.cs.services.datasources.faculties.FacultyListDatasource;

import java.util.ArrayList;

public class FacultyList {
    private ArrayList<Faculty> faculties;
    private FacultyListDatasource datasource;

    public FacultyList() {
        datasource = new FacultyListDatasource(
                "data/faculties",
                "faculty-list.csv"
        );
        faculties = datasource.read();
    }

    public Faculty getFacultyNameByCode(String code) {
        for (Faculty faculty : faculties)
            if (faculty.isCode(code))
                return faculty;

        return null;
    }

    public void save() {
        datasource.write(faculties);
    }

    public ArrayList<Faculty> getFaculties() {
        return faculties;
    }
}
