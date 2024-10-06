package ku.cs.models.requests.courses;

import ku.cs.services.datasources.requests.CourseListDatasource;

import java.util.ArrayList;

public class CourseList {
    private ArrayList<Course> courses;
    private CourseListDatasource datasource;

    public CourseList(){
        datasource = new CourseListDatasource(
          "data/requests",
          "request-course-list.csv"
        );
        courses = datasource.read();
    }

    public void save(){
        datasource.write(courses);
    }

    public void add(Course course){
        courses.add(course);
    }

    public Course findCourseById(String id){
        for (Course course : courses){
            if (course.isId(id)) {
                return course;
            }
        }

        return null;
    }

    public ArrayList<Course> getCourses() {
        return courses;
    }
}
