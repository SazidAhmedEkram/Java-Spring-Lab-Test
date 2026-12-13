package com.example.store.controller;
import com.example.store.DTO.CourseRegistrationReportDTO;
import com.example.store.DTO.StudentCourseReportDTO;
import com.example.store.DTO.StudentCourseReportDTO.RegisteredCourseDetail;
import com.example.store.DomainLayer.Course;
import com.example.store.DomainLayer.Registration;
import com.example.store.DomainLayer.Student;
import com.example.store.service.CourseService;
import com.example.store.service.RegistrationService;
import com.example.store.service.StudentService;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final RegistrationService registrationService;
    private final StudentService studentService;
    private final CourseService courseService;

    public ReportController(RegistrationService registrationService,
                            StudentService studentService,
                            CourseService courseService) {
        this.registrationService = registrationService;
        this.studentService = studentService;
        this.courseService = courseService;
    }

    @GetMapping("/course-registrations")
    public List<CourseRegistrationReportDTO> getCourseRegistrationReport() {
        List<CourseRegistrationReportDTO> reportList = new ArrayList<>();

        for (Registration reg : registrationService.getAllRegistrations()) {
            Student student = studentService.getStudentById(reg.getStudentId()).orElse(null);
            Course course = courseService.getCourseById(reg.getCourseId()).orElse(null);

            if (student != null && course != null) {
                reportList.add(new CourseRegistrationReportDTO(
                        reg.getId(),
                        reg.getRegistrationDate(),
                        reg.getStatus(),
                        student.getId(),
                        student.getName(),
                        student.getEmail(),
                        course.getId(),
                        course.getCourseCode(),
                        course.getCourseName(),
                        course.getCredit()
                ));
            }
        }
        return reportList;
    }

    @GetMapping("/student-courses/{studentId}")
    public StudentCourseReportDTO getStudentCourseReport(@PathVariable Long studentId) {
        Student student = studentService.getStudentById(studentId).orElse(null);
        if (student == null) {
            return null;
        }

        List<RegisteredCourseDetail> courseDetails = new ArrayList<>();
        for (Registration reg : registrationService.getAllRegistrations()) {
            if (reg.getStudentId().equals(studentId)) {
                Course course = courseService.getCourseById(reg.getCourseId()).orElse(null);
                if (course != null) {
                    courseDetails.add(new RegisteredCourseDetail(
                            reg.getId(),
                            reg.getRegistrationDate(),
                            reg.getStatus(),
                            course.getId(),
                            course.getCourseCode(),
                            course.getCourseName(),
                            course.getCredit(),
                            course.getSemester()
                    ));
                }
            }
        }

        return new StudentCourseReportDTO(
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getDepartment(),
                courseDetails
        );
    }
}