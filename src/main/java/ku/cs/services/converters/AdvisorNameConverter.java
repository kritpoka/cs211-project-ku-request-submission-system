package ku.cs.services.converters;

import javafx.util.StringConverter;
import ku.cs.models.users.roles.Advisor;

public class AdvisorNameConverter extends StringConverter<Advisor> {
    @Override
    public String toString(Advisor advisor) {
        return advisor == null ? "ไม่ระบุ" : advisor.getFullName();
    }

    @Override
    public Advisor fromString(String string) {
        return null;
    }
}
