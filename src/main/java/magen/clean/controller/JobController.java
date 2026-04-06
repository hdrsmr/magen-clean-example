package magen.clean.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/batch")
@RequiredArgsConstructor
@Log4j2
public class JobController {

    private final JobLauncher jobLauncher;
    private final Job batchDelete;

    @PostMapping("/cleansing-expired")
    public ResponseEntity<String> runJob(
            @RequestParam(defaultValue = "manual") String param, @RequestParam(defaultValue = "2026-04-06") String expireddate) {
        try {

            log.info("ExpiredDate: {}", expireddate);
            JobParameters jobParameters = new JobParametersBuilder()
                    .addString("param", param)
                    .addString("expireddate", expireddate)
                    .addLong("time", System.currentTimeMillis()) // biar selalu unique
                    .toJobParameters();

            jobLauncher.run(batchDelete, jobParameters);

            return ResponseEntity.ok("Job started successfully!");

        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body("Job failed: " + e.getMessage());
        }
    }
}
