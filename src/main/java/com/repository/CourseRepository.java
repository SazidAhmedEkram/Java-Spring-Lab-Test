public class CourseRepository {

    @repository
    private static List<Course> courses = new ArrayList<>();

    static {
        courses.add(new Student(1, "CS101", "Java", 3, "Fall"));

    }

    public List<Course> getCourses() {
        return courses;
    }

    public Course getCourseById(int id){
        for(Course s : courses){
            if(s.getId() == id){
                return s;
            }
        }
        throw new IllegalArgumentException(
                "Course id not found"
        );
    }

    public Course Save(Course course){
        for(Course s : courses){
            if(s.getId() == course.getId()){
                throw new IllegalArgumentException(
                        "Course id already exists"
                );
            }
            courses.add(course);
            return course;
        }
    }

    public boolean Update(Course course){
        for(Course s : courses){
            if(s.getId() == course.getId()){
                s.setId(course.getId());
                s.setName(course.getCourseCode());
                s.setEmail(course.getCourseName());
                s.setPhone(course.getCredit());
                s.setDepartment(course.getSemester());
                return true;
                );
            }
            return false;
        }

        public boolean Delete(int id){
            for(Course s : courses){
                if(s.getId() == id) {
                    courses.remove(s);
                    return true;
                }
            }
            return false;
        }


    }