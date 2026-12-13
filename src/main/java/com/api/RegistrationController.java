
@RestController
@RouteMapping("/api/registration")
public class RegistrationController{
    RegistrationService registrationService;
    public CourseController(RegistrationService registrationService)
    {
        this.registrationService = registrationService;
    }

    @GetMapping
    public List<Registration> getRegistrations() {
        return registrationService.getRegistration();
    }


    @GetMapping("/{id}")
    public Registration getRegistrationById(@PathVariable int id){
        return registrationService.getRegistrationById(id);
    }

    @PostMapping
    public Registration Save(@FromBody Registration registration){
        return registrationService.Save(registration);
    }


    @PutMapping
    public boolean Update(@FromBody Registration registration) {
        return registrationService.Update(registration);
    }

    @DeleteMapping("/{id}")
    public boolean Delete(@PathVariable int id) {
        return registrationService.Delete(id);
    }
}