
@RestController
@RouteMapping("/api/course")
public class CourseController{
    CourseService courseService;
    public CourseController(CourseService courseService)
    {
        this.courseService = courseService;
    }

    @GetMapping
    public List<Course> getCourses(){
        return courseService.getCourse();
    }

    @GetMapping("/{id}")
    public Course getCourseById(@PathVariable int id){
        return courseService.getCourseById(id);
    }

    @PostMapping
    public Course Save(@FromBody Course course){
        return courseService.Save(course);
    }

    @PutMapping
    public boolean Update(@FromBody Course course){
        return courseService.Updtae(course);
    }

    @DeleteMapping("/{id}")
    public boolean Delete(@PathVariable int id){
        return courseService.Delete(id);
    }
}