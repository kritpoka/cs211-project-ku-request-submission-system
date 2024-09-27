package ku.cs.services.converters;

import javafx.util.StringConverter;
import ku.cs.models.faculties.Department;
import ku.cs.models.users.enums.ApproverRole;
import ku.cs.services.Utils;

public class ApproverRoleConverter extends StringConverter<ApproverRole> {
    private String suffix;

    public ApproverRoleConverter(String suffix) {
        this.suffix = suffix;
    }

    @Override
    public ApproverRole fromString(String approverRoleAsString) {
        return ApproverRole.valueOf(approverRoleAsString);
    }

    @Override
    public String toString(ApproverRole approverRole) {
        return Utils.getApproveRoleLabel(approverRole) + suffix;
    }
}
