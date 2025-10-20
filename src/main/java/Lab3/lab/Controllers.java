package Lab3.lab;
import Lab3.lab.Entities.ApplicationRequest;
import Lab3.lab.Entities.Courses;
import Lab3.lab.Entities.Operators;
import Lab3.lab.Repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/requests")
public class Controllers {

    @Autowired
    private ApplicationRequestRepository requestRepository;
    @Autowired
    private CoursesRepository coursesRepository;
    @Autowired
    private OperatorsRepository operatorsRepository;

    @GetMapping
    public String getAllRequests(Model model) {
        model.addAttribute("requests", requestRepository.findAll());
        return "requests";
    }

    @GetMapping("/add")
    public String addRequestForm(Model model) {
        model.addAttribute("request", new ApplicationRequest());
        model.addAttribute("courses", coursesRepository.findAll());
        return "addRequest";
    }

    @PostMapping("/add")
    public String addRequest(@ModelAttribute ApplicationRequest request) {
        request.setHandled(false);
        requestRepository.save(request);
        return "redirect:/requests";
    }

    @GetMapping("/{id}/assign")
    public String assignForm(@PathVariable Long id, Model model) {
        ApplicationRequest req = requestRepository.findById(id).orElseThrow();
        model.addAttribute("request", req);
        model.addAttribute("operators", operatorsRepository.findAll());
        return "assignOperators";
    }

    @PostMapping("/{id}/assign")
    public String assignOperators(@PathVariable Long id, @RequestParam List<Long> operatorIds) {
        ApplicationRequest req = requestRepository.findById(id).orElseThrow();
        List<Operators> selectedOps = operatorsRepository.findAllById(operatorIds);
        req.setOperators(selectedOps);
        req.setHandled(true);
        requestRepository.save(req);
        return "redirect:/requests";
    }
}

