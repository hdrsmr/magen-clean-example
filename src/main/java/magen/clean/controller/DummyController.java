package magen.clean.controller;

import lombok.RequiredArgsConstructor;
import magen.clean.services.TestDeleteService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test-dummy")
@RequiredArgsConstructor
public class DummyController {

    private final TestDeleteService service;
    @PostMapping("/insert-dummy-data")
    public String insertDummy(@RequestParam int total) {
        int inserted = service.insertDummyData(total);
        return "Inserted rows: " + inserted;
    }
}
