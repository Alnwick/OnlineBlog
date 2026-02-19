package com.alnwick.OnlineBlog.Repository;

import com.alnwick.OnlineBlog.Model.UserBlog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserBlog, Long> {

    Optional<UserBlog> findByEmail(String email);
}
