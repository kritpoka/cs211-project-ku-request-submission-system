package ku.cs.models.users;

import ku.cs.models.users.roles.Advisor;
import ku.cs.services.datasources.users.AdvisorDatasource;

import java.util.ArrayList;

public class AdvisorList {
    private ArrayList<Advisor> advisors;
    private AdvisorDatasource datasource;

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

    public Advisor findAdvisorByCode(String code) {
        for (Advisor advisor : advisors)
            if (advisor.isAdvisorCode(code))
                return advisor;

        return null;
    }

    public void addNewAdvisor(Advisor advisor) {
        advisors.add(advisor);
        save();
    }

    public ArrayList<Advisor> getAdvisors() {
        return advisors;
    }
}
