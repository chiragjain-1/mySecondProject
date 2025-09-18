package com.blog_api.Blogapi.entities;


import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="users")
public class users {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
    @Column(name="name")
    private String name;
    private String Email;
    private String password;
    private  String about;

}
