
@RestController
@RouteMapping("/api/student")
public class StudentController{
    StudentService studentService;
    public StudentService(StudentService studentService)
    {
        this.studentService = studentService;
    }

    @GetMapping
    public List<Student> getStudents(){
        return studentService.getStudent();
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable("id") int id){
        return studentService.getStudentById(id);
    }

    @PostMapping
    public Student Save(@FromBody Student student){
        return studentService.Save(student);
    }

    @PutMapping
    public boolean Update(@FromBody Student student){
        return studentService.Update(Student);
    }

    @DeleteMapping("/{id}")
    public boolean Delete(@PathVariable int id){
        return studentService.Delete(id);
    }
}