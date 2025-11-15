package com.examly.springapp.services;
import java.util.List;import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;import org.springframework.stereotype.Service;
import com.examly.springapp.entities.User;import com.examly.springapp.repositories.UserRepository;
@Service
public class UserService{  
           @Autowired 
              private  UserRepository userRepository;    
              public User createUser(User user)    
              {        
                return userRepository.save(user);    
        }    
        public List<User> getAllUsers(){        
                return userRepository.findAll();    
        }    
        public User getUserById(Long id)    
        {        
                return userRepository.findById(id).orElse(null);    
        }    
        public User updateUser(Long id,User userDetails)    {        
                Optional<User> optionalUser=userRepository.findById(id);        
                if(optionalUser.isPresent())        {            
                        User user=optionalUser.get();            
                        user.setName(userDetails.getName());            
                        user.setEmail(userDetails.getEmail());            
                        user.setPreferredLanguage(
                                userDetails.getPreferredLanguage());            
                                user.setProfilePicture(userDetails.getProfilePicture());            
                                return userRepository.save(user);        
                        }        
                        return null;    
                }    
                public boolean deleteUser(Long id)    {      
        if(userRepository.existsById(id))       {        userRepository.deleteById(id);        return true;       }       return false;    }    }