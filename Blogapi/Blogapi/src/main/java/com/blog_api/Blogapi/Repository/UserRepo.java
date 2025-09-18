package com.blog_api.Blogapi.Repository;

import com.blog_api.Blogapi.entities.users;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<users,Integer> {


}

