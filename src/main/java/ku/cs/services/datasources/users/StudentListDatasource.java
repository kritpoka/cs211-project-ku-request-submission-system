package ku.cs.services.datasources.users;

import ku.cs.models.faculties.Department;
import ku.cs.models.faculties.DepartmentList;
import ku.cs.models.faculties.Faculty;
import ku.cs.models.faculties.FacultyList;
import ku.cs.models.users.AdvisorList;
import ku.cs.models.users.roles.Advisor;
import ku.cs.models.users.roles.Student;
import ku.cs.services.Datasource;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.util.ArrayList;

public class StudentListDatasource extends Datasource<Student> {
    public StudentListDatasource(String directoryName, String fileName) {
        super(directoryName, fileName);
    }

    @Override
    public ArrayList<Student> read() {
        ArrayList<Student> students = new ArrayList<>();
        FacultyList facultyList = new FacultyList();
        DepartmentList departmentList = new DepartmentList();
        AdvisorList advisorList = new AdvisorList();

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

                String studentId = data[8].trim();
                Faculty faculty = facultyList.findFacultyByCode(data[9].trim());
                Department department = departmentList.findDepartmentByCode(data[10].trim());
                Advisor advisor = null;

                if (data.length > 11) {
                    advisor = advisorList.findAdvisorByCode(data[11].trim());
                }

                students.add(
                        new Student(
                                username,
                                password,
                                email,
                                firstName,
                                lastName,
                                profileImage,
                                lastLogin,
                                status,
                                studentId,
                                faculty,
                                department,
                                advisor
                        )
                );
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return students;
    }

    @Override
    public void write(ArrayList<Student> data) {
        try (BufferedWriter buffer = this.writeBuffer()) {
            for (Student student : data) {
                buffer.append(
                        String.join(",",
                                student.getUsername(),
                                student.getPassword(),
                                student.getEmail(),
                                student.getFirstName(),
                                student.getLastName(),
                                student.getProfileImage(),
                                student.getLastLogin().toString(),
                                student.getStatus().toString(),
                                student.getStudentId(),
                                student.getFaculty().getCode(),
                                student.getDepartment().getCode(),
                                student.getAdvisor() == null ? "" : student.getAdvisor().getAdvisorCode()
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
