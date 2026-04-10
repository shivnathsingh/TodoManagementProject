package com.example.NewToDoMangement.Repository;

import com.example.NewToDoMangement.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RolesRepository extends JpaRepository<Role,Long> {
}
