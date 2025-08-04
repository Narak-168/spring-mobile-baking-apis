package kh.edu.istad.mobileapi.repository;

import kh.edu.istad.mobileapi.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {
}
