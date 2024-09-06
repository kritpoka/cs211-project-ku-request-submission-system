package ku.cs.services.datasources.faculties;


import ku.cs.models.faculties.Department;
import ku.cs.services.Datasource;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.util.ArrayList;

public class DepartmentListDatasource extends Datasource<Department> {
    public DepartmentListDatasource(String directoryName, String fileName) {
        super(directoryName, fileName);
    }

    @Override
    public ArrayList<Department> read() {
        ArrayList<Department> departments = new ArrayList<>();

        try (BufferedReader buffer = this.readBuffer()) {
            String line = "";

            while ((line = buffer.readLine()) != null) {
                if (line.isEmpty())
                    continue;

                String[] data = line.split(",");

                String departmentCode = data[0].trim();
                String departmentName = data[1].trim();
                String facultyCode = data[2].trim();

                departments.add(new Department(departmentCode, departmentName, facultyCode));
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return departments;
    }

    @Override
    public void write(ArrayList<Department> data) {
        try (BufferedWriter buffer = this.writeBuffer()) {
            for (Department department : data) {
                buffer.append(
                        String.join(",",
                                department.getCode(),
                                department.getName(),
                                department.getFacultyCode()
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
