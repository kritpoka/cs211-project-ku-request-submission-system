package ku.cs.models.departments;

import ku.cs.models.users.roles.User;
import ku.cs.services.datasources.departments.RequestListDatasource;

import java.util.ArrayList;

public class DepartmentRequestList {
    private ArrayList<DepartmentRequest> departmentRequests;
    private RequestListDatasource datasource;

    public DepartmentRequestList() {
        datasource = new RequestListDatasource(
          "data/departments"  ,
          "department-request-list.csv"
        );
        departmentRequests = datasource.read();
    }

    public void save(){
        datasource.write(departmentRequests);
    }

    public ArrayList<DepartmentRequest> getRequests() {
        return departmentRequests;
    }

    public Object findByName(String name){
        for (Object obj : departmentRequests)
            if (((DepartmentRequest)obj).isName(name))
                return obj;

        return null;
    }
}
