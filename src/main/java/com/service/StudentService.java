@Service
public class StudentService {
    StudentRepository studentRepository;
    public StudentService(StudentRepository studentRepository)
    {
        this.studentRepository = studentRepository;
    }

    public List<Student> getStudents(){
        return studentRepository.getStudent();
    }

    public Student getStudentById(int id){
        return studentRepository.getStudentById(id);
    }
    public Student Save(Student student){
        return studentRepository.Save(student);
    }
    public boolean Update(Student student){
        return studentRepository.Update(student);
    }

    public boolean Delete(int id){
        return studentRepository.Delete(id);
    }

}