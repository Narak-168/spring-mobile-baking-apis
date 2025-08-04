package kh.edu.istad.mobileapi.repository;

import kh.edu.istad.mobileapi.domain.Media;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MediaRepository extends JpaRepository<Media, Integer> {
}
