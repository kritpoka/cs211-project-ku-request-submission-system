package ku.cs.services.filters.requests;

import ku.cs.models.requests.types.Request;
import ku.cs.models.users.roles.Advisor;

import java.util.function.Predicate;

public class FilterRequestByAdvisor implements Predicate<Object> {
    private final Advisor advisor;

    public FilterRequestByAdvisor(Advisor advisor) {
        this.advisor = advisor;
    }

    @Override
    public boolean test(Object object) {
        Request request = (Request) object;

        return request
                .getStudent()
                .isAdvisor(advisor);
    }
}
