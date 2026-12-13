package springObservabilityLab.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import springObservabilityLab.service.LabService;

@RestController
@RequiredArgsConstructor
public class LabController {

    private final LabService labService;

    @GetMapping("/lab/threads")
    public ResponseEntity<String> startNewTask(){
        labService.createNewTask();
        return ResponseEntity.ok().body("Task Completed.");
    }

    @GetMapping("/lab/cpu")
    public ResponseEntity<String> startHeavyTask(){
        labService.createNewHeavyTask();
        return ResponseEntity.ok().body("Task Completed.");
    }
}
