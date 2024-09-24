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

    public void save() {
        datasource.write(faculties);
    }

    public void addNewFaculty(Faculty faculty) {
        faculties.add(faculty);
        save();
    }

    public Faculty findFacultyByCode(String facultyCode) {
        for (Faculty faculty : faculties) {
            if (faculty.isCode(facultyCode))
                return faculty;
        }

        return null;
    }

    public Faculty findFacultyByName(String facultyName) {
        for (Faculty faculty : faculties) {
            if (faculty.isName(facultyName))
                return faculty;
        }

        return null;
    }

    public ArrayList<Faculty> getFaculties() {
        return faculties;
    }


    public void changeFacultyDataByCode(String facultyCode, String newFacultyCode, String newFacultyName) {
        for (Faculty faculty : faculties) {
            if (faculty.isCode(facultyCode)) {
                faculty.setCode(newFacultyCode);
                faculty.setName(newFacultyName);
            }
        }
    }

}
