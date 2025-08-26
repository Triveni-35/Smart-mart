package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.LoginDTO;
import com.examly.springapp.model.UserDTO;

public interface UserService {
  
  public UserDTO createUser(UserDTO user);
  public List<UserDTO> findAllUsers();
  public LoginDTO loginUser(LoginDTO loginDetails);
  public UserDTO getById(Long id);
  public void deleteUser(Long id);
}
