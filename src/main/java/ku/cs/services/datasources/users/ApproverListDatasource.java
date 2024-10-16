package ku.cs.services.datasources.users;

import ku.cs.models.faculties.Department;
import ku.cs.models.faculties.DepartmentList;
import ku.cs.models.faculties.Faculty;
import ku.cs.models.faculties.FacultyList;
import ku.cs.models.users.enums.ApproverRole;
import ku.cs.models.users.roles.Approver;
import ku.cs.services.Datasource;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.util.ArrayList;

public class ApproverListDatasource extends Datasource<Approver> {
    public ApproverListDatasource(String directoryName, String fileName) {
        super(directoryName, fileName);
    }

    @Override
    public ArrayList<Approver> read() {
        ArrayList<Approver> approvers = new ArrayList<>();

        FacultyList facultyList = new FacultyList();
        DepartmentList departmentList = new DepartmentList();

        try (BufferedReader buffer = this.readBuffer()) {
            String line;

            while ((line = buffer.readLine()) != null) {
                if (line.isEmpty())
                    continue;

                String[] data = line.split(",");

                String id = data[0].trim();
                String firstName = data[1].trim();
                String lastName = data[2].trim();
                ApproverRole approverRole = ApproverRole.values()[Integer.parseInt(data[3].trim())];
                Faculty faculty = facultyList.findByCode(data[4].trim());

                Department department = null;

                if (data.length > 5)
                    department = departmentList.findByCode(data[5].trim());

                approvers.add(new Approver(id, firstName, lastName, approverRole, faculty, department));
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return approvers;
    }

    @Override
    public void write(ArrayList<Approver> data) {
        try (BufferedWriter buffer = this.writeBuffer()) {
            for (Approver approver : data) {
                buffer.append(
                        String.join(",",
                                approver.getId(),
                                approver.getFirstName(),
                                approver.getLastName(),
                                String.valueOf(approver.getRole().ordinal()),
                                approver.getFaculty().getCode(),
                                approver.getDepartment() == null ? "" : approver.getDepartment().getCode()
                        )
                );
                buffer.append("\n");
            }

            buffer.flush();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
