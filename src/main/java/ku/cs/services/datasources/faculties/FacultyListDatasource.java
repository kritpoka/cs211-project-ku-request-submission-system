package ku.cs.services.datasources.faculties;


import ku.cs.models.faculties.Faculty;
import ku.cs.services.Datasource;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.util.ArrayList;

public class FacultyListDatasource extends Datasource<Faculty> {
    public FacultyListDatasource(String directoryName, String fileName) {
        super(directoryName, fileName);
    }

    @Override
    public ArrayList<Faculty> read() {
        ArrayList<Faculty> faculties = new ArrayList<>();

        try (BufferedReader buffer = this.readBuffer()) {
            String line = "";

            while ((line = buffer.readLine()) != null) {
                if (line.isEmpty())
                    continue;

                String[] data = line.split(",");

                String facultyCode = data[0].trim();
                String facultyName = data[1].trim();

                faculties.add(new Faculty(facultyCode, facultyName));
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return faculties;
    }

    @Override
    public void write(ArrayList<Faculty> data) {
        try (BufferedWriter buffer = this.writeBuffer()) {
            for (Faculty faculty : data) {
                buffer.append(
                        String.join(",",
                                faculty.getCode(),
                                faculty.getName()
                        )
                );
                buffer.append("\n");
            }

            buffer.flush();
            buffer.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
