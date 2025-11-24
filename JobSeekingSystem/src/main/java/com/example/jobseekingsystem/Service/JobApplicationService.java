package com.example.jobseekingsystem.Service;

import com.example.jobseekingsystem.Model.JobApplication;
import com.example.jobseekingsystem.Model.JobPost;
import com.example.jobseekingsystem.Model.User;
import com.example.jobseekingsystem.Repository.JobApplicationRepository;
import com.example.jobseekingsystem.Repository.JobPostRepository;
import com.example.jobseekingsystem.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobApplicationService {
    private final JobApplicationRepository jobApplicationRepository;
    private final UserRepository userRepository;
    private final JobPostRepository jobPostRepository;

    public List<JobApplication> getAllJobApplication(Integer userId){
            User user = userRepository.getById(userId);
            if(user == null){
                return null; //user not found
            }
            if(!user.getRole().equalsIgnoreCase("EMPLOYER")){
                return null; //not employer can't see applications
            }
            return jobApplicationRepository.findAll();
    }

    public List<JobApplication> getJobApplicationOfPost(Integer userId, Integer postId){
        User user = userRepository.getById(userId);
        if(user == null){
            return null; //user not found
        }
        if(!user.getRole().equalsIgnoreCase("EMPLOYER")){
            return null; //not employer can't see applications
        }
        if(jobPostRepository.getById(postId) == null){
            return null; //post not found
        }
        return jobApplicationRepository.findAll().stream().filter(ja-> ja.getJobPostId().equals(postId)).toList();
    }

    public List<JobApplication> getUserApplication(Integer userId){
        User user = userRepository.getById(userId);
        if(user == null){
            return null; //user not found
        }
        if(!user.getRole().equalsIgnoreCase("JOB_SEEKER")){
            return null; //not employer can't see applications
        }
        return jobApplicationRepository.findAll().stream().filter(ja -> ja.getUserId().equals(userId)).toList();
    }



    public int applyForJob(JobApplication jobApplication){
        User user = userRepository.getById(jobApplication.getUserId());
        if(user == null){
            return -1; //user not found
        }
        if(!user.getRole().equalsIgnoreCase("JOB_SEEKER")){
            return -2; //not a seeker
        }
        JobPost jobPost = jobPostRepository.getById(jobApplication.getJobPostId());
        if(jobPost == null){
            return -3; //post not found
        }
        for(JobApplication ja : jobApplicationRepository.findAll()){
            if(ja.getUserId().equals(user.getId()) && ja.getJobPostId().equals(jobPost.getId())){
                return -4; //user already apply for this job post
            }
        }
        jobApplicationRepository.save(jobApplication);
        return 1;
    }


    public int withdrawJobApplication(Integer userId, Integer jobApplicationId){
        JobApplication jobApplication = jobApplicationRepository.getById(jobApplicationId);
        if(jobApplication == null)
            return -1; //job application not found
        if(!jobApplication.getUserId().equals(userId))
            return -2; //this user didn't apply for this job
        jobApplicationRepository.delete(jobApplication);
        return 1;
    }





}
