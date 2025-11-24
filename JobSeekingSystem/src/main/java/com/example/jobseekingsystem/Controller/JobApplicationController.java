package com.example.jobseekingsystem.Controller;

import Api.ApiResponse;
import com.example.jobseekingsystem.Model.JobApplication;
import com.example.jobseekingsystem.Service.JobApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/job-application")
public class JobApplicationController {

    private final JobApplicationService jobApplicationService;

    @GetMapping("/get/{userId}")
    public ResponseEntity<?> getAllJobApplications(@PathVariable Integer userId){
        List<JobApplication> result = jobApplicationService.getAllJobApplication(userId);
        if(result == null){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("access denied (NOT EMPLOYER) or user not found"));
        }
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @PostMapping("/apply")
    public ResponseEntity<?> applyForJob(@RequestBody JobApplication jobApplication){
        Integer status = jobApplicationService.applyForJob(jobApplication);
        if(status == -1){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("user not found"));
        }
        if(status == -2){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("user is not a job seeker"));
        }
        if(status == -3){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("job post not found"));
        }
        if(status == -4){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("user already applied for this job"));
        }
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("job applied successfully"));
    }

    @DeleteMapping("/{userId}/withdraw/{jobApplicationId}")
    public ResponseEntity<?> withdrawJobApplication(@PathVariable Integer userId, @PathVariable Integer jobApplicationId){
        Integer status = jobApplicationService.withdrawJobApplication(userId, jobApplicationId);
        if(status == -1){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("job application not found"));
        }
        if(status == -2){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("this user did not apply to this job"));
        }
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("job application withdrawn successfully"));
    }


    //extra endpoints
    @GetMapping("/{userId}/get-application-of-post/{postId}")
    public ResponseEntity<?> getJobApplicationsOfPost(@PathVariable Integer userId, @PathVariable Integer postId){
        List<JobApplication> result = jobApplicationService.getJobApplicationOfPost(userId, postId);
        if(result == null){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("invalid user or post"));
        }
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @GetMapping("/get-application-of-user/{userId}")
    public ResponseEntity<?> getUserApplications(@PathVariable Integer userId){
        List<JobApplication> result = jobApplicationService.getUserApplication(userId);
        if(result == null){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("access denied(NOT A JOB SEEKER) or user not found"));
        }
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

}
