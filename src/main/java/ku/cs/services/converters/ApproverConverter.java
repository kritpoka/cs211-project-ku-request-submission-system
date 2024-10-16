package ku.cs.services.converters;

import javafx.util.StringConverter;
import ku.cs.models.users.roles.Approver;

public class ApproverConverter extends StringConverter<Approver> {
    @Override
    public String toString(Approver approver) {
        return approver == null ? "" : approver.getFullName();
    }

    @Override
    public Approver fromString(String string) {
        return null;
    }
}
