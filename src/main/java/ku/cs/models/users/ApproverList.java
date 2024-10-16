package ku.cs.models.users;

import ku.cs.models.faculties.Department;
import ku.cs.models.faculties.Faculty;
import ku.cs.models.users.enums.ApproverRole;
import ku.cs.models.users.roles.Approver;
import ku.cs.services.Validator;
import ku.cs.services.datasources.users.ApproverListDatasource;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class ApproverList {
    private ArrayList<Approver> approvers;
    private ApproverListDatasource datasource;

    private UserList userList;
    private Validator validator = new Validator();

    public ApproverList() {
        datasource = new ApproverListDatasource(
                "data/users",
                "approver-list.csv"
        );
        approvers = datasource.read();
    }

    public void save() {
        datasource.write(approvers);
    }

    @SafeVarargs
    private Approver findOne(Predicate<Approver>... predicates) {
        Predicate<Approver> filters = Stream
                .of(predicates)
                .reduce(Predicate::and)
                .orElse(x -> true);

        return approvers
                .stream()
                .filter(filters)
                .findFirst()
                .orElse(null);
    }

    @SafeVarargs
    private List<Approver> findMany(Predicate<Approver>... predicates) {
        Predicate<Approver> filters = Stream
                .of(predicates)
                .reduce(Predicate::and)
                .orElse(x -> true);

        return approvers
                .stream()
                .filter(filters).toList();
    }

    public Approver findById(String id) {
        return findOne(approver -> approver.isId(id));
    }

    public Approver findByFullName(String firstName, String lastName) {
        return findOne(approver ->
                approver.isFirstName(firstName) &&
                approver.isLastName(lastName)
        );
    }

    public ArrayList<Approver> getApprovers() {
        return approvers;
    }

    public List<Approver> getApproversByFaculty(Faculty faculty, Predicate<Approver>... predicates) {
        Predicate<Approver> filters = Stream
                .of(predicates)
                .reduce(Predicate::and)
                .orElse(x -> true);

        return findMany(approver -> {
            return approver.isFaculty(faculty) &&
                    approver.getDepartment() == null;
        }, filters);
    }

    public List<Approver> getApproversByDepartment(Department department, Predicate<Approver>... predicates) {
        Predicate<Approver> filters = Stream
                .of(predicates)
                .reduce(Predicate::and)
                .orElse(x -> true);

        return findMany(approver -> approver.isDepartment(department), filters);
    }

    public void addNewApprover(String firstName, String lastName, ApproverRole role, Faculty faculty, Department department) {
        if (firstName.isEmpty() || lastName.isEmpty())
            throw new IllegalArgumentException("กรุณากรอกชื่อจริงและนามสกุล");

        if (!validator.isThai(firstName) || !validator.isThai(lastName))
            throw new IllegalArgumentException("ชื่อจริงและนามสกุลต้องเป็นภาษาไทยเท่านั้น");

        if (findByFullName(firstName, lastName) != null)
            throw new IllegalArgumentException("ชื่อจริงและนามสกุลนี้มีอยู่ในระบบอยู่แล้ว");

        if (role == null)
            throw new IllegalArgumentException("กรุณาเลือกตำแหน่ง");

        approvers.add(
                new Approver(
                        UUID.randomUUID().toString(),
                        firstName,
                        lastName,
                        role,
                        faculty,
                        department
                )
        );
        save();
    }

    public void updateApproverById(String firstName, String lastName, ApproverRole role, String approverId) {
        String fullName = firstName + " " + lastName;

        if (firstName.isEmpty() || lastName.isEmpty())
            throw new IllegalArgumentException("กรุณากรอกชื่อจริงและนามสกุล");

        if (!validator.isThai(firstName) || !validator.isThai(lastName))
            throw new IllegalArgumentException("ชื่อจริงและนามสกุลต้องเป็นภาษาไทยเท่านั้น");

        if (role == null)
            throw new IllegalArgumentException("กรุณาเลือกตำแหน่ง");

        Approver approver = findById(approverId);

        if (!approver.isFullName(fullName))
            if (findByFullName(firstName, lastName) != null)
                throw new IllegalArgumentException("ชื่อจริงและนามสกุลนี้มีอยู่ในระบบอยู่แล้ว");

        approver.setFirstName(firstName);
        approver.setLastName(lastName);
        approver.setRole(role);

        save();
    }
}
