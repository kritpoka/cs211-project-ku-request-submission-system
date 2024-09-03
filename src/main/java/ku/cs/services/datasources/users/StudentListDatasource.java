package ku.cs.services.datasources.users;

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
                String lastLogin = data[5].trim();
                Boolean isSuspended = Boolean.parseBoolean(data[6].trim());
                String studentId = data[7].trim();
                String facultyCode = data[8].trim();
                String departmentCode = data[9].trim();

                students.add(
                        new Student(
                                username,
                                password,
                                email,
                                firstName,
                                lastName,
                                lastLogin,
                                isSuspended,
                                studentId,
                                facultyCode,
                                departmentCode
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
                                student.getLastLogin(),
                                student.getIsSuspended().toString(),
                                student.getStudentId(),
                                student.getFacultyCode(),
                                student.getDepartmentCode()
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
