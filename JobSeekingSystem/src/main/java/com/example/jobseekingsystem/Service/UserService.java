package com.example.jobseekingsystem.Service;

import com.example.jobseekingsystem.Model.User;
import com.example.jobseekingsystem.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.repository.core.support.RepositoryMethodInvocationListener;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public List<User> getUsers(){
        return userRepository.findAll();
    }

    public void addUser(User user){
        userRepository.save(user);
    }

    public boolean updateUser(Integer id, User newUser){
        User oldUser = userRepository.getById(id);
        if(oldUser == null){
            return false;
        }
        oldUser.setName(newUser.getName());
        oldUser.setRole(newUser.getRole());
        oldUser.setEmail(newUser.getEmail());
        oldUser.setPassword(newUser.getPassword());
        userRepository.save(oldUser);
        return true;
    }

    public boolean deleteUser(Integer id){
        User user = userRepository.getById(id);
        if(user == null){
            return false;
        }
        userRepository.delete(user);
        return true;
    }


}
