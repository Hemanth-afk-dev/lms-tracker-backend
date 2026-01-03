

import com.klu.lms_tracker_backend.service.PythonApiService;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class AssignmentController {

    private final PythonApiService service;

    public AssignmentController(PythonApiService service) {
        this.service = service;
    }

    @GetMapping("/test")
    public String test() {
        return "Spring Boot is working!";
    }

    @GetMapping("/assignments")
    public String assignments() {
        return service.fetchAssignments();
    }
}