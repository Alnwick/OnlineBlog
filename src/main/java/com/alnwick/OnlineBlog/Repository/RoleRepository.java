package com.alnwick.OnlineBlog.Repository;

import com.alnwick.OnlineBlog.Model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository extends JpaRepository<Role, Integer> {
}
