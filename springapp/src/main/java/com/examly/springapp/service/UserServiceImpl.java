package com.examly.springapp.service;

import java.util.List;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.examly.springapp.exception.DuplicateEmailException;
import com.examly.springapp.exception.PasswordMismatchException;
import com.examly.springapp.exception.UserNotFoundException;
import com.examly.springapp.model.LoginDTO;
import com.examly.springapp.model.User;
import com.examly.springapp.model.UserDTO;
import com.examly.springapp.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService{
    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final MapperService mapper;

    @Override
    public UserDTO createUser(UserDTO user) {
        User existingUser = userRepo.findByEmail(user.getEmail());
        if (existingUser != null) {
            log.error("Email already exists");
            throw new DuplicateEmailException("Email already exists");
        }
        User dbObj = mapper.userDTOtoObj(user);
        dbObj.setPassword(passwordEncoder.encode(user.getPassword()));
        log.info("User with Email ID {} registered",user.getEmail());
        userRepo.save(dbObj);
        user = mapper.userObjtoDTO(dbObj);
        return user;
    }
    @Override
    public List<UserDTO> findAllUsers() {
        log.info("Fetched all Users");
        List<User> users = userRepo.findAll();
        return users.stream().map(mapper::userObjtoDTO).toList();
    }
    @Override
    public LoginDTO loginUser(LoginDTO loginDetails) {
        User existingUser = userRepo.findByUsername(loginDetails.getUsername());
        if (existingUser == null){
            log.error("No user found with username {} ",loginDetails.getUsername());
            throw new UserNotFoundException("No user found with username: " + loginDetails.getUsername());
        }
        if (!passwordEncoder.matches(loginDetails.getPassword(), existingUser.getPassword())){   
            log.error("Incorrect password");
            throw new PasswordMismatchException("Incorrect password");
        }
        LoginDTO result = new LoginDTO();
        result.setUsername(existingUser.getUsername());
        result.setUserRole(existingUser.getUserRole());
        result.setUserId(existingUser.getUserId());
        log.info("login successfull");
        return result;
    }
    @Override
    public UserDTO getById(Long id) {
        User user = userRepo.findById(id).orElse(null);
        if(user == null)
            throw new UserNotFoundException("User not found");
        return mapper.userObjtoDTO(user);
    }
    @Override
    public void deleteUser(Long id) {
        User existingUser = userRepo.findById(id).orElse(null);
        if (existingUser == null) {
            log.error("User with ID {} does not exist",id);
            throw new UserNotFoundException("User does not exist");
        }
        log.info("User deleted with ID {}",id);
        userRepo.deleteById(id);
    }
}
