package ku.cs.models.users;

import com.dustinredmond.fxalert.FXAlert;
import ku.cs.models.faculties.Department;
import ku.cs.models.faculties.Faculty;
import ku.cs.models.users.roles.Advisor;
import ku.cs.services.Utils;
import ku.cs.services.Validator;
import ku.cs.services.datasources.users.AdvisorDatasource;

import java.util.ArrayList;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class AdvisorList {
    private ArrayList<Advisor> advisors;
    private AdvisorDatasource datasource;

    private UserList userList;
    private Validator validator = new Validator();

    public AdvisorList() {
        datasource = new AdvisorDatasource(
                "data/users",
                "advisor-list.csv"
        );
        advisors = datasource.read();
    }

    public void save() {
        datasource.write(advisors);
    }

    @SafeVarargs
    private Advisor findOne(Predicate<Advisor>... predicates) {
        Predicate<Advisor> filters = Stream
                .of(predicates)
                .reduce(Predicate::and)
                .orElse(x -> true);

        return advisors
                .stream()
                .filter(filters)
                .findFirst()
                .orElse(null);
    }

    public Advisor findByCode(String code) {
        return findOne(advisor -> advisor.isAdvisorCode(code));
    }

    public ArrayList<Advisor> getAdvisors() {
        return advisors;
    }

    public void addNewAdvisor(String username, String password, String firstName, String lastName, String advisorCode, Faculty faculty, Department department) {
        userList = new UserList();

        if (firstName.isEmpty() || lastName.isEmpty())
            throw new IllegalArgumentException("กรุณากรอกชื่อจริงและนามสกุล");

        if (!validator.isThai(firstName) || !validator.isThai(lastName))
            throw new IllegalArgumentException("ชื่อจริงและนามสกุลต้องเป็นภาษาไทยเท่านั้น");

        if (!validator.min(username, 6))
            throw new IllegalArgumentException("ชื่อบัญชีผู้ใช้ต้องมีอย่างน้อย 6 ตัวอักษร");

        if (userList.findByUsername(username) != null)
            throw new IllegalArgumentException("ชื่อบัญชีผู้ใช้งานมีอยู่ในระบบอยู่แล้ว");

        if (!validator.min(password, 6))
            throw new IllegalArgumentException("รหัสผ่านต้องมีอย่างน้อย 6 ตัวอักษร");

        if (!validator.isAlphaNumber(advisorCode))
            throw new IllegalArgumentException("รหัสอาจารย์ต้องเป็นภาษาอังกฤษและตัวเลขเท่านั้น");

        if (findByCode(advisorCode) != null)
            throw new IllegalArgumentException("รหัสอาจารย์นี้มีอยู่ในระบบอยู่แล้ว");

        if (faculty == null)
            throw new IllegalArgumentException("กรุณาเลือกคณะที่ต้องการให้สังกัด");

        if (department == null)
            throw new IllegalArgumentException("กรุณาเลือกภาควิชาที่ต้องการให้สังกัด");

        advisors.add(
                new Advisor(
                        username,
                        Utils.hashPassword(password),
                        null,
                        firstName,
                        lastName,
                        null,
                        0L,
                        true,
                        advisorCode,
                        faculty,
                        department
                )
        );
        save();
    }

}
