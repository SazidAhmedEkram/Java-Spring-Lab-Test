public class StudentRepository {

    @repository
    private static List<Registration> registrations = new ArrayList<>();

    static {
        registrations.add(new Registration(1, 1, 1, LocalDate.now(), "PENDING"));

    }

    public List<Registration> getRegistrations() {
        return registrations;
    }

    public Registration getRegistrationById(int id){
        for(Registration s : registrations){
            if(s.getId() == id){
                return s;
            }
        }
        throw new IllegalArgumentException(
                "Registration id not found"
        );
    }

    public Registration Save(Registration registration){
        for(Registration s : registrations){
            if(s.getId() == registration.getId()){
                throw new IllegalArgumentException(
                        "Registration id already exists"
                );
            }
            registrations.add(registration);
            return registration;
        }
    }

    public boolean Update(Registration registration){
        for(Registration s : registrations){
            if(s.getId() == registration.getId()){
                s.setStudentId(registration.getStudentId());
                s.setCourseId(registration.getCourseId());
                s.setregistrationDate(registration.getregistrationDate());
                s.setStatus(registration.getStatus());
                return true;
                );
            }
            return false;
        }

        public boolean Delete(int id){
            for(Registration s : registrations){
                if(s.getId() == id) {
                    registrations.remove(s);
                    return true;
                }
            }
            return false;
        }


    }