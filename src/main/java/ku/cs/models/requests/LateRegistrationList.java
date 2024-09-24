package ku.cs.models.requests;

import ku.cs.models.requests.types.LateRegistration;
import ku.cs.services.datasources.requests.LateRegistrationListDatasource;

import java.util.ArrayList;

public class LateRegistrationList {
    private ArrayList<LateRegistration> lateRegistrations;
    private LateRegistrationListDatasource datasource;

    public LateRegistrationList() {
        datasource = new LateRegistrationListDatasource(
                "data/requests",
                "late-registration-list.csv"
        );
        lateRegistrations = datasource.read();
    }

    public void save(){
        datasource.write(lateRegistrations);
    }

    public ArrayList<LateRegistration> getLateRegistrations() {
        return lateRegistrations;
    }

    public void add(LateRegistration lateRegistration){
        lateRegistrations.add(lateRegistration);
    }
}
