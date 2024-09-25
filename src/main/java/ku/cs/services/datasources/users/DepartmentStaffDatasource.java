package ku.cs.services.datasources.users;

import ku.cs.models.faculties.Department;
import ku.cs.models.faculties.DepartmentList;
import ku.cs.models.faculties.Faculty;
import ku.cs.models.faculties.FacultyList;
import ku.cs.models.users.roles.DepartmentStaff;
import ku.cs.services.Datasource;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.util.ArrayList;

public class DepartmentStaffDatasource extends Datasource<DepartmentStaff> {
    public DepartmentStaffDatasource(String directoryName, String fileName) {
        super(directoryName, fileName);
    }

    @Override
    public ArrayList<DepartmentStaff> read() {
        ArrayList<DepartmentStaff> departmentStaffs = new ArrayList<>();
        FacultyList facultyList = new FacultyList();
        DepartmentList departmentList = new DepartmentList();

        try (BufferedReader buffer = this.readBuffer()) {
            String line;

            while ((line = buffer.readLine()) != null) {
                if (line.isEmpty())
                    continue;

                String[] data = line.split(",");

                String username = data[0].trim();
                String password = data[1].trim();
                String email = data[2].trim();
                String firstName = data[3].trim();
                String lastName = data[4].trim();
                String profileImage = data[5].trim();
                Long lastLogin = Long.parseLong(data[6].trim());
                Boolean status = Boolean.parseBoolean(data[7].trim());

                Faculty faculty = facultyList.findFacultyByCode(data[8].trim());
                Department department = departmentList.findDepartmentByCode(data[9].trim());

                departmentStaffs.add(
                        new DepartmentStaff(
                                username,
                                password,
                                email,
                                firstName,
                                lastName,
                                profileImage,
                                lastLogin,
                                status,
                                faculty,
                                department
                        )
                );
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return departmentStaffs;
    }

    @Override
    public void write(ArrayList<DepartmentStaff> data) {
        try (BufferedWriter buffer = this.writeBuffer()) {
            for (DepartmentStaff staff : data) {
                buffer.append(
                        String.join(",",
                                staff.getUsername(),
                                staff.getPassword(),
                                staff.getEmail(),
                                staff.getFirstName(),
                                staff.getLastName(),
                                staff.getProfileImage(),
                                staff.getLastLogin().toString(),
                                staff.getStatus().toString(),
                                staff.getFaculty().getCode(),
                                staff.getDepartment().getCode()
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
