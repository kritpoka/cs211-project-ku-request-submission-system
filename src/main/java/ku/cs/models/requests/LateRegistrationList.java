package ku.cs.models.requests;

import ku.cs.models.requests.types.LateRegistration;
import ku.cs.services.datasources.requests.LateRegistrationListDatasource;

import java.util.ArrayList;

public class LateRegistrationList {
    private ArrayList<LateRegistration> requests;
    private LateRegistrationListDatasource datasource;

    public LateRegistrationList() {
        datasource = new LateRegistrationListDatasource(
                "data/requests",
                "late-registration-list.csv"
        );
        requests = datasource.read();
    }

    public void save() {
        datasource.write(requests);
    }

    public void add(LateRegistration request) {
        requests.add(request);
    }

    public ArrayList<LateRegistration> getRequests() {
        return requests;
    }
}
