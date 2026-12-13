public class StudentRepository {

    @repository
    private static List<Student> students = new ArrayList<>();

    static {
        students.add(new Student(1, "Sazid", "sazid479@gmail.com", "0158624286", "CSE"));

    }

    public List<Student> getStudents() {
        return students;
    }

    public Student getStudentById(int id){
        for(Student s : students){
            if(s.getId() == id){
                return s;
            }
        }
        throw new IllegalArgumentException(
                "Student id not found"
        );
    }

    public Student Save(Student student){
        for(Student s : students){
            if(s.getId() == student.getId()){
                throw new IllegalArgumentException(
                        "Student id already exists"
                );
            }
            students.add(student);
            return student;
        }
    }

    public boolean Update(Student student){
        for(Student s : students){
            if(s.getId() == student.getId()){
                s.setId(student.getId());
                s.setName(student.getName());
                s.setEmail(student.getEmail());
                s.setPhone(student.getPhone());
                s.setDepartment(student.getDepartment());
                return true;
                );
            }
            return false;
    }

        public boolean Delete(int id){
            for(Student s : students){
                if(s.getId() == id) {
                    students.remove(s);
                    return true;
                }
        }
            return false;
    }


}