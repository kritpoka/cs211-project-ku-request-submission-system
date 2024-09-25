package ku.cs.services.datasources.users;

import ku.cs.models.users.roles.Advisor;
import ku.cs.services.Datasource;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.util.ArrayList;

public class AdvisorDatasource extends Datasource<Advisor> {
    public AdvisorDatasource(String directoryName, String fileName) {
        super(directoryName, fileName);
    }

    @Override
    public ArrayList<Advisor> read() {
        ArrayList<Advisor> students = new ArrayList<>();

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

                String advisorCode = data[8].trim();
                String facultyCode = data[9].trim();
                String departmentCode = data[10].trim();

                students.add(
                        new Advisor(
                                username,
                                password,
                                email,
                                firstName,
                                lastName,
                                profileImage,
                                lastLogin,
                                status,
                                advisorCode,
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
    public void write(ArrayList<Advisor> data) {
        try (BufferedWriter buffer = this.writeBuffer()) {
            for (Advisor advisor : data) {
                buffer.append(
                        String.join(",",
                                advisor.getUsername(),
                                advisor.getPassword(),
                                advisor.getEmail(),
                                advisor.getFirstName(),
                                advisor.getLastName(),
                                advisor.getProfileImage(),
                                advisor.getLastLogin().toString(),
                                advisor.getStatus().toString(),
                                advisor.getAdvisorCode(),
                                advisor.getFacultyCode(),
                                advisor.getDepartmentCode()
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
