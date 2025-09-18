package com.blog_api.Blogapi.Services;

import com.blog_api.Blogapi.paylods.UserDto;

public interface UserService {
   UserDto createUser(UserDto user);
    UserDto getAllUser();
    UserDto getUserById(Integer userID);
     UserDto   deleteUser();
     UserDto  updateUser(UserDto user ,Integer userID);
}
