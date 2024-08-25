package ku.cs.models.users;

import ku.cs.models.users.roles.Admin;
import ku.cs.services.datasources.users.AdminListDatasource;

import java.util.ArrayList;

public class AdminList {
    private ArrayList<Admin> admins;
    private AdminListDatasource datasource;

    public AdminList() {
        datasource = new AdminListDatasource(
                "data/users",
                "admin-list.csv"
        );
        admins = datasource.read();
    }

    public void save() {
        datasource.write(admins);
    }

    public ArrayList<Admin> getAdmins() {
        return admins;
    }
}
