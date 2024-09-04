package ku.cs.services.datasources.departments;

import ku.cs.models.departments.DepartmentStudent;
import ku.cs.services.Datasource;

import java.io.BufferedReader;
import java.util.ArrayList;

public class StudentListDatasource extends Datasource<DepartmentStudent> {

    public StudentListDatasource(String directoryName, String fileName) {
        super(directoryName, fileName);
    }

    @Override
    public ArrayList<DepartmentStudent> read() {
        ArrayList<DepartmentStudent> departmentStudents = new ArrayList<>();

        try(BufferedReader buffer = this.readBuffer()){
            String line = "";

            while((line = buffer.readLine()) != null){
                if(line.isEmpty()){
                    continue;
                }

                String[] data = line.split(",");

                String studentId = data[0].trim();
                String name = data[1].trim();
                String email = data[2].trim();
                String department = data[3].trim();
                String advisor = data[4].trim();

                departmentStudents.add(new DepartmentStudent(studentId, name, email, department, advisor));
            }
        }catch(Exception e){
            throw new RuntimeException(e);
        }

        return departmentStudents;
    }

    @Override
    public void write(ArrayList<DepartmentStudent> data) {

    }
}
