package com.example.jobseekingsystem.Service;

import com.example.jobseekingsystem.Model.JobPost;
import com.example.jobseekingsystem.Model.User;
import com.example.jobseekingsystem.Repository.JobPostRepository;
import com.example.jobseekingsystem.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class JobPostService {
    private final JobPostRepository jobPostRepository;
    private final UserRepository userRepository;

    public List<JobPost> getJobPosts(){
        return jobPostRepository.findAll();
    }

    public Integer addJobPost(Integer userId, JobPost post){
        User user = userRepository.getById(userId);
        if(user == null){
            return -1; //user not found
        }
        if(!user.getRole().equalsIgnoreCase("EMPLOYER")){
            return -2; //user not allowed
        }
        post.setPostDate(LocalDate.now());
        jobPostRepository.save(post);
        return 1; //post added successfully
    }

    public Integer updatePost(Integer userId, Integer postId, JobPost newPost){
        User user = userRepository.getById(userId);
        if(user == null){
            return -1; //user not found
        }
        if(!user.getRole().equalsIgnoreCase("EMPLOYER")){
            return -2; //user not allowed
        }
        JobPost oldPost = jobPostRepository.getById(postId);
        if(oldPost == null){
            return -3; // post not found
        }
        oldPost.setTitle(newPost.getTitle());
        oldPost.setSalary(newPost.getSalary());
        oldPost.setLocation(newPost.getLocation());
        oldPost.setDescription(newPost.getDescription());
        oldPost.setPostDate(newPost.getPostDate());
        jobPostRepository.save(oldPost);
        return 1;
    }

    public Integer deletePost(Integer userId, Integer postId){
        User user = userRepository.getById(userId);
        if(user == null){
            return -1; //user not found
        }
        if(!user.getRole().equalsIgnoreCase("EMPLOYER")){
            return -2; //user not allowed
        }
        JobPost oldPost = jobPostRepository.getById(postId);
        if(oldPost == null){
            return -3; // post not found
        }
        jobPostRepository.delete(oldPost);
        return 1;
    }
}
