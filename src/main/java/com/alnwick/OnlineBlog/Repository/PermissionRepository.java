package com.alnwick.OnlineBlog.Repository;

import com.alnwick.OnlineBlog.Model.Permission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PermissionRepository extends JpaRepository<Permission, Long> {
}
