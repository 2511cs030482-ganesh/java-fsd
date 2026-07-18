public class Student extends Person implements Enrollable {

    public Student(int id, String name) {
        super(id, name);
    }

    @Override
    public void enrollCourse(Course course) {
        System.out.println(name + " has enrolled in:");
        course.displayCourse();
    }
}