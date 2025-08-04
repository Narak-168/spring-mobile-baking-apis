package kh.edu.istad.mobileapi.repository;

import kh.edu.istad.mobileapi.domain.Role;
import kh.edu.istad.mobileapi.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Integer> {
}
