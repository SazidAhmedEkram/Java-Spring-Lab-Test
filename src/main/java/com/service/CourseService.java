@Service
public class CourseService {
    CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> getCourses() {
        return courseRepository.getCourse();
    }


    public Course getCourseById(int id){
        return courseRepository.getCourseById(id);
    }

    public Course Save(Course course){
        return courseRepository.Save(course);
    }

    public boolean Update(Course course){
        return courseRepository.Updtae(course);
    }

    public boolean Delete(int id){
        return courseRepository.Delete(id);
    }
}