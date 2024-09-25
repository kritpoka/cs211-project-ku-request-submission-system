package ku.cs.services.converters;

import javafx.util.StringConverter;
import ku.cs.models.faculties.Faculty;

public class FacultyConverter extends StringConverter<Faculty> {
    @Override
    public Faculty fromString(String facultyAsString) {
        String[] data = facultyAsString.split(" ");

        return new Faculty(data[0], data[1]);
    }

    @Override
    public String toString(Faculty faculty) {
        return faculty.getName();
    }
}
