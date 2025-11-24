package com.example.jobseekingsystem.Controller;

import Api.ApiResponse;
import com.example.jobseekingsystem.Model.JobPost;
import com.example.jobseekingsystem.Service.JobPostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/job-posts")
public class JobPostController {
    private final JobPostService jobPostService;

    @GetMapping("/get")
    public ResponseEntity<?> getJobPosts() {
        return ResponseEntity.status(HttpStatus.OK).body(jobPostService.getJobPosts());
    }

    @PostMapping("/add/{userId}")
    public ResponseEntity<?> addJobPost(@PathVariable Integer userId, @RequestBody @Valid JobPost post, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        
        Integer status = jobPostService.addJobPost(userId, post);
        if (status == -1)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("User not found"));
        if (status == -2)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Only employers can add job posts"));

        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Job post added successfully"));
    }

    @PutMapping("/update/{userId}/{postId}")
    public ResponseEntity<?> updatePost(@PathVariable Integer userId, @PathVariable Integer postId, @RequestBody @Valid JobPost newPost, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }

        Integer status = jobPostService.updatePost(userId, postId, newPost);
        if (status == -1)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("User not found"));
        if (status == -2)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Only employers can update job posts"));
        if (status == -3)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Job post not found"));

        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Job post updated successfully"));
    }

    @DeleteMapping("/delete/{userId}/{postId}")
    public ResponseEntity<?> deletePost(@PathVariable Integer userId, @PathVariable Integer postId) {

        Integer status = jobPostService.deletePost(userId, postId);
        if (status == -1)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("User not found"));
        if (status == -2)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Only employers can delete job posts"));
        if (status == -3)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Job post not found"));

        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Job post deleted successfully"));
    }
}
