package ku.cs.models.faculties;

import ku.cs.services.Validator;
import ku.cs.services.datasources.faculties.FacultyListDatasource;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class FacultyList {
    private ArrayList<Faculty> faculties;
    private FacultyListDatasource datasource;
    private Validator validator = new Validator();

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

    @SafeVarargs
    private Faculty findOne(Predicate<Faculty>... predicates) {
        Predicate<Faculty> filters = Stream
                .of(predicates)
                .reduce(Predicate::and)
                .orElse(x -> true);

        return faculties
                .stream()
                .filter(filters)
                .findFirst()
                .orElse(null);
    }

    public Faculty findByCode(String code) {
        return findOne(faculties -> faculties.isCode(code));
    }

    public Faculty findByName(String name) {
        return findOne(faculties -> faculties.isName(name));
    }

    @SafeVarargs
    public final List<Faculty> getFaculties(Predicate<Faculty>... predicates) {
        Predicate<Faculty> allPredicate = Stream.of(predicates)
                .reduce(Predicate::and)
                .orElse(x -> true);

        return faculties.stream().filter(allPredicate).toList();
    }

    public void addNewFaculty(String code, String name) {
        if (code.isEmpty())
            throw new IllegalArgumentException("รหัสคณะต้องไม่ว่างเปล่า");

        if (name.isEmpty())
            throw new IllegalArgumentException("ชื่อคณะต้องไม่ว่างเปล่า");

        if (!validator.isAlphaNumber(code))
            throw new IllegalArgumentException("รหัสคณะต้องเป็นภาษาอังกฤษและตัวเลขเท่านั้น");

        if (!validator.isThai(name))
            throw new IllegalArgumentException("ชื่อคณะต้องเป็นภาษาไทยเท่านั้น");

        if (findByCode(code) != null)
            throw  new IllegalArgumentException("รหัสคณะนี้มีอยู่ในระบบอยู่แล้ว");

        if (findByName(name) != null)
            throw new IllegalArgumentException("ชื่อคณะนี้มีอยู่ในระบบอยู่แล้ว");

        faculties.add(new Faculty(code, name));
        save();
    }

    public void updateFacultyByCode(String code, String name, String oldCode) {
        if (code.isEmpty() || oldCode.isEmpty())
            throw new IllegalArgumentException("รหัสคณะต้องไม่ว่างเปล่า");

        if (name.isEmpty())
            throw new IllegalArgumentException("ชื่อคณะต้องไม่ว่างเปล่า");

        if (!validator.isAlphaNumber(code))
            throw new IllegalArgumentException("รหัสคณะต้องเป็นภาษาอังกฤษและตัวเลขเท่านั้น");

        if (!validator.isThai(name))
            throw new IllegalArgumentException("ชื่อคณะต้องเป็นภาษาไทยเท่านั้น");

        Faculty faculty = findByCode(oldCode);

        if (!faculty.isCode(code) && findByCode(code) != null)
            throw new IllegalArgumentException("รหัสคณะนี้มีอยู่ในระบบอยู่แล้ว");

        if (!faculty.isName(name) && findByName(name) != null)
            throw new IllegalArgumentException("ชื่อคณะนี้มีอยู่ในระบบอยู่แล้ว");

        faculty.setCode(code);
        faculty.setName(name);
        save();
    }
}
