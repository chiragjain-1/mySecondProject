package com.blog_api.Blogapi.paylods;


import lombok.Data;

@Data
public class UserDto {
    private int id;
    private String name;
    private String Email;
    private String Password;
    private String about;

}
