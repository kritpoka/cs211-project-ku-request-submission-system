package ku.cs.models.users;

import ku.cs.models.users.roles.Admin;
import ku.cs.models.users.roles.Approver;
import ku.cs.services.datasources.users.ApproverListDatasource;

import java.util.ArrayList;

public class ApproverList {
    private ArrayList<Approver> approvers;
    private ApproverListDatasource datasource;

    public ApproverList() {
        datasource = new ApproverListDatasource(
                "data/users",
                "approver-list.csv"
        );
        approvers = datasource.read();
    }

    public void save() {
        datasource.write(approvers);
    }

    public void addNewApprover(Approver approver) {
        approvers.add(approver);
        save();
    }

    public Approver findApproverById(String id) {
        for (Approver approver : approvers) {
            if (approver.isId(id)) {
                return approver;
            }
        }

        return null;
    }

    public Approver findApproverByFullName(String fullName) {
        String[] data = fullName.split(" ");
        for (Approver approver : approvers) {
            if (approver.isFirstName(data[0]) && approver.isLastName(data[1])) {
                return approver;
            }
        }
        return null;
    }

    public ArrayList<Approver> getDepartmentApprovers() {
        ArrayList<Approver> list = new ArrayList<>();

        for (Approver approver : approvers) {
            if (approver.getDepartment() != null) {
                list.add(approver);
            }
        }

        return list;
    }

    public ArrayList<Approver> getFacultyApprovers() {
        ArrayList<Approver> list = new ArrayList<>();

        for (Approver approver : approvers) {
            if (approver.getDepartment() == null) {
                list.add(approver);
            }
        }

        return list;
    }

    public ArrayList<Approver> getApprovers() {
        return approvers;
    }

    public void setApproverById(Approver data, String id) {
        Approver approver = findApproverById(id);

        if (approver == null)
            return;

        approver.setFirstName(data.getFirstName());
        approver.setLastName(data.getLastName());
        approver.setRole(data.getRole());
    }
}
