package ku.cs.services.filters.requests;

import ku.cs.models.requests.types.Request;
import ku.cs.models.users.roles.User;
import ku.cs.services.Utils;

import java.util.function.Predicate;

public class FilterRequestByTypeLabel implements Predicate<Object> {
    private String keyword;
    private boolean contains;

    public FilterRequestByTypeLabel(String keyword) {
        this.keyword = keyword;
        this.contains = false;
    }

    public FilterRequestByTypeLabel(String keyword, boolean contains) {
        this.keyword = keyword;
        this.contains = contains;
    }

    @Override
    public boolean test(Object object) {
        Request request = (Request) object;

        return contains ?
                Utils.getRequestTypeLabel(request.getType()).equals(keyword) :
                Utils.getRequestTypeLabel(request.getType()).contains(keyword);
    }
}
