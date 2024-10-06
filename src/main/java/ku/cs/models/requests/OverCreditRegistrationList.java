package ku.cs.models.requests;

import ku.cs.models.requests.types.LateRegistration;
import ku.cs.models.requests.types.OverCreditRegistration;
import ku.cs.services.datasources.requests.LateRegistrationListDatasource;
import ku.cs.services.datasources.requests.OverCreditRegistrationListDatasource;

import java.util.ArrayList;

public class OverCreditRegistrationList {
    private ArrayList<OverCreditRegistration> requests;
    private OverCreditRegistrationListDatasource datasource;

    public OverCreditRegistrationList() {
        datasource = new OverCreditRegistrationListDatasource(
                "data/requests",
                "over-credit-registration-list.csv"
        );
        requests = datasource.read();
    }

    public void save() {
        datasource.write(requests);
    }

    public void add(OverCreditRegistration request) {
        requests.add(request);
    }

    public ArrayList<OverCreditRegistration> getRequests() {
        return requests;
    }
}
