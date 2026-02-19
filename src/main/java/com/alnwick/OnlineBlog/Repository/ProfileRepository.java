package com.alnwick.OnlineBlog.Repository;

import com.alnwick.OnlineBlog.Model.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfileRepository extends JpaRepository<Profile, Long> {
}
