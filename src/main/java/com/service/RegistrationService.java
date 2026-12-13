@Service
public class RegistrationService {
    RegistrationRepository registrationRepository;

    public RegistrationService(RegistrationRepository registrationRepository) {
        this.registrationRepository = registrationRepository;
    }


    public List<Registration> getRegistrations() {
        return registrationRepository.getRegistration();
    }

    public Registration getRegistrationById(int id){
        return registrationRepository.getRegistrationById(id);
    }

    public Registration Save(Registration registration){
        return registrationRepository.Save(registration);
    }

    public boolean Update(Registration registration) {
        return registrationRepository.Update(registration);
    }

    public boolean Delete(int id) {
        return registrationRepository.Delete(id);
    }
}