package ku.cs.services.datasources.users;

import ku.cs.models.users.roles.Admin;
import ku.cs.services.Datasource;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.util.ArrayList;

public class AdminListDatasource extends Datasource<Admin> {
    public AdminListDatasource(String directoryName, String fileName) {
        super(directoryName, fileName);
    }

    @Override
    public ArrayList<Admin> read() {
        ArrayList<Admin> admins = new ArrayList<>();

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

                admins.add(new Admin(username, password, email, firstName, lastName, profileImage, lastLogin, status));
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return admins;
    }

    @Override
    public void write(ArrayList<Admin> data) {
        try (BufferedWriter buffer = this.writeBuffer()) {
            for (Admin admin : data) {
                buffer.append(
                        String.join(",",
                                admin.getUsername(),
                                admin.getPassword(),
                                admin.getEmail(),
                                admin.getFirstName(),
                                admin.getLastName(),
                                admin.getProfileImage(),
                                admin.getLastLogin().toString(),
                                admin.getStatus().toString()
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
